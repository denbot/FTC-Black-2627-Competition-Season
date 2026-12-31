package org.firstinspires.ftc.teamcode.bot.den.black.opmodes.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.bot.den.black.Alliance;
import org.firstinspires.ftc.teamcode.bot.den.black.Constants;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.Drive;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.Intake;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.LED;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.Vision;

@TeleOp(name = "Teleop", group = "Denbot")
public class Teleop extends OpMode {
    private final Intake intake = new Intake(telemetry);
    private final Shooter shooter = new Shooter(telemetry);
    private final Drive drive = new Drive(telemetry);
    private final LED leds = new LED(telemetry);
    private final Vision vision = new Vision(telemetry);
    private double ledPattern = -0.495;
    @Override
    public void init() {
        telemetry.addData("Status", "Teleop Initialized");
        intake.init(hardwareMap);
        shooter.init(hardwareMap);
        drive.init(hardwareMap);
        leds.init(hardwareMap);
        vision.init(hardwareMap);
    }

    @Override
    public void init_loop() {
        telemetry.addData("CONTROLLER 2 DPAD UP FOR RED", "DPAD DOWN FOR BLUE");
        telemetry.addData("Alliance: ", vision.getAlliance());

        if(gamepad2.dpadUpWasReleased()){
            vision.setAlliance(Alliance.RED);
        } else if(gamepad2.dpadDownWasReleased()){
            vision.setAlliance(Alliance.BLUE);
        }
    }

    @Override
    public void loop() {
        vision.triggerProcessor(true);
        vision.updatePose();

        if(gamepad2.dpadLeftWasReleased()){
            //set target left
            vision.setCurrentTarget(true);
        } else if(gamepad2.dpadRightWasReleased()){
            //set target right
            vision.setCurrentTarget(false);
        }

        if(gamepad2.a || gamepad2.left_bumper || gamepad2.right_trigger_pressed || gamepad2.x){
            // intakes balls
            intake.spinIntakeForward();
        } else if(gamepad2.y) {
            // unloads stored balls in case of a jam
            intake.spinIntakeBackwards();
        } else {
            //stop the intake if no buttons are pressed
            intake.stopIntake();
        }

        if(gamepad2.b){
            // spin at constant speed
            shooter.spinShooterHive(Constants.Shooter.hiveSpeed);
        } else if(gamepad2.right_bumper && vision.isTargetAvailable()) {
            //spin based on distance to target
            shooter.spinShooterVision(vision.getDistanceToTarget());
        } else if(gamepad2.x){
            //spin slowly to eject illegal pollen
            shooter.spinShooterHive(Constants.Shooter.hiveSpeed/5.0);
        } else if(gamepad2.a || gamepad2.y || gamepad2.left_bumper){
            //reverse shooter to prevent overflow
            shooter.spinShooterReverse();
        } else {
            //stop shooter
            shooter.stopShooter();
        }

        if(shooter.shooterState == Shooter.ShooterState.AT_SPEED && (gamepad2.right_trigger_pressed || gamepad2.x)){
            // shoot balls at target
            shooter.spinFeederForward();
        } else {
            //stop the feeder
            shooter.stopFeeder();
        }

        if(gamepad2.left_bumper){
            intake.setFlowerRampDown();
        } else{
            intake.setFlowerRampUp();
        }

//        if(gamepad2.left_bumper){
//            leds.spinOrange();
//        } else if(gamepad2.b){
//            leds.setFire();
//        } else if(gamepad2.a){
//            leds.scannerGreen();
//        } else if(gamepad2.y){
//            leds.policeLights();
//        } else if(vision.isTargetAvailable()){
//            leds.setLEDValue(ledPattern);
//        } else {
//            leds.setResting();
//        }

        if(gamepad2.dpadDownWasReleased()){
            ledPattern = ledPattern - 0.01;
        } else if(gamepad2.dpadUpWasReleased()){
            ledPattern = ledPattern + 0.01;
        }

        leds.setLEDValue(ledPattern);

        telemetry.addData("Pattern", ledPattern);

        if(gamepad2.right_bumper && vision.isTargetAvailable()) {
            //auto aim at the target
            drive.visionAim(
                    vision.getAngleToTarget(),
                    vision.getRobotPose().getHeading(AngleUnit.RADIANS));
        } else {
            //manual driving
            drive.drive(gamepad1.left_stick_y, gamepad1.right_stick_x);
        }

        intake.showTelemetry();
        shooter.showTelemetry();
    }
}
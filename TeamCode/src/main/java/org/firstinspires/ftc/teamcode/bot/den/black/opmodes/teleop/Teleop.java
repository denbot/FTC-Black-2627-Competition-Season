package org.firstinspires.ftc.teamcode.bot.den.black.opmodes.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.bot.den.black.Constants;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.Intake;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.LED;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.Drive;

@TeleOp(name = "Teleop", group = "Denbot")
public class Teleop extends OpMode {
    private final Intake intake = new Intake(telemetry);
    private final Shooter shooter = new Shooter(telemetry);
    private final Drive drive = new Drive(telemetry);
    private final LED leds = new LED(telemetry);
    private double ledPattern = 0.0;
    @Override
    public void init() {
        telemetry.addData("Status", "Teleop Initialized");
        intake.init(hardwareMap);
        shooter.init(hardwareMap);
        drive.init(hardwareMap);
        leds.init(hardwareMap);
    }

    @Override
    public void loop() {
        if(gamepad2.a || gamepad2.left_bumper){
            // intakes balls to prepare to shoot
            intake.spinIntakeForward();
        } else if(gamepad2.triangle) {
            // unloads stored balls in case of a jam
            intake.spinIntakeBackwards();
        } else {
            intake.stopIntake();
        }

        if(gamepad2.circle){
            // prepare to shoot balls at hive
            shooter.spinShooterHive(Constants.Shooter.hiveSpeed);
        } else if(gamepad2.a){
            shooter.spinShooterReverse();
        } else {
            shooter.stopShooter();
        }

        if(gamepad2.right_trigger_pressed){
            // shoot balls at target
            if(shooter.shooterState == Shooter.ShooterState.AT_SPEED){
                shooter.spinFeederForward();
                intake.spinIntakeForward();
            }
        } else if(gamepad2.triangle){
            shooter.spinShooterReverse();
        }else {
            shooter.stopFeeder();
        }

        if(gamepad2.left_bumper){
            intake.setFlowerRampDown();
        } else{
            intake.setFlowerRampUp();
        }

        if(gamepad2.left_bumper){
            leds.spin();
        } else if(gamepad2.circle){
            leds.setFire();
        } else if(gamepad2.cross){
            leds.scanner();
        } else if(gamepad2.triangle){
            leds.policelights();
        } else{
            leds.setResting();
        }

        if(gamepad2.dpadDownWasReleased()){
            ledPattern = ledPattern - 0.01;
        } else if(gamepad2.dpadUpWasReleased()){
            ledPattern = ledPattern + 0.01;
        }

        telemetry.addData("Pattern", ledPattern);


        drive.drive(gamepad1.left_stick_y, gamepad1.right_stick_x, gamepad1.right_trigger_pressed);

        intake.showTelemetry();
        shooter.showTelemetry();
    }
}
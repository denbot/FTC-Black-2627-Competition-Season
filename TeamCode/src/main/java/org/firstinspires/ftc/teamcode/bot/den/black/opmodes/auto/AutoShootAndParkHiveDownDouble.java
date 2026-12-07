package org.firstinspires.ftc.teamcode.bot.den.black.opmodes.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.bot.den.black.AutoActions;
import org.firstinspires.ftc.teamcode.bot.den.black.AutoStates;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.Drive;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.Intake;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.LED;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.Shooter;

@Autonomous(name = "HiveDownDouble", group="Denbot", preselectTeleOp = "Teleop")
public class AutoShootAndParkHiveDownDouble extends OpMode {
    //The ordered sequence of actions - This is what the robot will try to do
    private final AutoStates[] autoRoutine = {
            AutoStates.RESET,
            AutoStates.WAIT,
            AutoStates.INTAKE_UP,
            AutoStates.RESET,
            AutoStates.SHOOT,
            AutoStates.RESET,
            AutoStates.DRIVE_TWO_FEET,
            AutoStates.RESET,
            AutoStates.HOLD,
            AutoStates.ROTATE_CW_30,
            AutoStates.RESET,
            AutoStates.INTAKE_DOWN,
            AutoStates.HOLD,
            AutoStates.DRIVE_NEGATIVE_TWO_FEET,
            AutoStates.RESET,
            AutoStates.HOLD,
            AutoStates.RESET,
            AutoStates.HOLD,
            AutoStates.RESET,
            AutoStates.HOLD,
            AutoStates.RESET,
            AutoStates.HOLD,
            AutoStates.RESET,
            AutoStates.HOLD,
            AutoStates.RESET,
            AutoStates.HOLD,
            AutoStates.RESET,
            AutoStates.HOLD,
            AutoStates.RESET,
            AutoStates.HOLD,
            AutoStates.DRIVE_TWO_FEET,
            AutoStates.RESET,
            AutoStates.HOLD,
            AutoStates.ROTATE_CCW_45,
            AutoStates.RESET,
            AutoStates.INTAKE_UP,
            AutoStates.HOLD,
            AutoStates.DRIVE_NEGATIVE_TWO_FEET,
            AutoStates.RESET,
            AutoStates.HOLD,
            AutoStates.RESET,
            AutoStates.SHOOT,
            AutoStates.RESET,
            AutoStates.ROTATE_CCW_90,
            AutoStates.RESET,
            AutoStates.HOLD,
            AutoStates.DRIVE_NEGATIVE_THREE_FEET,
            AutoStates.RESET,
            AutoStates.HOLD,
            AutoStates.DRIVE_SIX_INCHES,
            AutoStates.END
    };
    //This variable will step through the array above so we complete the steps in order
    private int step = 0;
    //Adjustable wait time in case our teammate needs us to delay the start of our auto
    private double waitTime = 0.0;
    private final Intake intake = new Intake(telemetry);
    private final Shooter shooter = new Shooter(telemetry);
    private final Drive drive = new Drive(telemetry);
    private final LED leds = new LED(telemetry);
    private final AutoActions autoAction = new AutoActions();


    @Override
    public void init() {
        telemetry.addData("Status", "Auto 1 Initialized");
        intake.init(hardwareMap);
        shooter.init(hardwareMap);
        drive.init(hardwareMap);
        leds.init(hardwareMap);
    }

    @Override
    public void init_loop() {
        telemetry.addData("Wait Time", waitTime);
        /*Press up on the d-pad to increase the wait time,
         *press down to decrease as long as the wait time is not negative.
         */
        if(gamepad1.dpadUpWasReleased()){
            waitTime += 0.5;
        } else if(gamepad1.dpadDownWasReleased() && waitTime>0.0){
            waitTime -= 0.5;
        }
    }

    @Override
    public void loop() {
        telemetry.addData("State", autoRoutine[step]);
        leds.setResting();
        step = autoAction.getAction(drive,intake,shooter,autoRoutine[step],waitTime,step);
    }
}
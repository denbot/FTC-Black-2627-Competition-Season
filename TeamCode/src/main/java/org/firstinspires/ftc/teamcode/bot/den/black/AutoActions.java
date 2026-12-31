package org.firstinspires.ftc.teamcode.bot.den.black;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.Drive;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.Intake;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.LED;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.bot.den.black.subsystem.Vision;

public class AutoActions {
    private final ElapsedTime waitTimer = new ElapsedTime();
    public int getAction(
            Drive drive,
            Intake intake,
            Shooter shooter,
            LED leds,
            Vision vision,
            AutoStates state,
            double waitTime,
            int step
    ){
        /*Use a switch statement to perform the same function as a nested if statement without the complicated logic.
         * In this case, the statement checks the value of the auto routine array at the step indicated
         * by the counter and runs the applicable instructions based on the state
         * (RESET, WAIT, SHOOT, DRIVE, or END)
         */
        switch(state){
            case RESET:
                //Reset the wait timer and drive encoders, then move on
                drive.resetEncoders();
                leds.raceBackAndForthOrange();
                waitTimer.reset();
                step++;
                break;
            case WAIT:
                //Wait the specified amount of time in our waitTime variable, then move on
                leds.setResting();
                if(waitTimer.seconds() > waitTime){
                    step++;
                }
                break;
            case HOLD:
                //Wait a small time to stop moving, then move
                if(waitTimer.seconds() > Constants.Drive.holdTime){
                    drive.drive(0,0);
                    step++;
                }
                break;
            case SHOOT:
                //Perform the shooting sequence for the specified amount of time, then move on
                shooter.spinShooterHive(Constants.Shooter.hiveSpeed);
                leds.setFire();
                if(shooter.shooterState == Shooter.ShooterState.AT_SPEED){
                    intake.spinIntakeForward();
                    shooter.spinFeederForward();
                } else{
                    intake.stopIntake();
                    shooter.stopFeeder();
                }
                if(waitTimer.seconds() > Constants.Shooter.shootTime) {
                    step++;
                    intake.stopIntake();
                    shooter.stopFeeder();
                    shooter.stopShooter();
                }
                break;
            case VISION_SHOOT:
                //Perform the shooting sequence for the specified amount of time, then move on
                leds.setFire();
                if(vision.isTargetAvailable()){
                    shooter.spinShooterVision(vision.getDistanceToTarget());
                    drive.visionAim(
                            vision.getAngleToTarget(),
                            vision.getRobotPose().getHeading(AngleUnit.RADIANS));
                } else{
                    shooter.spinShooterHive(Constants.Shooter.hiveSpeed);
                }
                if(drive.driveState == Drive.DriveState.AIMED || waitTimer.seconds() > 1){
                    if(shooter.shooterState == Shooter.ShooterState.AT_SPEED){
                        intake.spinIntakeForward();
                        shooter.spinFeederForward();
                    } else{
                        intake.stopIntake();
                        shooter.stopFeeder();
                    }
                }
                if(waitTimer.seconds() > Constants.Shooter.shootTime) {
                    step++;
                    intake.stopIntake();
                    shooter.stopFeeder();
                    shooter.stopShooter();
                    drive.drive(0,0);
                }
                break;
            case DRIVE_SIX_INCHES:
                //Drive forward 6 inches, then move on
                if(drive.autoDrive(6)){
                    step++;
                }
                break;
            case DRIVE_ONE_FOOT:
                //Drive forward 12 inches, then move on
                if(drive.autoDrive(12)){
                    step++;
                }
                break;
            case DRIVE_TWO_FEET:
                //Drive forward 24 inches, then move on
                if(drive.autoDrive(24)){
                    step++;
                }
                break;
            case DRIVE_THREE_FEET:
                //Drive forward 36 inches, then move on
                if(drive.autoDrive(36)){
                    step++;
                }
                break;
            case DRIVE_FOUR_FEET:
                //Drive forward 48 inches, then move on
                if(drive.autoDrive(48)){
                    step++;
                }
                break;
            case DRIVE_FIVE_FEET:
                //Drive forward 60 inches, then move on
                if(drive.autoDrive(60)){
                    step++;
                }
                break;
            case DRIVE_SIX_FEET:
                //Drive forward 72 inches, then move on
                if(drive.autoDrive(72)){
                    step++;
                }
                break;
            case DRIVE_SEVEN_FEET:
                //Drive forward 84 inches, then move on
                if(drive.autoDrive(84)){
                    step++;
                }
                break;
            case DRIVE_EIGHT_FEET:
                //Drive forward 96 inches, then move on
                if(drive.autoDrive(96)){
                    step++;
                }
                break;
            case DRIVE_NINE_FEET:
                //Drive forward 108 inches, then move on
                if(drive.autoDrive(108)){
                    step++;
                }
                break;
            case DRIVE_TEN_FEET:
                //Drive forward 120 inches, then move on
                if(drive.autoDrive(120)){
                    step++;
                }
                break;
            case DRIVE_NEGATIVE_SIX_INCHES:
                //Drive backwards 12 inches, then move on
                if(drive.autoDrive(-6)){
                    step++;
                }
                break;
            case DRIVE_NEGATIVE_ONE_FOOT:
                //Drive backwards 12 inches, then move on
                if(drive.autoDrive(-12)){
                    step++;
                }
                break;
            case DRIVE_NEGATIVE_TWO_FEET:
                //Drive backwards 24 inches, then move on
                if(drive.autoDrive(-24)){
                    step++;
                }
                break;
            case DRIVE_NEGATIVE_THREE_FEET:
                //Drive backwards 36 inches, then move on
                if(drive.autoDrive(-36)){
                    step++;
                }
                break;
            case DRIVE_NEGATIVE_FOUR_FEET:
                //Drive backwards 48 inches, then move on
                if(drive.autoDrive(-48)){
                    step++;
                }
                break;
            case DRIVE_NEGATIVE_FIVE_FEET:
                //Drive backwards 60 inches, then move on
                if(drive.autoDrive(-60)){
                    step++;
                }
                break;
            case DRIVE_NEGATIVE_SIX_FEET:
                //Drive backwards 72 inches, then move on
                if(drive.autoDrive(-72)){
                    step++;
                }
                break;
            case DRIVE_NEGATIVE_SEVEN_FEET:
                //Drive backwards 84 inches, then move on
                if(drive.autoDrive(-84)){
                    step++;
                }
                break;
            case DRIVE_NEGATIVE_EIGHT_FEET:
                //Drive backwards 96 inches, then move on
                if(drive.autoDrive(-96)){
                    step++;
                }
                break;
            case DRIVE_NEGATIVE_NINE_FEET:
                //Drive backwards 108 inches, then move on
                if(drive.autoDrive(-108)){
                    step++;
                }
                break;
            case DRIVE_NEGATIVE_TEN_FEET:
                //Drive backwards 120 inches, then move on
                if(drive.autoDrive(-120)){
                    step++;
                }
                break;
            case ROTATE_CCW_15:
                //Rotate 15 degrees counterclockwise, then move on
                if(drive.autoRotate(15)){
                    step++;
                }
                break;
            case ROTATE_CCW_30:
                //Rotate 30 degrees counterclockwise, then move on
                if(drive.autoRotate(30)){
                    step++;
                }
                break;
            case ROTATE_CCW_45:
                //Rotate 45 degrees counterclockwise, then move on
                if(drive.autoRotate(45)){
                    step++;
                }
                break;
            case ROTATE_CCW_60:
                //Rotate 60 degrees counterclockwise, then move on
                if(drive.autoRotate(60)){
                    step++;
                }
                break;
            case ROTATE_CCW_75:
                //Rotate 75 degrees counterclockwise, then move on
                if(drive.autoRotate(75)){
                    step++;
                }
                break;
            case ROTATE_CCW_90:
                //Rotate 90 degrees counterclockwise, then move on
                if(drive.autoRotate(90)){
                    step++;
                }
                break;
            case ROTATE_CCW_105:
                //Rotate 105 degrees counterclockwise, then move on
                if(drive.autoRotate(105)){
                    step++;
                }
                break;
            case ROTATE_CCW_120:
                //Rotate 120 degrees counterclockwise, then move on
                if(drive.autoRotate(120)){
                    step++;
                }
                break;
            case ROTATE_CCW_135:
                //Rotate 135 degrees counterclockwise, then move on
                if(drive.autoRotate(135)){
                    step++;
                }
                break;
            case ROTATE_CCW_150:
                //Rotate 150 degrees counterclockwise, then move on
                if(drive.autoRotate(150)){
                    step++;
                }
                break;
            case ROTATE_CCW_165:
                //Rotate 165 degrees counterclockwise, then move on
                if(drive.autoRotate(165)){
                    step++;
                }
                break;
            case ROTATE_CCW_180:
                //Rotate 180 degrees counterclockwise, then move on
                if(drive.autoRotate(180)){
                    step++;
                }
                break;
            case ROTATE_CW_15:
                //Rotate 15 degrees clockwise, then move on
                if(drive.autoRotate(-15)){
                    step++;
                }
                break;
            case ROTATE_CW_30:
                //Rotate 30 degrees clockwise, then move on
                if(drive.autoRotate(-30)){
                    step++;
                }
                break;
            case ROTATE_CW_45:
                //Rotate 45 degrees clockwise, then move on
                if(drive.autoRotate(-45)){
                    step++;
                }
                break;
            case ROTATE_CW_60:
                //Rotate 60 degrees clockwise, then move on
                if(drive.autoRotate(-60)){
                    step++;
                }
                break;
            case ROTATE_CW_75:
                //Rotate 75 degrees clockwise, then move on
                if(drive.autoRotate(-75)){
                    step++;
                }
                break;
            case ROTATE_CW_90:
                //Rotate 90 degrees clockwise, then move on
                if(drive.autoRotate(-90)){
                    step++;
                }
                break;
            case ROTATE_CW_105:
                //Rotate 105 degrees clockwise, then move on
                if(drive.autoRotate(-105)){
                    step++;
                }
                break;
            case ROTATE_CW_120:
                //Rotate 120 degrees clockwise, then move on
                if(drive.autoRotate(-120)){
                    step++;
                }
                break;
            case ROTATE_CW_135:
                //Rotate 135 degrees clockwise, then move on
                if(drive.autoRotate(-135)){
                    step++;
                }
                break;
            case ROTATE_CW_150:
                //Rotate 150 degrees clockwise, then move on
                if(drive.autoRotate(-150)){
                    step++;
                }
                break;
            case ROTATE_CW_165:
                //Rotate 165 degrees clockwise, then move on
                if(drive.autoRotate(-165)){
                    step++;
                }
                break;
            case ROTATE_CW_180:
                //Rotate 180 degrees clockwise, then move on
                if(drive.autoRotate(-180)){
                    step++;
                }
                break;
            case INTAKE_UP:
                //Put the intake up, then move on
                intake.setFlowerRampUp();
                intake.stopIntake();
                step++;
                break;
            case INTAKE_DOWN:
                //Put the intake up, then move on
                intake.setFlowerRampDown();
                intake.spinIntakeForward();
                shooter.spinShooterReverse();
                leds.scannerGreen();
                step++;
                break;
            case END:
                //Stay in this state until the end of auto, stop all motors
                intake.stopIntake();
                shooter.stopShooter();
                shooter.stopFeeder();
                leds.setResting();
                drive.drive(0,0);
                break;
        }

        return step;
    }
}

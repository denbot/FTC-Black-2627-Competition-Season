package org.firstinspires.ftc.teamcode.bot.den.black.subsystem;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.bot.den.black.Constants;

public class Drive implements BaseSubsystem {
    public enum DriveState {
        MANUAL_DRIVING,
        AUTO_DRIVING,
        AUTO_ROTATING,
        RESETTING,
        AIMING,
        AIMED
    }
    private final Telemetry telemetry;
    private DcMotor leftDrive = null;
    private DcMotor rightDrive = null;
    public DriveState driveState = DriveState.MANUAL_DRIVING;

    public Drive(Telemetry telemetry){
        this.telemetry=telemetry;
    }

    public void init(HardwareMap hardwareMap){
        leftDrive = hardwareMap.get(DcMotor.class, org.firstinspires.ftc.teamcode.bot.den.black.Constants.Robot.ConfigNames.leftDrive);
        rightDrive = hardwareMap.get(DcMotor.class, org.firstinspires.ftc.teamcode.bot.den.black.Constants.Robot.ConfigNames.rightDrive);

        leftDrive.setDirection(DcMotor.Direction.REVERSE);
        rightDrive.setDirection(DcMotor.Direction.FORWARD);

        leftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void showTelemetry(){
        telemetry.addData("Left Motor Power: ", leftDrive.getPower());
        telemetry.addData("Right Motor Power: ", rightDrive.getPower());
        telemetry.addData("Left Motor Position: ", leftDrive.getCurrentPosition());
        telemetry.addData("Right Motor Position: ", rightDrive.getCurrentPosition());
        telemetry.addData("Drive State: ", driveState);
    }

    public void drive(double forward, double rotate) {
        driveState = DriveState.MANUAL_DRIVING;
        leftDrive.setPower(forward-rotate);
        rightDrive.setPower(forward+rotate);
    }

    public void visionAim(double angleToTarget, double currentHeading){
        double offset = angleToTarget - currentHeading;
        driveState =
                Math.abs(offset) > 0.05 ?
                        DriveState.AIMING :
                        DriveState.AIMED;
        leftDrive.setPower(-Constants.Drive.turnKP * offset);
        rightDrive.setPower(Constants.Drive.turnKP * offset);
    }

    public boolean autoDrive(double distance) {
        /* In this function we use a DistanceUnits. This is a class that allows us to accept different
         * input units depending on the user's preference (Inches, Millimeters, Feet, etc.).
         * The line below uses a "to" method to convert inches into millimeters.
         * Since goBilda provides the number of encoder ticks per millimeter of movement in our
         * constants file, we will convert to millimeters here.
         */
        double targetPosition = (DistanceUnit.INCH.toMm(distance) * Constants.Drive.ticksPerMM);
        driveState = DriveState.AUTO_DRIVING;
        leftDrive.setTargetPosition((int) targetPosition);
        rightDrive.setTargetPosition((int) targetPosition);

        leftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        leftDrive.setPower(Constants.Drive.driveSpeed);
        rightDrive.setPower(Constants.Drive.driveSpeed);

        /* Here we check if we are within tolerance of our target position or not. We calculate the
         * absolute error (distance from our setpoint regardless of if it is positive or negative)
         * and compare that to our tolerance. If the distance between where we are and where we want
         * to be is greater than our tolerance of 10 millimeters, then we return false.
         * Once we are within our tolerance, this function will return true and move on to the next step
         */
        return Math.abs(targetPosition - leftDrive.getCurrentPosition()) <
                (10 * Constants.Drive.ticksPerMM);
    }

    public boolean autoRotate(double angle){
        /* 360 degrees = 1 rotation = 2*pi Radians
         * Using radians helps simplify the math converting the circumference of our wheels to distance traveled.
         * To find the number of mm that our wheels need to travel, we just need to multiply the
         * requested angle in radians by the radius of our turning circle, or half the width of the robot.
         */
        double targetMm =   AngleUnit.DEGREES.toRadians(angle) *
                            (Constants.Drive.trackWidthMM/2) *
                            Constants.Drive.ticksPerMM;
        /*
         * We need to set the left motor to the inverse of the target so that we rotate instead
         * of driving straight.
         */
        driveState = DriveState.AUTO_ROTATING;
        leftDrive.setTargetPosition((int) targetMm);
        rightDrive.setTargetPosition((int) -targetMm);

        leftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        leftDrive.setPower(Constants.Drive.turnSpeed);
        rightDrive.setPower(Constants.Drive.turnSpeed);

        //Same rule as linear driving, return true when we are within our tolerance, otherwise return false.
        return Math.abs(targetMm - leftDrive.getCurrentPosition()) <
                (3*Constants.Drive.ticksPerMM) &&
                Math.abs(-targetMm - rightDrive.getCurrentPosition()) <
                (3*Constants.Drive.ticksPerMM);
    }

    public void resetEncoders(){
        driveState = DriveState.RESETTING;
        leftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    }
}

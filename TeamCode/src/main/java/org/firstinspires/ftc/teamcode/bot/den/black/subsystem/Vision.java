package org.firstinspires.ftc.teamcode.bot.den.black.subsystem;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.bot.den.black.Alliance;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagGameDatabase;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

import java.util.List;

public class Vision {
    private enum ShootingTarget {
        HIVE_UP_RED(-12, -12),
        HIVE_DOWN_RED(12, -12),
        HIVE_UP_BLUE(12, 12),
        HIVE_DOWN_BLUE(-12, 12);

        public double x;
        public double y;
        ShootingTarget(double x, double y){
            this.x = x;
            this.y = y;
        }
    }
    private ShootingTarget currentTarget = ShootingTarget.HIVE_UP_RED;
    private final Telemetry telemetry;
    private AprilTagProcessor myAprilTagProcessor;
    private VisionPortal myVisionPortal;
    private Alliance alliance = Alliance.RED;
    private Pose2D robotPose = new Pose2D(DistanceUnit.INCH,0.0,0.0,AngleUnit.DEGREES, 0.0);
    private final Position cameraPosition = new Position(DistanceUnit.INCH,
            2.8, 3.0, 11.0, 0);
    private final YawPitchRollAngles cameraOrientation = new YawPitchRollAngles(AngleUnit.DEGREES,
            20, -30, 0, 0);
    private boolean targetAvailable = false;

    public Vision(Telemetry telemetry){
        this.telemetry=telemetry;
    }

    public void init(HardwareMap hardwareMap){
        // Create a new AprilTag Processor Builder object.
        myAprilTagProcessor = new AprilTagProcessor.Builder()

                // The following default settings are available to un-comment and edit as needed.
                .setDrawAxes(true)  // changed in V12.0
                .setDrawCubeProjection(true)
                .setDrawTagOutline(true)
                .setTagFamily(AprilTagProcessor.TagFamily.TAG_36h11)
                .setTagLibrary(AprilTagGameDatabase.getBioBuzzTagLibrary())
                .setOutputUnits(DistanceUnit.INCH, AngleUnit.DEGREES)
                .setCameraPose(cameraPosition, cameraOrientation)

                // == CAMERA CALIBRATION ==
                // If you do not manually specify calibration parameters, the SDK will attempt
                // to load a predefined calibration for your camera.
                //.setLensIntrinsics(578.272, 578.272, 402.145, 221.506)
                // ... these parameters are fx, fy, cx, cy.

                .build();

        myVisionPortal = VisionPortal.easyCreateWithDefaults(
                hardwareMap.get(
                        WebcamName.class,
                        "Webcam 1"),
                myAprilTagProcessor
        );
    }

    private void setTarget(int id, Alliance alliance){
       if (alliance == Alliance.RED){
           if(id >= 30 && id <= 33){
               currentTarget = ShootingTarget.HIVE_DOWN_RED;
               targetAvailable = true;
           } else if(id >= 34 && id <= 37){
               currentTarget = ShootingTarget.HIVE_UP_RED;
               targetAvailable = true;
           }
       } else {
           if(id >= 38 && id <= 41){
               currentTarget = ShootingTarget.HIVE_DOWN_BLUE;
               targetAvailable = true;
           } else if(id >= 42 && id <= 45){
               currentTarget = ShootingTarget.HIVE_UP_BLUE;
               targetAvailable = true;
           }
       }
    }

    public void updatePose() {
        List<AprilTagDetection> currentDetections = myAprilTagProcessor.getDetections();
        telemetry.addData("# AprilTags Detected", currentDetections.size());
        targetAvailable = false;
        // Step through the list of detections and display info for each one.
        for (AprilTagDetection detection : currentDetections) {
            if (detection instanceof AprilTagSingleDetection) {
                AprilTagSingleDetection singleDet = (AprilTagSingleDetection) detection;
                if (singleDet.metadata != null) {
                    //If we want to shoot towards the april tag in view, set the target
                    setTarget(singleDet.id, alliance);

                    //Update the pose regardless of what tag we are looking at
                    robotPose = new Pose2D(
                            DistanceUnit.INCH,
                            detection.robotPose.getPosition().x,
                            detection.robotPose.getPosition().y,
                            AngleUnit.DEGREES,
                            detection.robotPose.getOrientation().getYaw(AngleUnit.DEGREES));

                    //Output the tag seen and robot pose to telemetry
                    telemetry.addLine(String.format("\n==== (ID %d) %s", singleDet.id, singleDet.metadata.name));
                    telemetry.addLine(String.format("Robot Pose %6.1f in, %6.1f in, %6.1f deg",
                            robotPose.getX(DistanceUnit.INCH),
                            robotPose.getY(DistanceUnit.INCH),
                            robotPose.getHeading(AngleUnit.DEGREES)));
                } else {
                    //Else, say we are seeing an invalid tag
                    telemetry.addLine(String.format("\n==== (ID %d) Unknown", singleDet.id));
                    telemetry.addLine(String.format("Center %6.0f %6.0f   (pixels)", singleDet.center.x, singleDet.center.y));
                }
            }
        }
        //If a target to shoot at is available, show true
        telemetry.addData("Target Available", targetAvailable);
    }

    public Pose2D getRobotPose(){
        return robotPose;
    }

    public double getAngleToTarget(){
        //Calculate x/y offsets from goal.
        double xOffset = currentTarget.x - robotPose.getX(DistanceUnit.INCH);
        double yOffset = currentTarget.y - robotPose.getY(DistanceUnit.INCH);

        //Determine angle to goal in radians
        return Math.atan2(yOffset, xOffset);
    }

    public double getDistanceToTarget(){
        //Calculate x/y offsets from goal
        double xOffset = currentTarget.x - robotPose.getX(DistanceUnit.INCH);
        double yOffset = currentTarget.y - robotPose.getY(DistanceUnit.INCH);

        //Determine distance to goal in inches
        return Math.hypot(xOffset, yOffset);
    }

    public boolean isTargetAvailable(){
        return targetAvailable;
    }
    public Alliance getAlliance(){
        return alliance;
    }

    public void setAlliance(Alliance newAlliance){
        alliance = newAlliance;
    }

    public void triggerProcessor(boolean enable){
        // Enable or disable the AprilTag processor.
        myVisionPortal.setProcessorEnabled(myAprilTagProcessor, enable);
    }
}

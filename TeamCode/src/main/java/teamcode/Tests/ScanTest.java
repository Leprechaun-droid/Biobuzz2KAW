package teamcode.Tests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;

import teamcode.RobotContainer.Robot;
import teamcode.Subsystems.Vision;

/**
 * (Hidden) Opens the camera and shows which CELL of each HIVE is up. Camera stream is on FTC Dashboard.
 * Runs during init too, so you can point the robot at the hive before pressing start.
 * Use it to check Vision.SCORING_CELL_IS_HIGH_Y: point at one CELL and see which name shows up.
 */
@Disabled
@TeleOp
public class ScanTest extends LinearOpMode {

    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        if (!robot.vision.start()) {
            telemetry.addLine("No camera named \"" + Vision.CAMERA_NAME + "\" in the config.");
            telemetry.update();
            waitForStart();
            return;
        }
        robot.vision.streamToDashboard(15);

        try {
            while (opModeInInit() || opModeIsActive()) {
                robot.vision.update();

                telemetry.addLine(robot.vision.status());
                for (Vision.Cell cell : Vision.Cell.values()) {
                    AprilTagClusterDetection d = robot.vision.getLastDetection(cell);
                    String seen = robot.vision.canSee(cell) ? "SEEN" : "-";
                    if (d != null && d.ftcPose != null) {
                        telemetry.addData(cell.name(), "%s  %d%%  range %.1f in  bearing %.1f  elev %.1f",
                                seen, d.percentClusterFound, d.ftcPose.range, d.ftcPose.bearing, d.ftcPose.elevation);
                    } else {
                        telemetry.addData(cell.name(), seen);
                    }
                }
                telemetry.update();
            }
        } finally {
            robot.vision.close();
            robot.stop();
        }
    }
}

package teamcode.OpModes.Auto;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import teamcode.RobotContainer.Robot;

/**
 * Timed park: no odometry, no paths. Waits START_DELAY_SEC, drives at the set powers for
 * DRIVE_SEC, then stops. Use it when the Pedro autos can't be trusted.
 *
 * Tune in FTC Dashboard under "TimedParkAuto" (or edit the numbers here):
 *   FORWARD_POWER  + = forward, - = backward (0..1)
 *   STRAFE_POWER   + = right,   - = left     (0..1)
 *   DRIVE_SEC      how long to drive
 * PLACEHOLDERS: check on the field how far 1 second goes at these powers.
 */
@Config
@Autonomous(name = "Timed Park", group = "Timed")
public class TimedParkAuto extends LinearOpMode {
    public static double START_DELAY_SEC = 0;
    public static double FORWARD_POWER = 0.4;
    public static double STRAFE_POWER = 0;
    public static double DRIVE_SEC = 1.0;

    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap); // also locks the turret straight
        try {
            telemetry.addData("Timed Park", "delay %.1f s, then forward %.2f / strafe %.2f for %.1f s",
                    START_DELAY_SEC, FORWARD_POWER, STRAFE_POWER, DRIVE_SEC);
            telemetry.update();
            waitForStart();

            ElapsedTime timer = new ElapsedTime();
            while (opModeIsActive() && timer.seconds() < START_DELAY_SEC) {
                idle();
            }

            timer.reset();
            while (opModeIsActive() && timer.seconds() < DRIVE_SEC) {
                // Drivetrain takes stick values: vertical is negative for forward, strafe positive for right.
                robot.drivetrain.updateDriveMotorPowers(-FORWARD_POWER, 0, STRAFE_POWER);
                telemetry.addData("driving", "%.1f / %.1f s", timer.seconds(), DRIVE_SEC);
                telemetry.update();
            }
            robot.drivetrain.updateDriveMotorPowers(0, 0, 0);

            while (opModeIsActive()) {
                telemetry.addLine("Parked.");
                telemetry.update();
                idle();
            }
        } finally {
            robot.stop();
        }
    }
}

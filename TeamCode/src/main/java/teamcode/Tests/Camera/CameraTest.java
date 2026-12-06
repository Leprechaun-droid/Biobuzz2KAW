package teamcode.Tests.Camera;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;

import teamcode.RobotContainer.Robot;
import teamcode.Subsystems.Vision;

@TeleOp
public class CameraTest extends LinearOpMode {


    private Vision vision;



    public void runOpMode(){
        vision = new Vision(hardwareMap);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());





            vision.initCamera();
            vision.streamToDashboard(120);

            waitForStart();
            while (opModeIsActive()) {

                telemetry.addData("Camera Status: ", "Working");

                telemetry.update();

            }


            FtcDashboard.getInstance().stopCameraStream();
            vision.closePortal();




    }



}

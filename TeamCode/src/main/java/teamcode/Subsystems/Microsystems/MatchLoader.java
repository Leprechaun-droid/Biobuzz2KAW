package teamcode.Subsystems.Microsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

/** Match loader: the deployable flower intake ramp (goBILDA torque servo, config name "matchLoader"). */
@Config
public class MatchLoader {

    // PLACEHOLDERS - tune on the robot (FTC Dashboard -> MatchLoader)
    public static double restPos = 0.0;
    public static double activatePos = 0.5;

    private final Servo matchLoader;
    private boolean activated = false;
    private double lastCommand = Double.NaN;

    // false = never written, servo stays limp (see RobotContainer/Tuned)
    private boolean enabled = true;
    public void setEnabled(boolean on) { enabled = on; }
    //check this later on
    public void toggle() {
        activated = !activated;
        command(activated ? activatePos : restPos);
    }
    public boolean isEnabled() { return enabled; }

    public MatchLoader(HardwareMap hardwareMap) {
        matchLoader = hardwareMap.get(Servo.class, "left_matchLoader_servo");
        //ADD THE RIGHT MATCHLOADER SERVO
    }

    public boolean isActivated() { return activated; }

    public void lowerMatchLoader() {
        activated = true;
        command(activatePos);
    }
    public void raiseMatchLoader() {
        activated = false;
        command(restPos);
    }

    private void command(double position) {
        if (!enabled || position == lastCommand) return;
        matchLoader.setPosition(position);
        lastCommand = position;
    }
}

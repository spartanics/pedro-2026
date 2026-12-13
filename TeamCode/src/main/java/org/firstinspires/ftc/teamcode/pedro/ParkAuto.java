package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.deadline;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.ivy.groups.Groups;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous
public class ParkAuto extends LinearOpMode {

    private Follower follower;
    private LauncherPackage launcher;
    private Aim aim;
    private IntakePackage intake;
    private Constants.TeleopMode teleopMode = Constants.TeleopMode.NOT_SET;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    //BestPath points

    private final Pose start = poseFactory.of(25.4054, 131.9473, 270);
    private final Pose path1 = poseFactory.of(57.9612, 112.8787, 270);
    private final Pose path1Control1 = poseFactory.of(25.3869, 111.3198, 0);
    private final Pose point2Start = poseFactory.of(57.9612, 112.8787, 0);
    private final Pose point2 = poseFactory.of(14.1588, 118.1771, 0);
    private final Pose point2Control1 = poseFactory.of(30.7515, 126.3608, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return deadline(
                sequential(
                        launcher.autoTurret90Deg(),
                        follow(follower, path1()),
                        launcher.autoTotalLaunch(),
                        follow(follower, path2())
                ),
                Groups.loop(launcher.turretCorrecting(Position.x, Position.y, Position.rh))

        );
    }
    @Override
    public void runOpMode() {
        while (teleopMode == Constants.TeleopMode.NOT_SET) {
            if (gamepad1.yWasPressed()) {
                teleopMode = Constants.TeleopMode.RED;
            }
            if (gamepad1.xWasPressed()) {
                teleopMode = Constants.TeleopMode.BLUE;
            }
            telemetry.addLine("Press x for blue, and y for red");
            telemetry.update();
        }
        aim = new Aim(hardwareMap, telemetry, teleopMode);
        intake = new IntakePackage(hardwareMap, gamepad1, telemetry);
        launcher = new LauncherPackage(hardwareMap, gamepad1, telemetry, aim, teleopMode);
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
        intake.setFlowerUp();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            aim.update();
            launcher.update(Position.x, Position.y, Position.rh);
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
            Position.x = follower.pose().x();
            Position.y = follower.pose().y();
            Position.rh = follower.pose().heading(); //0 is right, pi / 2 is up
        }
    }

    //auto2Tips
    public Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }
}


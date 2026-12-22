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

    private final Pose start = poseFactory.of(60.6044, 132.694, 90);
    private final Pose shootPose1 = poseFactory.of(58.8145, 110.9588, 90);
    private final Pose flower1Start = poseFactory.of(58.8145, 110.9588, 90);
    private final Pose flower1 = poseFactory.of(46.1579, 128.3101, 90);
    private final Pose flower1Control1 = poseFactory.of(47.391, 112.6012, 0);
    private final Pose parkStart = poseFactory.of(46.1579, 128.3101, 90);
    private final Pose park = poseFactory.of(8.7581, 114.9282, 90);

    // Autonomous routine
    public Command autoRoutine() {
        return deadline(
                sequential(
                        launcher.autoTurret180Deg(),
                        follow(follower, shootPose1()),
                        launcher.autoTotalLaunch(),
                        parallel(
                            follow(follower, flower1()),
                            intake.armDown()
                        ),
                        intake.runIntakeFor(2),
                        launcher.autoTotalLaunch(),
                        follow(follower, park())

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

    public Path shootPose1() {
        return Paths.line(start, shootPose1).linear(start, shootPose1);
    }

    public Path flower1() {
        return Paths.curve(flower1Start, flower1Control1, flower1).linear(flower1Start, flower1);
    }

    public Path park() {
        return Paths.line(parkStart, park).linear(parkStart, park);
    }
}
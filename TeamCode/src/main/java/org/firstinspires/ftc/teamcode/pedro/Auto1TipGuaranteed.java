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
public class Auto1TipGuaranteed extends LinearOpMode {

    private Follower follower;
    private LauncherPackage launcher;
    private Aim aim;
    private IntakePackage intake;
    private Constants.TeleopMode teleopMode = Constants.TeleopMode.NOT_SET;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    //BestPath points

    private final Pose start = poseFactory.of(10.1746, 25.138, 90);
    private final Pose shootPose1 = poseFactory.of(57.1742, 24.8081, 90);
    private final Pose flower1Start = poseFactory.of(57.1742, 24.8081, 90);
    private final Pose flower1 = poseFactory.of(17.0572, 48.9617, 180);
    private final Pose flower1Control1 = poseFactory.of(29.4038, 41.6898, 0);
    private final Pose point3Start = poseFactory.of(17.0572, 48.9617, 180);
    private final Pose point3 = poseFactory.of(57.0015, 24.84, 90);
    private final Pose point4Start = poseFactory.of(57.0015, 24.84, 0);
    private final Pose point4 = poseFactory.of(13.9879, 98.6626, 0);
    private final Pose point4Control1 = poseFactory.of(6.2172, 46.7431, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return deadline(
                sequential(
                        launcher.autoTurret90Deg(),
                        follow(follower, shootPose1()),
                        launcher.autoTotalLaunch(),
                        intake.armDown(),
                        follow(follower, flower1()),
                        intake.runIntakeFor(2),
                        follow(follower, path3()),
                        launcher.autoTotalLaunch(),
                        follow(follower, path4())
                        //intake.armUp(),
                        //check aprilTag
                        //(aim.hiveOriginalPose()) ? auto2Tips() : backUpauto1Tip()
                        //hiveOriginalPose() takes backUpauto1Tip all the time
                        //auto2Tips()
                ),
                Groups.loop(launcher.turretCorrecting(Position.x, Position.y, Position.rh))

        );
    }

//    public Command auto2Tips() {
//        return deadline(
//                sequential(
//                        parallel(
//                                intake.runIntakeFor(2),
//                                follow(follower, shootPose2()),
//                                sequential(waitMs(750), intake.armUp())
//                        ),
//                        launcher.autoTurret90Deg(),
//                        launcher.autoTotalLaunch(),
//                        intake.armDown(),
//                        follow(follower, flower2()), //real path to flower
//                        intake.runIntakeFor(2),
//                        parallel(
//                                intake.runIntakeFor(2),
//                                follow(follower, shootPose3()),
//                                sequential(waitMs(1000), intake.armUp())
//                        ),
//                        parallel(
//                        launcher.autoTurret90Deg(),
//                        intake.armUp()
//                        ),
//                        launcher.autoTotalLaunch(),
//                        follow(follower, park())
//                ),
//                Groups.loop(launcher.turretCorrecting(Position.x, Position.y, Position.rh))
//
//        );
//    }

//    public Command backUpauto1Tip() {
//        return deadline(
//                sequential(
//                        launcher.autoTurret90Deg(),
//                        follow(follower, backupShootBask1()),//backupShootAndScore(),
//                        launcher.autoTotalLaunch(),
//                        intake.armDown(),
//
//                        follow(follower, backupShootBask2()),
//
//                        intake.runIntakeFor(2),
//                        parallel(
//                                follow(follower, backupPark()),//backupShootAndScore(),
//                                launcher.autoTotalLaunch()
//                        ),
//                        intake.armUp()
//                ),
//                Groups.loop(launcher.turretCorrecting(Position.x, Position.y, Position.rh))
//
//        );
//    }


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
        return Paths.curve(flower1Start, flower1Control1, flower1).linear(flower1Start, flower1)
                .with(
                        Constants.foresightConfig.maxPathSpeed.at(0.5) // 50% max path speed for this path only
                );
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }

}


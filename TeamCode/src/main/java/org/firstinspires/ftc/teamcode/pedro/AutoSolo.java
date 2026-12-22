package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.conditional;
import static com.pedropathing.ivy.groups.Groups.deadline;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.ivy.groups.Groups;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous
public class AutoSolo extends LinearOpMode {

    private Follower follower;
    private LauncherPackage launcher;
    private Aim aim;
    private IntakePackage intake;
    private Constants.TeleopMode teleopMode = Constants.TeleopMode.NOT_SET;


    // Autonomous routine
    public Command autoRoutine() {
        return deadline(
                sequential(
                        follow(follower, AutoSoloPointsAndPaths.shootPose1()),
                        launcher.autoTotalLaunch(),
                        parallel(
                            follow(follower, AutoSoloPointsAndPaths.flower1()),
                            intake.armDown()
                        ),

                        //intake.armUp(),
                        //check aprilTag
                        //(aim.hiveOriginalPose()) ? auto2Tips() : backUpauto1Tip()
                        //hiveOriginalPose() takes backUpauto1Tip all the time
                        parallel(
                            intake.runIntakeFor(2),
                            launcher.findTagsFor(2)
                        ),

                        conditional(
                                () -> launcher.didSeeTag(),
                                auto2TipsNoGarden(),
                                backUpauto1NoGarden()
                        )
                ),
                Groups.loop(launcher.turretCorrecting(Position.x, Position.y, Position.rh))

        );
    }


    public Command auto3Tips() {
        return deadline(
                sequential(
                        parallel(
                            intake.armUp(),
                            follow(follower, AutoSoloPointsAndPaths.shootPose2())
                        ),
                        launcher.autoTotalLaunch(),
                        intake.armDown(),
                        follow(follower, AutoSoloPointsAndPaths.flower2()), //real path to flower
                        intake.runIntakeFor(2),
                        launcher.autoTotalLaunch(),
                        parallel(
                            intake.armUp(),
                            follow(follower, AutoSoloPointsAndPaths.allianceTake()),
                            intake.runIntakeFor(2)
                        ),
                        follow(follower, AutoSoloPointsAndPaths.shootPose3()),
                        launcher.autoTotalLaunch(),
                        parallel(
                            follow(follower, AutoSoloPointsAndPaths.gardenPoseShootPose()),
                            intake.runIntakeFor(2)
                        ),
                        launcher.autoTotalLaunch(),
                        follow(follower, AutoSoloPointsAndPaths.park())


                ),
                Groups.loop(launcher.turretCorrecting(Position.x, Position.y, Position.rh))

        );
    }


    public Command auto2TipsNoGarden() {
        return deadline(
                sequential(
                        parallel(
                                intake.armUp(),
                                follow(follower, AutoSoloPointsAndPaths.nOGARDENShootPose2())
                        ),
                        launcher.autoTotalLaunch(),
                        intake.armDown(),
                        follow(follower, AutoSoloPointsAndPaths.nOGARDENFlower2()), //real path to flower
                        intake.runIntakeFor(2),
                        launcher.autoTotalLaunch(),
                        parallel(
                                intake.armUp(),
                                follow(follower, AutoSoloPointsAndPaths.nOGARDENAllianceTake()),
                                intake.runIntakeFor(2)
                        ),
                        follow(follower, AutoSoloPointsAndPaths.nOGARDENShootPose3()),
                        launcher.autoTotalLaunch(),
                        follow(follower, AutoSoloPointsAndPaths.park())


                ),
                Groups.loop(launcher.turretCorrecting(Position.x, Position.y, Position.rh))

        );
    }

    public Command backUpauto1NoGarden() {
        return deadline(
                sequential(

                        follow(follower, AutoSoloPointsAndPaths.noGarden1ShootPose2()),//backupShootAndScore(),
                        launcher.autoTotalLaunch(),
                        intake.armDown(),

                        follow(follower, AutoSoloPointsAndPaths.noGarden1Flower2()),
                        intake.runIntakeFor(2),
                        launcher.autoTotalLaunch(),
                        follow(follower, AutoSoloPointsAndPaths.noGardenAllianceTake1()),
                        deadline(
                                follow(follower, AutoSoloPointsAndPaths.noGarden1AllianceTake2()),
                                intake.runIntakeFor(30)
                        ),
                        follow(follower, AutoSoloPointsAndPaths.noGarden1ShootPose3()),
                        launcher.autoTotalLaunch(),
                        follow(follower, AutoSoloPointsAndPaths.noGarden1Park())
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
        follower.setPose(AutoSoloPointsAndPaths.start);
        follower.update();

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
}


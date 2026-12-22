package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.conditional;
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
public class AutoSolo extends LinearOpMode {

    private Follower follower;
    private LauncherPackage launcher;
    private Aim aim;
    private IntakePackage intake;
    private Constants.TeleopMode teleopMode = Constants.TeleopMode.NOT_SET;

    private final PoseFactory poseFactory = PoseFactory.degrees();


    //BestPath points

    private final Pose start = poseFactory.of(58.8836, 9.3907, 90);
    private final Pose shootPose1 = poseFactory.of(58.9392, 24.4158, 90);
    private final Pose flower1Start = poseFactory.of(58.9392, 24.4158, 90);
    private final Pose flower1 = poseFactory.of(17.2533, 46.8044, 180);
    private final Pose flower1Control1 = poseFactory.of(27.4426, 36.983, 0);
    private final Pose shootPose2Start = poseFactory.of(17.2533, 46.8044, 180);
    private final Pose shootPose2 = poseFactory.of(58.16, 116.7051, 90);
    private final Pose shootPose2Control1 = poseFactory.of(35.7664, 50.5537, 0);
    private final Pose shootPose2Control2 = poseFactory.of(13.3945, 127.8255, 0);
    private final Pose flower2Start = poseFactory.of(58.16, 116.7051, 90);
    private final Pose flower2 = poseFactory.of(49.0747, 128.2266, 90);
    private final Pose allianceTakeStart = poseFactory.of(49.0747, 128.2266, 90);
    private final Pose allianceTake = poseFactory.of(10.2902, 80.2729, 9180);
    private final Pose allianceTakeControl1 = poseFactory.of(35.7974, 118.9787, 0);
    private final Pose allianceTakeControl2 = poseFactory.of(39.6377, 71.6372, 0);
    private final Pose shootPose3Start = poseFactory.of(10.2902, 80.2729, 180);
    private final Pose shootPose3 = poseFactory.of(36.7496, 18.6799, 180);
    private final Pose gardenPoseShootPoseStart = poseFactory.of(36.7496, 18.6799, 180);
    private final Pose gardenPoseShootPose = poseFactory.of(10.2904, 9.3312, 180);
    private final Pose gardenPoseShootPoseControl1 = poseFactory.of(38.1632, 5.5465, 0);
    private final Pose parkStart = poseFactory.of(10.2904, 9.3312, 180);
    private final Pose park = poseFactory.of(10.8805, 90.7341, 180);
    private final Pose parkControl1 = poseFactory.of(23.4756, 42.2134, 0);


    //NO GARDEN


    private final Pose nOGARDENstart = poseFactory.of(58.8836, 9.3907, 90);
    private final Pose nOGARDENShootPose1 = poseFactory.of(58.9392, 24.4158, 90);
    private final Pose nOGARDENFlower1Start = poseFactory.of(58.9392, 24.4158, 90);
    private final Pose nOGARDENFlower1 = poseFactory.of(17.2533, 46.8044, 180);
    private final Pose nOGARDENFlower1Control1 = poseFactory.of(27.4426, 36.983, 0);
    private final Pose nOGARDENShootPose2Start = poseFactory.of(17.2533, 46.8044, 180);
    private final Pose nOGARDENShootPose2 = poseFactory.of(58.16, 116.7051, 90);
    private final Pose nOGARDENShootPose2Control1 = poseFactory.of(35.7664, 50.5537, 0);
    private final Pose nOGARDENShootPose2Control2 = poseFactory.of(13.3945, 127.8255, 0);
    private final Pose nOGARDENFlower2Start = poseFactory.of(58.16, 116.7051, 90);
    private final Pose nOGARDENFlower2 = poseFactory.of(49.0747, 128.2266, 90);
    private final Pose nOGARDENAllianceTakeStart = poseFactory.of(49.0747, 128.2266, 90);
    private final Pose nOGARDENAllianceTake = poseFactory.of(10.2902, 80.2729, 9180);
    private final Pose nOGARDENAllianceTakeControl1 = poseFactory.of(35.7974, 118.9787, 0);
    private final Pose nOGARDENAllianceTakeControl2 = poseFactory.of(39.6377, 71.6372, 0);
    private final Pose nOGARDENShootPose3Start = poseFactory.of(10.2902, 80.2729, 180);
    private final Pose nOGARDENShootPose3 = poseFactory.of(36.7496, 18.6799, 180);
    private final Pose nOGARDENParkStart = poseFactory.of(36.7496, 18.6799, 180);
    private final Pose nOGARDENPark = poseFactory.of(9.8638, 95.3021, 180);
    private final Pose nOGARDENParkControl1 = poseFactory.of(38.1632, 5.5465, 0);




    //Backup path; 1st miss
    private final Pose point11stMissesstart = poseFactory.of(17.25, 46.8, 180);
    private final Pose point11stMissesShootPose2 = poseFactory.of(57.2, 15.0546, 90);
    private final Pose point21stMissesFlower2Start = poseFactory.of(57.2, 15.0546, 90);
    private final Pose point21stMissesFlower2 = poseFactory.of(49.0747, 128.2266, 90);
    private final Pose point21stMissesFlower2Control1 = poseFactory.of(67.2204, 83.7606, 0);
    private final Pose point31stMissesShootPose3Start = poseFactory.of(49.0747, 128.2266, 90);
    private final Pose point31stMissesShootPose3 = poseFactory.of(10.2902, 80.2729, 9180);
    private final Pose point31stMissesShootPose3Control1 = poseFactory.of(35.7974, 118.9787, 0);
    private final Pose point31stMissesShootPose3Control2 = poseFactory.of(39.6377, 71.6372, 0);
    private final Pose point41stMisses1stMissesShootPose4Start = poseFactory.of(10.2902, 80.2729, 180);
    private final Pose point41stMisses1stMissesShootPose4 = poseFactory.of(56.909, 126.9435, 180);
    private final Pose point51stMissesGardenPoseShootPoseStart = poseFactory.of(56.909, 126.9435, 180);
    private final Pose point51stMissesGardenPoseShootPose = poseFactory.of(10.2904, 9.3312, 180);
    private final Pose point51stMissesGardenPoseShootPoseControl1 = poseFactory.of(85.5219, 16.8529, 0);
    private final Pose point61stMissesParkStart = poseFactory.of(10.2904, 9.3312, 180);
    private final Pose point61stMissesPark = poseFactory.of(10.8805, 90.7341, 180);
    private final Pose point61stMissesParkControl1 = poseFactory.of(23.4756, 42.2134, 0);

    //backup 2nd miss on Main

    private final Pose onMainMiss1start = poseFactory.of(10.29, 80.27, 180);
    private final Pose onMainMiss1AllianceTake = poseFactory.of(53.169, 122.6183, 180);
    private final Pose onMainMiss1AllianceTakeControl1 = poseFactory.of(30.1442, 122.2852, 0);
    private final Pose onMainMiss1GardenPoseShootPoseStart = poseFactory.of(53.169, 122.6183, 180);
    private final Pose onMainMiss1GardenPoseShootPose = poseFactory.of(10.3971, 9.2246, 180);
    private final Pose onMainMiss1GardenPoseShootPoseControl1 = poseFactory.of(85.5219, 16.8529, 0);
    private final Pose onMainMiss1ParkStart = poseFactory.of(10.3971, 9.2246, 180);
    private final Pose onMainMiss1Park = poseFactory.of(10.8805, 90.7341, 180);
    private final Pose onMainMiss1ParkControl1 = poseFactory.of(23.4756, 42.2134, 0);


    //backup 2 on backup1

    private final Pose onBackUp1Miss1start = poseFactory.of(10.2917, 9.33, 180);
    private final Pose onBackUp1Miss1GardenPoseShootPose = poseFactory.of(54.7692, 116.8482, 180);
    private final Pose onBackUp1Miss1GardenPoseShootPoseControl1 = poseFactory.of(83.4953, 29.2259, 0);
    private final Pose onBackUp1Miss1ParkStart = poseFactory.of(54.7692, 116.8482, 180);
    private final Pose onBackUp1Miss1Park = poseFactory.of(10.8805, 90.7341, 180);





    // Autonomous routine
    public Command autoRoutine() {
        return deadline(
                sequential(
                        follow(follower, shootPose1()),
                        launcher.autoTotalLaunch(),
                        parallel(
                            follow(follower, flower1()),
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
                        auto2TipsNoGarden()
//                        conditional(
//                                () -> launcher.didSeeTag(),
//                                auto3Tips()
//                                backUpauto1Tip()
//                        )
                ),
                Groups.loop(launcher.turretCorrecting(Position.x, Position.y, Position.rh))

        );
    }


    public Command auto3Tips() {
        return deadline(
                sequential(
                        parallel(
                            intake.armUp(),
                            follow(follower, shootPose2())
                        ),
                        launcher.autoTotalLaunch(),
                        intake.armDown(),
                        follow(follower, flower2()), //real path to flower
                        intake.runIntakeFor(2),
                        launcher.autoTotalLaunch(),
                        parallel(
                            intake.armUp(),
                            follow(follower, allianceTake()),
                            intake.runIntakeFor(2)
                        ),
                        follow(follower, shootPose3()),
                        launcher.autoTotalLaunch(),
                        parallel(
                            follow(follower, gardenPoseShootPose()),
                            intake.runIntakeFor(2)
                        ),
                        launcher.autoTotalLaunch(),
                        follow(follower, park())


                ),
                Groups.loop(launcher.turretCorrecting(Position.x, Position.y, Position.rh))

        );
    }


    public Command auto2TipsNoGarden() {
        return deadline(
                sequential(
                        parallel(
                                intake.armUp(),
                                follow(follower, nOGARDENShootPose2())
                        ),
                        launcher.autoTotalLaunch(),
                        intake.armDown(),
                        follow(follower, nOGARDENFlower2()), //real path to flower
                        intake.runIntakeFor(2),
                        launcher.autoTotalLaunch(),
                        parallel(
                                intake.armUp(),
                                follow(follower, nOGARDENAllianceTake()),
                                intake.runIntakeFor(2)
                        ),
                        follow(follower, nOGARDENShootPose3()),
                        launcher.autoTotalLaunch(),
                        follow(follower, park())


                ),
                Groups.loop(launcher.turretCorrecting(Position.x, Position.y, Position.rh))

        );
    }

//    public Command backUpauto1Tip() {
//        return deadline(
//                sequential(
//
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

    public Path shootPose2() {
        return Paths.curve(shootPose2Start, shootPose2Control1, shootPose2Control2, shootPose2).linear(shootPose2Start, shootPose2);
    }

    public Path flower2() {
        return Paths.line(flower2Start, flower2).linear(flower2Start, flower2);
    }

    public Path allianceTake() {
        return Paths.curve(allianceTakeStart, allianceTakeControl1, allianceTakeControl2, allianceTake).linear(allianceTakeStart, allianceTake);
    }

    public Path shootPose3() {
        return Paths.line(shootPose3Start, shootPose3).linear(shootPose3Start, shootPose3);
    }

    public Path gardenPoseShootPose() {
        return Paths.curve(gardenPoseShootPoseStart, gardenPoseShootPoseControl1, gardenPoseShootPose).linear(gardenPoseShootPoseStart, gardenPoseShootPose);
    }

    public Path park() {
        return Paths.curve(parkStart, parkControl1, park).linear(parkStart, park);
    }



    //NOGARDEN



    public Path nOGARDENShootPose1() {
        return Paths.line(nOGARDENstart, nOGARDENShootPose1).linear(start, nOGARDENShootPose1);
    }

    public Path nOGARDENFlower1() {
        return Paths.curve(nOGARDENFlower1Start, nOGARDENFlower1Control1, nOGARDENFlower1).linear(nOGARDENFlower1Start, nOGARDENFlower1);
    }

    public Path nOGARDENShootPose2() {
        return Paths.curve(nOGARDENShootPose2Start, nOGARDENShootPose2Control1, nOGARDENShootPose2Control2, nOGARDENShootPose2).linear(nOGARDENShootPose2Start, nOGARDENShootPose2);
    }

    public Path nOGARDENFlower2() {
        return Paths.line(nOGARDENFlower2Start, nOGARDENFlower2).linear(nOGARDENFlower2Start, nOGARDENFlower2);
    }

    public Path nOGARDENAllianceTake() {
        return Paths.curve(nOGARDENAllianceTakeStart, nOGARDENAllianceTakeControl1, nOGARDENAllianceTakeControl2, nOGARDENAllianceTake).linear(nOGARDENAllianceTakeStart, nOGARDENAllianceTake);
    }

    public Path nOGARDENShootPose3() {
        return Paths.line(nOGARDENShootPose3Start, nOGARDENShootPose3).linear(nOGARDENShootPose3Start, nOGARDENShootPose3);
    }

    public Path nOGARDENPark() {
        return Paths.curve(nOGARDENParkStart, nOGARDENParkControl1, nOGARDENPark).linear(nOGARDENParkStart, nOGARDENPark);
    }




    //backup 1st miss



    public Path path11stMissesShootPose2() {
        return Paths.line(point11stMissesstart, point11stMissesShootPose2).linear(start, point11stMissesShootPose2);
    }

    public Path path21stMissesFlower2() {
        return Paths.curve(point21stMissesFlower2Start, point21stMissesFlower2Control1, point21stMissesFlower2).linear(point21stMissesFlower2Start, point21stMissesFlower2);
    }

    public Path path31stMissesShootPose3() {
        return Paths.curve(point31stMissesShootPose3Start, point31stMissesShootPose3Control1, point31stMissesShootPose3Control2, point31stMissesShootPose3).linear(point31stMissesShootPose3Start, point31stMissesShootPose3);
    }

    public Path path41stMisses1stMissesShootPose4() {
        return Paths.line(point41stMisses1stMissesShootPose4Start, point41stMisses1stMissesShootPose4).linear(point41stMisses1stMissesShootPose4Start, point41stMisses1stMissesShootPose4);
    }

    public Path path51stMissesGardenPoseShootPose() {
        return Paths.curve(point51stMissesGardenPoseShootPoseStart, point51stMissesGardenPoseShootPoseControl1, point51stMissesGardenPoseShootPose).linear(point51stMissesGardenPoseShootPoseStart, point51stMissesGardenPoseShootPose);
    }

    public Path path61stMissesPark() {
        return Paths.curve(point61stMissesParkStart, point61stMissesParkControl1, point61stMissesPark).linear(point61stMissesParkStart, point61stMissesPark);
    }




    //backup 2nd miss on Main


    public Path onMainMiss1AllianceTake() {
        return Paths.curve(onMainMiss1start, onMainMiss1AllianceTakeControl1, onMainMiss1AllianceTake).linear(start, onMainMiss1AllianceTake);
    }

    public Path onMainMiss1GardenPoseShootPose() {
        return Paths.curve(onMainMiss1GardenPoseShootPoseStart, onMainMiss1GardenPoseShootPoseControl1, onMainMiss1GardenPoseShootPose).linear(onMainMiss1GardenPoseShootPoseStart, onMainMiss1GardenPoseShootPose);
    }

    public Path onMainMiss1Park() {
        return Paths.curve(onMainMiss1ParkStart, onMainMiss1ParkControl1, onMainMiss1Park).linear(onMainMiss1ParkStart, onMainMiss1Park);
    }



    //backup 2 on backup1



    public Path onBackUp1Miss1GardenPoseShootPose() {
        return Paths.curve(onBackUp1Miss1start, onBackUp1Miss1GardenPoseShootPoseControl1, onBackUp1Miss1GardenPoseShootPose).linear(start, onBackUp1Miss1GardenPoseShootPose);
    }

    public Path onBackUp1Miss1Park() {
        return Paths.line(onBackUp1Miss1ParkStart, onBackUp1Miss1Park).linear(onBackUp1Miss1ParkStart, onBackUp1Miss1Park);
    }

}


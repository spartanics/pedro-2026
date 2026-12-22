package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class AutoSoloPointsAndPaths {

    private static final PoseFactory poseFactory = PoseFactory.degrees();


    //BestPath points

    public static final Pose start = poseFactory.of(58.8836, 9.3907, 90);
    public static final Pose shootPose1 = poseFactory.of(58.9392, 24.4158, 90);
    public static final Pose flower1Start = poseFactory.of(58.9392, 24.4158, 90);
    public static final Pose flower1 = poseFactory.of(17.2533, 46.8044, 180);
    public static final Pose flower1Control1 = poseFactory.of(27.4426, 36.983, 0);
    public static final Pose shootPose2Start = poseFactory.of(17.2533, 46.8044, 180);
    public static final Pose shootPose2 = poseFactory.of(58.16, 116.7051, 90);
    public static final Pose shootPose2Control1 = poseFactory.of(35.7664, 50.5537, 0);
    public static final Pose shootPose2Control2 = poseFactory.of(13.3945, 127.8255, 0);
    public static final Pose flower2Start = poseFactory.of(58.16, 116.7051, 90);
    public static final Pose flower2 = poseFactory.of(49.0747, 128.2266, 90);
    public static final Pose allianceTakeStart = poseFactory.of(49.0747, 128.2266, 90);
    public static final Pose allianceTake = poseFactory.of(10.2902, 80.2729, 9180);
    public static final Pose allianceTakeControl1 = poseFactory.of(35.7974, 118.9787, 0);
    public static final Pose allianceTakeControl2 = poseFactory.of(39.6377, 71.6372, 0);
    public static final Pose shootPose3Start = poseFactory.of(10.2902, 80.2729, 180);
    public static final Pose shootPose3 = poseFactory.of(36.7496, 18.6799, 180);
    public static final Pose gardenPoseShootPoseStart = poseFactory.of(36.7496, 18.6799, 180);
    public static final Pose gardenPoseShootPose = poseFactory.of(10.2904, 9.3312, 180);
    public static final Pose gardenPoseShootPoseControl1 = poseFactory.of(38.1632, 5.5465, 0);
    public static final Pose parkStart = poseFactory.of(10.2904, 9.3312, 180);
    public static final Pose park = poseFactory.of(10.8805, 90.7341, 180);
    public static final Pose parkControl1 = poseFactory.of(23.4756, 42.2134, 0);


    //NO GARDEN


    public static final Pose nOGARDENstart = poseFactory.of(58.8836, 9.3907, 90);
    public static final Pose nOGARDENShootPose1 = poseFactory.of(58.9392, 24.4158, 90);
    public static final Pose nOGARDENFlower1Start = poseFactory.of(58.9392, 24.4158, 90);
    public static final Pose nOGARDENFlower1 = poseFactory.of(17.2533, 46.8044, 180);
    public static final Pose nOGARDENFlower1Control1 = poseFactory.of(27.4426, 36.983, 0);
    public static final Pose nOGARDENShootPose2Start = poseFactory.of(17.2533, 46.8044, 180);
    public static final Pose nOGARDENShootPose2 = poseFactory.of(58.16, 116.7051, 90);
    public static final Pose nOGARDENShootPose2Control1 = poseFactory.of(35.7664, 50.5537, 0);
    public static final Pose nOGARDENShootPose2Control2 = poseFactory.of(13.3945, 127.8255, 0);
    public static final Pose nOGARDENFlower2Start = poseFactory.of(58.16, 116.7051, 90);
    public static final Pose nOGARDENFlower2 = poseFactory.of(49.0747, 128.2266, 90);
    public static final Pose nOGARDENAllianceTakeStart = poseFactory.of(49.0747, 128.2266, 90);
    public static final Pose nOGARDENAllianceTake = poseFactory.of(10.2902, 80.2729, 9180);
    public static final Pose nOGARDENAllianceTakeControl1 = poseFactory.of(35.7974, 118.9787, 0);
    public static final Pose nOGARDENAllianceTakeControl2 = poseFactory.of(39.6377, 71.6372, 0);
    public static final Pose nOGARDENShootPose3Start = poseFactory.of(10.2902, 80.2729, 180);
    public static final Pose nOGARDENShootPose3 = poseFactory.of(36.7496, 18.6799, 180);
    public static final Pose nOGARDENParkStart = poseFactory.of(36.7496, 18.6799, 180);
    public static final Pose nOGARDENPark = poseFactory.of(9.8638, 95.3021, 180);
    public static final Pose nOGARDENParkControl1 = poseFactory.of(38.1632, 5.5465, 0);



    //No garden miss 1

    public static final Pose noGarden1start = poseFactory.of(17.25, 46.8, 180);
    public static final Pose noGarden1ShootPose2 = poseFactory.of(57.2, 15.0546, 90);
    public static final Pose noGarden1Flower2Start = poseFactory.of(57.2, 15.0546, 90);
    public static final Pose noGarden1Flower2 = poseFactory.of(49.0747, 128.2266, 90);
    public static final Pose noGarden1Flower2Control1 = poseFactory.of(67.2204, 83.7606, 0);
    public static final Pose noGardenAllianceTake1Start = poseFactory.of(49.0747, 128.2266, 90);
    public static final Pose noGardenAllianceTake1 = poseFactory.of(32.7963, 96.0591, 9180);
    public static final Pose noGarden1AllianceTake2Start = poseFactory.of(32.7963, 96.0591, 180);
    public static final Pose noGarden1AllianceTake2 = poseFactory.of(9.0747, 82.3775, 180);
    public static final Pose noGarden1AllianceTake2Control1 = poseFactory.of(40.5669, 80.0473, 0);
    public static final Pose noGarden1ShootPose3Start = poseFactory.of(9.0747, 82.3775, 180);
    public static final Pose noGarden1ShootPose3 = poseFactory.of(56.909, 126.9435, 180);
    public static final Pose noGarden1ParkStart = poseFactory.of(56.909, 126.9435, 180);
    public static final Pose noGarden1Park = poseFactory.of(7.3039, 123.568, 180);
    public static final Pose noGarden1ParkControl1 = poseFactory.of(25.6836, 113.2768, 0);


    //Backup path; 1st miss



    public static final Pose point11stMissesstart = poseFactory.of(17.25, 46.8, 180);
    public static final Pose point11stMissesShootPose2 = poseFactory.of(57.2, 15.0546, 90);
    public static final Pose point21stMissesFlower2Start = poseFactory.of(57.2, 15.0546, 90);
    public static final Pose point21stMissesFlower2 = poseFactory.of(49.0747, 128.2266, 90);
    public static final Pose point21stMissesFlower2Control1 = poseFactory.of(67.2204, 83.7606, 0);
    public static final Pose point31stMissesShootPose3Start = poseFactory.of(49.0747, 128.2266, 90);
    public static final Pose point31stMissesShootPose3 = poseFactory.of(10.2902, 80.2729, 9180);
    public static final Pose point31stMissesShootPose3Control1 = poseFactory.of(35.7974, 118.9787, 0);
    public static final Pose point31stMissesShootPose3Control2 = poseFactory.of(39.6377, 71.6372, 0);
    public static final Pose point41stMisses1stMissesShootPose4Start = poseFactory.of(10.2902, 80.2729, 180);
    public static final Pose point41stMisses1stMissesShootPose4 = poseFactory.of(56.909, 126.9435, 180);
    public static final Pose point51stMissesGardenPoseShootPoseStart = poseFactory.of(56.909, 126.9435, 180);
    public static final Pose point51stMissesGardenPoseShootPose = poseFactory.of(10.2904, 9.3312, 180);
    public static final Pose point51stMissesGardenPoseShootPoseControl1 = poseFactory.of(85.5219, 16.8529, 0);
    public static final Pose point61stMissesParkStart = poseFactory.of(10.2904, 9.3312, 180);
    public static final Pose point61stMissesPark = poseFactory.of(10.8805, 90.7341, 180);
    public static final Pose point61stMissesParkControl1 = poseFactory.of(23.4756, 42.2134, 0);

    //backup 2nd miss on Main

    public static final Pose onMainMiss1start = poseFactory.of(10.29, 80.27, 180);
    public static final Pose onMainMiss1AllianceTake = poseFactory.of(53.169, 122.6183, 180);
    public static final Pose onMainMiss1AllianceTakeControl1 = poseFactory.of(30.1442, 122.2852, 0);
    public static final Pose onMainMiss1GardenPoseShootPoseStart = poseFactory.of(53.169, 122.6183, 180);
    public static final Pose onMainMiss1GardenPoseShootPose = poseFactory.of(10.3971, 9.2246, 180);
    public static final Pose onMainMiss1GardenPoseShootPoseControl1 = poseFactory.of(85.5219, 16.8529, 0);
    public static final Pose onMainMiss1ParkStart = poseFactory.of(10.3971, 9.2246, 180);
    public static final Pose onMainMiss1Park = poseFactory.of(10.8805, 90.7341, 180);
    public static final Pose onMainMiss1ParkControl1 = poseFactory.of(23.4756, 42.2134, 0);


    //backup 2 on backup1

    public static final Pose onBackUp1Miss1start = poseFactory.of(10.2917, 9.33, 180);
    public static final Pose onBackUp1Miss1GardenPoseShootPose = poseFactory.of(54.7692, 116.8482, 180);
    public static final Pose onBackUp1Miss1GardenPoseShootPoseControl1 = poseFactory.of(83.4953, 29.2259, 0);
    public static final Pose onBackUp1Miss1ParkStart = poseFactory.of(54.7692, 116.8482, 180);
    public static final Pose onBackUp1Miss1Park = poseFactory.of(10.8805, 90.7341, 180);


    //auto2Tips
    public static Path shootPose1() {
        return Paths.line(start, shootPose1).linear(start, shootPose1);
    }

    public static Path flower1() {
        return Paths.curve(flower1Start, flower1Control1, flower1).linear(flower1Start, flower1);
    }

    public static Path shootPose2() {
        return Paths.curve(shootPose2Start, shootPose2Control1, shootPose2Control2, shootPose2).linear(shootPose2Start, shootPose2);
    }

    public static Path flower2() {
        return Paths.line(flower2Start, flower2).linear(flower2Start, flower2);
    }

    public static Path allianceTake() {
        return Paths.curve(allianceTakeStart, allianceTakeControl1, allianceTakeControl2, allianceTake).linear(allianceTakeStart, allianceTake);
    }

    public static Path shootPose3() {
        return Paths.line(shootPose3Start, shootPose3).linear(shootPose3Start, shootPose3);
    }

    public static Path gardenPoseShootPose() {
        return Paths.curve(gardenPoseShootPoseStart, gardenPoseShootPoseControl1, gardenPoseShootPose).linear(gardenPoseShootPoseStart, gardenPoseShootPose);
    }

    public static Path park() {
        return Paths.curve(parkStart, parkControl1, park).linear(parkStart, park);
    }



    //NOGARDEN



    public static Path nOGARDENShootPose1() {
        return Paths.line(nOGARDENstart, nOGARDENShootPose1).linear(nOGARDENstart, nOGARDENShootPose1);
    }

    public static Path nOGARDENFlower1() {
        return Paths.curve(nOGARDENFlower1Start, nOGARDENFlower1Control1, nOGARDENFlower1).linear(nOGARDENFlower1Start, nOGARDENFlower1);
    }

    public static Path nOGARDENShootPose2() {
        return Paths.curve(nOGARDENShootPose2Start, nOGARDENShootPose2Control1, nOGARDENShootPose2Control2, nOGARDENShootPose2).linear(nOGARDENShootPose2Start, nOGARDENShootPose2);
    }

    public static Path nOGARDENFlower2() {
        return Paths.line(nOGARDENFlower2Start, nOGARDENFlower2).linear(nOGARDENFlower2Start, nOGARDENFlower2);
    }

    public static Path nOGARDENAllianceTake() {
        return Paths.curve(nOGARDENAllianceTakeStart, nOGARDENAllianceTakeControl1, nOGARDENAllianceTakeControl2, nOGARDENAllianceTake).linear(nOGARDENAllianceTakeStart, nOGARDENAllianceTake);
    }

    public static Path nOGARDENShootPose3() {
        return Paths.line(nOGARDENShootPose3Start, nOGARDENShootPose3).linear(nOGARDENShootPose3Start, nOGARDENShootPose3);
    }

    public static Path nOGARDENPark() {
        return Paths.curve(nOGARDENParkStart, nOGARDENParkControl1, nOGARDENPark).linear(nOGARDENParkStart, nOGARDENPark);
    }



    //No garden miss 1


    public static Path noGarden1ShootPose2() {
        return Paths.line(noGarden1start, noGarden1ShootPose2).linear(noGarden1start, noGarden1ShootPose2);
    }

    public static Path noGarden1Flower2() {
        return Paths.curve(noGarden1Flower2Start, noGarden1Flower2Control1, noGarden1Flower2).linear(noGarden1Flower2Start, noGarden1Flower2);
    }

    public static Path noGardenAllianceTake1() {
        return Paths.line(noGardenAllianceTake1Start, noGardenAllianceTake1).linear(noGardenAllianceTake1Start, noGardenAllianceTake1);
    }

    public static Path noGarden1AllianceTake2() {
        return Paths.curve(noGarden1AllianceTake2Start, noGarden1AllianceTake2Control1, noGarden1AllianceTake2).linear(noGarden1AllianceTake2Start, noGarden1AllianceTake2);
    }

    public static Path noGarden1ShootPose3() {
        return Paths.line(noGarden1ShootPose3Start, noGarden1ShootPose3).linear(noGarden1ShootPose3Start, noGarden1ShootPose3);
    }

    public static Path noGarden1Park() {
        return Paths.curve(noGarden1ParkStart, noGarden1ParkControl1, noGarden1Park).linear(noGarden1ParkStart, noGarden1Park);
    }




    //backup 1st miss



    public static Path path11stMissesShootPose2() {
        return Paths.line(point11stMissesstart, point11stMissesShootPose2).linear(start, point11stMissesShootPose2);
    }

    public static Path path21stMissesFlower2() {
        return Paths.curve(point21stMissesFlower2Start, point21stMissesFlower2Control1, point21stMissesFlower2).linear(point21stMissesFlower2Start, point21stMissesFlower2);
    }

    public static Path path31stMissesShootPose3() {
        return Paths.curve(point31stMissesShootPose3Start, point31stMissesShootPose3Control1, point31stMissesShootPose3Control2, point31stMissesShootPose3).linear(point31stMissesShootPose3Start, point31stMissesShootPose3);
    }

    public static Path path41stMisses1stMissesShootPose4() {
        return Paths.line(point41stMisses1stMissesShootPose4Start, point41stMisses1stMissesShootPose4).linear(point41stMisses1stMissesShootPose4Start, point41stMisses1stMissesShootPose4);
    }

    public static Path path51stMissesGardenPoseShootPose() {
        return Paths.curve(point51stMissesGardenPoseShootPoseStart, point51stMissesGardenPoseShootPoseControl1, point51stMissesGardenPoseShootPose).linear(point51stMissesGardenPoseShootPoseStart, point51stMissesGardenPoseShootPose);
    }

    public static Path path61stMissesPark() {
        return Paths.curve(point61stMissesParkStart, point61stMissesParkControl1, point61stMissesPark).linear(point61stMissesParkStart, point61stMissesPark);
    }




    //backup 2nd miss on Main


    public static Path onMainMiss1AllianceTake() {
        return Paths.curve(onMainMiss1start, onMainMiss1AllianceTakeControl1, onMainMiss1AllianceTake).linear(onMainMiss1start, onMainMiss1AllianceTake);
    }

    public static Path onMainMiss1GardenPoseShootPose() {
        return Paths.curve(onMainMiss1GardenPoseShootPoseStart, onMainMiss1GardenPoseShootPoseControl1, onMainMiss1GardenPoseShootPose).linear(onMainMiss1GardenPoseShootPoseStart, onMainMiss1GardenPoseShootPose);
    }

    public static Path onMainMiss1Park() {
        return Paths.curve(onMainMiss1ParkStart, onMainMiss1ParkControl1, onMainMiss1Park).linear(onMainMiss1ParkStart, onMainMiss1Park);
    }



    //backup 2 on backup1



    public static Path onBackUp1Miss1GardenPoseShootPose() {
        return Paths.curve(onBackUp1Miss1start, onBackUp1Miss1GardenPoseShootPoseControl1, onBackUp1Miss1GardenPoseShootPose).linear(onBackUp1Miss1start, onBackUp1Miss1GardenPoseShootPose);
    }

    public static Path onBackUp1Miss1Park() {
        return Paths.line(onBackUp1Miss1ParkStart, onBackUp1Miss1Park).linear(onBackUp1Miss1ParkStart, onBackUp1Miss1Park);
    }
}

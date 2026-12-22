package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.deadline;
import static com.pedropathing.ivy.groups.Groups.loop;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class LauncherPackage {

    private DcMotorEx pollLauncher;
    private DcMotorEx nectLauncher;
    private Servo pollTurret;
    private Servo nectTurret;
    //private Servo angular;
    private DcMotor feeder;
    //private CRServo back_feed;
    private double nectarvelocity = 1710;
    private double pollenvelocity = 1335;
    private final double k_p = 0.00013;
    private final double k_pLarge = 0.00013;
    private double launchPercent = 0.95;
    private double stopFeedPercent = 0.92; //0.90
    private double yHive = 0;
    private double xHive = 0;
    private final double degOfFree = 522;

    private Constants.TeleopMode teleopMode;

    private Gamepad gamepad;

    private Command teleGoLaunch;
    private Telemetry telemetry;
    private Aim aim;
    private Constants.ColorAndQuad colorAndQuad = Constants.ColorAndQuad.NOT_SET;
    private boolean sawTag = false;



    public LauncherPackage(HardwareMap hardwareMap, Gamepad gamepad, Telemetry telemetry, Aim aim, Constants.TeleopMode teleopMode) {
        this.pollLauncher = hardwareMap.get(DcMotorEx.class, "pollLauncher");
        this.nectLauncher = hardwareMap.get(DcMotorEx.class, "nectLauncher");
//        this.hood = hardwareMap.get(Servo.class, "hood");
        this.pollTurret = hardwareMap.get(Servo.class, "pollTurret");
        this.nectTurret = hardwareMap.get(Servo.class, "nectTurret");
        this.feeder = hardwareMap.get(DcMotor.class, "feeder");
        feeder.setDirection(DcMotorSimple.Direction.REVERSE);
        //this.back_feed = hardwareMap.get(CRServo.class, "back_feed");
        //this.angular = hardwareMap.get(Servo.class, "angular");
        this.gamepad = gamepad;
        this.telemetry = telemetry;
        this.aim = aim;
        this.teleopMode = teleopMode;

        this.teleGoLaunch = totalLaunch();
        pollTurret.setDirection(Servo.Direction.REVERSE);
        pollTurret.setPosition(.5);
        nectTurret.setDirection(Servo.Direction.REVERSE);
        nectTurret.setPosition(.5);
        //this.angular.setPosition(0.5);
        //back_feed.setDirection(DcMotorSimple.Direction.REVERSE);



    }


    public Command autoTurret45Deg() {
        return Command.build()
                .setStart(() -> {
                    pollTurret.setPosition(0.6);
                })
                .setExecute(() -> {
                    //angular.setPosition(0.5);
                })
                .setDone(() -> {
                    // return true to end the command
                    return true;
                });
    }

    public Command autoTurret45NegDeg() {
        return Command.build()
                .setStart(() -> {
                    pollTurret.setPosition(0.4);
                })
                .setExecute(() -> {
                    //angular.setPosition(0.5);
                })
                .setDone(() -> {
                    // return true to end the command
                    return true;
                });
    }

    public Command autoTurret90Deg() {
        return Command.build()
                .setStart(() -> {
                    pollTurret.setPosition(0.5);
                })
                .setExecute(() -> {
                    //angular.setPosition(0.5);
                })
                .setDone(() -> {
                    // return true to end the command
                    return true;
                });
    }

    public Command autoTurret180Deg() {
        return Command.build()
                .setStart(() -> {
                    pollTurret.setPosition(180.0/261);
                })
                .setExecute(() -> {
                    //angular.setPosition(0.5);
                })
                .setDone(() -> {
                    // return true to end the command
                    return true;
                });
    }
    public Command autoTurret270Deg() {
        return Command.build()
                .setStart(() -> {
                    pollTurret.setPosition(0.1);
                })
                .setExecute(() -> {
                    //angular.setPosition(0.5);
                })
                .setDone(() -> {
                    // return true to end the command
                    return true;
                });
    }

    public Command angle() {
        return Command.build()
                .setStart(() -> {
                    // executed on start
                })
                .setExecute(() -> {
                    //angular.setPosition(0.5);
                })
                .setDone(() -> {
                    // return true to end the command
                    return true;
                });
    }

    public Command launching() {
        return Command.build()
                .setStart(() -> {
                    // executed on start
                })
                .setExecute(() -> {
                    pollLauncher.setVelocity(pollenvelocity);
                    nectLauncher.setVelocity(nectarvelocity);
                })
                .setDone(() -> {
                    // return true to end the command
                    return (
                            (pollLauncher.getVelocity() > launchPercent * pollenvelocity)
                                    || ((nectLauncher.getVelocity()) > launchPercent * nectarvelocity)
                            //Change to && when nectar turret is put on
                    );
                });
    }

    public Command findTagsFor(int seconds) {
        return sequential(
                instant(() -> sawTag = false),
                race(
                        waitMs(seconds * 1000.0),
                        waitUntil(() -> {
                            if (aim.idSeen()) {
                                sawTag = true;
                            }
                            return sawTag;
                        })
                )
        );
    }

    public boolean didSeeTag() {
        return sawTag;
    }


    public Command stopLaunching() {
        return Command.build()
                .setStart(() -> {
                    pollLauncher.setVelocity(0);
                    nectLauncher.setVelocity(0);
                })
                .setExecute(() -> {

                })
                .setDone(() -> {
                    // return true to end the command
                    return true;
                });
    }


    public Command feeding() {
        return Command.build()
                .setStart(() -> {
                    // executed on start
                    feeder.setPower(0.9);
                    //back_feed.setPower(1);
                })
                .setExecute(() -> {
                })
                .setDone(() -> {
                    // return timer.
                    return (
                            (pollLauncher.getVelocity() <= stopFeedPercent * pollenvelocity)
                                    //|| ((nectLauncher.getVelocity()) <= stopFeedPercent * nectarvelocity)
                    );
                })
                .setEnd(endCondition -> {
                        feeder.setPower(0);
                        }
                );
    }

    public Command stopFeeding() {
        return Command.build()
                .setStart(() -> {
                    // executed on start
                    feeder.setPower(0);
                    //back_feed.setPower(0);
                })
                .setExecute(() -> {
                })
                .setDone(() -> {
                    // return timer.
                    return true; //return true after 5s?
                });
    }

    public Command xPressed(boolean xWasPressed) {
        return Command.build()
                .setStart(() -> {
                    // executed on start
                    //back_feed.setPower(0);
                })
                .setExecute(() -> {
                })
                .setDone(() -> {
                    // return timer.
                    return xWasPressed; //return true after 5s?
                });
    }

    public Command turretCorrecting(double x, double y, double rh) {
        return Command.build()
                .setStart(() -> {
                    // executed on start
                })
                .setExecute(() -> {
                    correctTurret(x, y, rh);
                })
                .setDone(() -> {
                    // return timer.
                    return true;
                });
    }

    public Command totalLaunch() {
        return
                loop(sequential(
                        launching(),
                        feeding(),
                        waitMs(500)
                ));
    }

    public Command autoTotalLaunch() {
        return sequential(
                //rotating(),
                deadline(
                        waitMs(3600),

                        loop(sequential(
                                launching(),
                                feeding()
                        ))
                ),
                stopLaunching(),
                stopFeeding()
        );
    }


    public void correctTurret(double x, double y, double rh) {

        if(teleopMode == Constants.TeleopMode.BLUE) {
            if (Position.y > 70.75) {
                colorAndQuad = Constants.ColorAndQuad.BLUE_TOP;
            }
            else {
                colorAndQuad = Constants.ColorAndQuad.BLUE_BOTTOM;
            }
        }
        if(teleopMode == Constants.TeleopMode.RED) {
            if (Position.y > 70.75) {
                colorAndQuad = Constants.ColorAndQuad.RED_TOP;
            }
            else {
                colorAndQuad = Constants.ColorAndQuad.RED_BOTTOM;
            }
        }



        if(colorAndQuad == Constants.ColorAndQuad.BLUE_TOP) {
            yHive = 81;
            xHive = 84.5;
        }
        if(colorAndQuad == Constants.ColorAndQuad.BLUE_BOTTOM) {
            yHive = 54.5;
            xHive = 84.5;
        }
        if(colorAndQuad == Constants.ColorAndQuad.RED_TOP) {
            yHive = 81;
            xHive = 57.5;
        }
        if(colorAndQuad == Constants.ColorAndQuad.RED_BOTTOM) {
            yHive = 54.5;
            xHive = 57.5;
        }







        aim.update();
        double error;

        if (aim.isAprilTagFound()) {
            error = aim.getXDegrees();
        } else {
            double targetWorldDeg = Math.toDegrees(Math.atan2(yHive - y, xHive - x));
            double rhDeg = Math.toDegrees(rh);
            double turrDeg = -degOfFree * pollTurret.getPosition() + degOfFree / 2; // A linear equation that translates [0, 1] to [-250, 250]

            // Wrap desired turret-relative angle into [-180, 180]
            double baseTargetDeg = ((targetWorldDeg - rhDeg) % 360.0 + 540.0) % 360.0 - 180.0;

            // Check coterminal targets within the 522 deg servo range [0, 1] and pick closest
            double bestError = 0;
            double minAbsError = Double.MAX_VALUE;
            for (int offset : new int[]{-360, 0, 360}) {
                double candDeg = baseTargetDeg + offset;
                double candPos = (candDeg - degOfFree/2) / -degOfFree;
                if (candPos >= 0.1 && candPos <= 0.9) {
                    double candError = turrDeg - candDeg;
                    if (Math.abs(candError) < minAbsError) {
                        minAbsError = Math.abs(candError);
                        bestError = candError;
                    }
                }
            }
            error = bestError;
        }






        //        aim.update();
//        double error = aim.getXDegrees();
//        double rhDeg = Math.toDegrees(rh);
//        //if (Math.abs(error) == 0) {
//
//            //hive pose = (57, 60)
//            double distanceX = 57 - x;
//            double distanceY = 60 - y;
//            double radians = Math.atan2(distanceY, distanceX);
//            error = Math.toDegrees(radians);
//            double turrDegrees = -522 * pollTurret.getPosition() + 522 / 2;
//            double errorDegrees1 = (rhDeg + turrDegrees - error) % 360;
//            double predictedPos01 = (errorDegrees1 - 522 / 2) / -522;
//            double errorDegrees2 = (errorDegrees1 - 360) % 360;
//            double predictedPos02 = (errorDegrees2 - 522 / 2) / -522;
//
////            if  (predictedPos01 > 1) {
////                error = errorDegrees2;
////            }
////            else if (predictedPos02 < 0) {
////                error = errorDegrees1;
////            } else {
////                if (Math.abs(errorDegrees1) < Math.abs(errorDegrees2)) {
////                    error = errorDegrees1;
////                } else {
////                    error = errorDegrees2;
////                }
////            }
////            if (Math.abs(errorDegrees1) > Math.abs(errorDegrees2)) {
////                error = errorDegrees2;
////            } else {
////                error = errorDegrees1;
////            }
//
//            if(predictedPos01 < 1 && predictedPos01 > 0) { //only works on left
//                error = errorDegrees1;
//            }
//            else {
//                error = errorDegrees2;
//            }
////            if (errorDegrees1.abs() < errorDegrees2.abs()) {
////                error = 1;
////            } else {
////                error = -1;
////            }
////            //getPose and do arctan(x/y)
        //}

        //Xdegrees is relative to the april tag
        //if(aprilTagIsSeen)
        //straight - xDegrees
        //Pose aprilPose = new Pose(xCoord, yCoord, );
        // if negative move to the left
        // if positive move to the right
        //0.0005, 7
//            if (Math.abs(error) < 5) {
//                k_p = 0.0005;
//            }
        double movement = k_p * error;

        double pos = pollTurret.getPosition() + movement;
        pos = Math.max(Math.min(pos, 1), 0);
        pollTurret.setPosition(pos);
        nectTurret.setPosition(0.5);


        telemetry.addData("error: ", "%.2f", error);
    }



    public void update(double x, double y, double rh) {
        correctTurret(x, y, rh);
        //angular.setPosition(0.5);

        if (gamepad.yWasPressed()) {
            if (teleGoLaunch.isScheduled()) {
                telemetry.addLine("goLaunch has been scheduled");
            } else {
                teleGoLaunch.schedule();
//                Scheduler.schedule(goLaunch);
                telemetry.addLine("schedule goLaunch");
            }
        }
        if (gamepad.xWasPressed()) {
            if (teleGoLaunch.isScheduled()) {
                teleGoLaunch.cancel();
            }
            pollLauncher.setVelocity(0);
            nectLauncher.setVelocity(0);
            feeder.setPower(0);
            //back_feed.setPower(0);
        }

        if (gamepad.aWasPressed()) {

            feeder.setPower(1);
            //back_feed.setPower(1);
        }

        if (gamepad.dpadDownWasPressed()) {
            nectarvelocity -= 5;
            pollenvelocity -= 10;
            if (nectarvelocity < 600) {
                nectarvelocity = 600;
            }
        }

        if (gamepad.dpadUpWasPressed()) {
            nectarvelocity += 5;
            pollenvelocity += 10;
            if (nectarvelocity > 2700) {
                nectarvelocity = 2700;
            }
        }

        if(gamepad.backWasPressed()) {
            //telemetry.clear();




            //    telemetry.addData("I just saw nothing: ", aim.idSeen());

            //telemetry.update();
        }


        telemetry.addLine("launcher.update");
        telemetry.addData("I just saw: ", aim.idSeen());
        telemetry.addData("pollTurret position: ", "%.2f", pollTurret.getPosition());
        telemetry.addData("nectTurret position: ", "%.2f", nectTurret.getPosition());
        telemetry.addData("Nectar velocity: ", "%.0f", nectarvelocity);
        telemetry.addData("Pollen velocity: ", "%.0f", pollenvelocity);
        telemetry.addData("k_p: ", "%.6f", k_p);
    }
}

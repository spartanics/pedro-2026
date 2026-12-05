package org.firstinspires.ftc.teamcode.pedro;


import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.pedropathing.ivy.Scheduler;

import static com.pedropathing.ivy.commands.Commands.*;
        import static com.pedropathing.ivy.groups.Groups.*;

@TeleOp
public class TeleYohan extends OpMode {

    LauncherPackage launcher;
    Aim aim;
    IntakePackage intake;
    Constants.TeleopMode teleopMode = Constants.TeleopMode.NOT_SET;
//
    Follower follower;

    @Override
    public void init() {

    }

    public boolean hasBeenInitialized() {
        return aim != null;
    }

    public void initObjectsToTeleop(Constants.TeleopMode teleopMode) {
        aim = new Aim(hardwareMap, telemetry, teleopMode);
        launcher = new LauncherPackage(hardwareMap, gamepad1, telemetry, aim, teleopMode);
        intake = new IntakePackage(hardwareMap, gamepad1, telemetry);
        follower = Constants.create(hardwareMap);
    }

    @Override
    public void init_loop() {

        if (teleopMode == Constants.TeleopMode.NOT_SET) {
            telemetry.addLine("Press x for blue, and y for red");

            if (gamepad1.xWasPressed()) {
                teleopMode = Constants.TeleopMode.BLUE;
                initObjectsToTeleop(teleopMode);
            } else if (gamepad1.yWasPressed()) {
                teleopMode = Constants.TeleopMode.RED;
                initObjectsToTeleop(teleopMode);
            }
        } else {
            telemetry.addLine(teleopMode + " is chosen");
        }
        telemetry.update();
    }

    @Override
    public void start() {

        // if teleopmode is not set still, we will default to red
        if (! hasBeenInitialized()) {
            teleopMode = Constants.TeleopMode.RED;
            initObjectsToTeleop(teleopMode);
            telemetry.addLine(teleopMode + " is chosen");
        }
        //Since the scheduler is static, we need to reset it before each OpMode
        //so commands don't carry over from one OpMode to the next
        Scheduler.reset();
    }

    @Override
    public void loop() {

        // Run the scheduler each loop
        Scheduler.execute();
        launcher.update(Position.x, Position.y, Position.rh);
        intake.update();
        aim.update();
        follower.drivetrain.drive(new DrivePowers(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x), true);
        telemetry.addLine("fresh");
        telemetry.update();
        Position.x = follower.pose().x();
        Position.y = follower.pose().y();
        Position.rh = follower.pose().heading();
    }


}
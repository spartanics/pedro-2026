package org.firstinspires.ftc.teamcode.pedro;


import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.pedropathing.ivy.Scheduler;

@TeleOp
public class TeleMain extends LinearOpMode {

    LauncherPackage launcher;
    Aim aim;
    IntakePackage intake;
    Constants.TeleopMode teleopMode = Constants.TeleopMode.NOT_SET;
    Constants.ColorAndQuad colorAndQuad= Constants.ColorAndQuad.NOT_SET;
//
    Follower follower;

    private final PoseFactory p = PoseFactory.degrees(); // the factory we added before, we are still at the top of the class

    // our poses
    private final Pose startPose = p.of(Position.x, Position.y, Position.rh);

    @Override
    public void runOpMode() {

        while(teleopMode == Constants.TeleopMode.NOT_SET) {
            telemetry.addLine("Press x for blue, and y for red");
            telemetry.update();
            if(gamepad1.xWasPressed()) {
                teleopMode = Constants.TeleopMode.BLUE;
            }
            else if(gamepad1.yWasPressed()) {
                teleopMode = Constants.TeleopMode.RED;
            }
        }
        telemetry.addLine(teleopMode + " is chosen");
        telemetry.update();

        aim = new Aim(hardwareMap, telemetry, teleopMode);
        launcher = new LauncherPackage(hardwareMap, gamepad1, telemetry, aim, teleopMode);

        intake = new IntakePackage(hardwareMap, gamepad1, telemetry);
        intake.setFlowerUp();
        //Since the scheduler is static, we need to reset it before each OpMode
        //so commands don't carry over from one OpMode to the next
        Scheduler.reset();

        follower = Constants.create(hardwareMap);

        follower.setPose(startPose);


        waitForStart();

        while (opModeIsActive()) {
            // Run the scheduler each loop
            Scheduler.execute();
            launcher.update(Position.x, Position.y, Position.rh);
            intake.update();
            aim.update();
            follower.update();
            follower.drivetrain.drive(new DrivePowers(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x), true);
            telemetry.addLine("fresh");
            telemetry.addData("Pose x:y:rh-", "%.2f : %.2f : %.2f", Position.x, Position.y, Position.rh);
            telemetry.update();
            Position.x = follower.pose().x();
            Position.y = follower.pose().y();
            Position.rh = follower.pose().heading();


        }
    }
}
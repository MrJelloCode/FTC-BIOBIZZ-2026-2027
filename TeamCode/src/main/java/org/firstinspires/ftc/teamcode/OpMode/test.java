package org.firstinspires.ftc.teamcode.OpMode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;


@TeleOp(name = "Mecanum Motor Test", group = "Testing")
public class test extends LinearOpMode {

    private DcMotorEx frontLeft;
    private DcMotorEx frontRight;
    private DcMotorEx backLeft;
    private DcMotorEx backRight;


    @Override
    public void runOpMode() {

        // ---------------------------------------------------------
        // HARDWARE MAP
        // Same mappings currently used in your Mecanum subsystem
        // ---------------------------------------------------------

        frontLeft = hardwareMap.get(DcMotorEx.class, "BR");
        frontRight = hardwareMap.get(DcMotorEx.class, "FR");
        backLeft = hardwareMap.get(DcMotorEx.class, "BL");
        backRight = hardwareMap.get(DcMotorEx.class, "FL");


        // ---------------------------------------------------------
        // MOTOR DIRECTIONS
        // Same directions currently used in your Mecanum subsystem
        // ---------------------------------------------------------

        frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeft.setDirection(DcMotorSimple.Direction.FORWARD);

        frontRight.setDirection(DcMotorSimple.Direction.FORWARD);
        backRight.setDirection(DcMotorSimple.Direction.REVERSE);


        // Make sure all motors start stopped
        frontLeft.setPower(0);
        frontRight.setPower(0);
        backLeft.setPower(0);
        backRight.setPower(0);


        telemetry.addLine("Mecanum Motor Test Ready");
        telemetry.addLine("");
        telemetry.addLine("X = Front Left");
        telemetry.addLine("Y = Front Right");
        telemetry.addLine("A = Back Left");
        telemetry.addLine("B = Back Right");
        telemetry.update();


        waitForStart();


        while (opModeIsActive()) {

            // -----------------------------------------------------
            // INDIVIDUAL MOTOR TESTS
            // -----------------------------------------------------

            if (gamepad1.x) {
                frontLeft.setPower(1.0);
            } else {
                frontLeft.setPower(0.0);
            }


            if (gamepad1.y) {
                frontRight.setPower(1.0);
            } else {
                frontRight.setPower(0.0);
            }


            if (gamepad1.a) {
                backLeft.setPower(1.0);
            } else {
                backLeft.setPower(0.0);
            }


            if (gamepad1.b) {
                backRight.setPower(1.0);
            } else {
                backRight.setPower(0.0);
            }


            // -----------------------------------------------------
            // TELEMETRY
            // -----------------------------------------------------

            telemetry.addData(
                    "Front Left (X)",
                    gamepad1.x ? "RUNNING" : "STOPPED"
            );

            telemetry.addData(
                    "Front Right (Y)",
                    gamepad1.y ? "RUNNING" : "STOPPED"
            );

            telemetry.addData(
                    "Back Left (A)",
                    gamepad1.a ? "RUNNING" : "STOPPED"
            );

            telemetry.addData(
                    "Back Right (B)",
                    gamepad1.b ? "RUNNING" : "STOPPED"
            );


            telemetry.addLine("");

            telemetry.addData("Front Left Config Name", "BR");
            telemetry.addData("Front Right Config Name", "FR");
            telemetry.addData("Back Left Config Name", "BL");
            telemetry.addData("Back Right Config Name", "FL");

            telemetry.update();
        }


        // Stop everything when OpMode ends
        frontLeft.setPower(0);
        frontRight.setPower(0);
        backLeft.setPower(0);
        backRight.setPower(0);
    }
}
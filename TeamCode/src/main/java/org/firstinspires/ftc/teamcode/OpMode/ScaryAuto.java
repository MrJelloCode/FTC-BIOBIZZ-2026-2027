package org.firstinspires.ftc.teamcode.OpMode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "Scary Auto")
public class ScaryAuto extends LinearOpMode {

    private DcMotorEx FL, FR, BL, BR;
    private DcMotorEx[] motors;

    // Drivetrain specifications
    private static final double MOTOR_TICKS = 28.0;
    private static final double GEAR_RATIO = 20.0;
    private static final double WHEEL_DIAMETER = 75.0; // mm
    private static final double TILE_SIZE = 609.6; // mm

    private static final double TICKS_PER_MM =
            (MOTOR_TICKS * GEAR_RATIO) / (Math.PI * WHEEL_DIAMETER);
    private static final double TICKS_PER_TILE = TICKS_PER_MM * TILE_SIZE;

    // Adjustable constants
    private static final double STRAFE_MULTIPLIER = 1.0;
    private static final double DRIVE_POWER = 0.5;
    private static final double STRAFE_POWER = 0.6;

    @Override
    public void runOpMode() {
        FL = hardwareMap.get(DcMotorEx.class, "FL");
        FR = hardwareMap.get(DcMotorEx.class, "FR");
        BL = hardwareMap.get(DcMotorEx.class, "BL");
        BR = hardwareMap.get(DcMotorEx.class, "BR");

        FL.setDirection(DcMotorSimple.Direction.FORWARD);
        FR.setDirection(DcMotorSimple.Direction.REVERSE);
        BL.setDirection(DcMotorSimple.Direction.REVERSE);
        BR.setDirection(DcMotorSimple.Direction.FORWARD);

        motors = new DcMotorEx[]{FL, FR, BL, BR};

        for (DcMotorEx motor : motors) {
            motor.setPower(0);
            motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }

        telemetry.addData("Ticks per tile", TICKS_PER_TILE);
        telemetry.update();
        waitForStart();
        if (!opModeIsActive()) return;

        // Autonomous sequence
        if (!forward(1)) return;
        sleep(250);
        if (!strafeRight(4)) return;

        telemetry.addLine("Autonomous Complete");
        telemetry.update();
    }

    private boolean forward(double tiles) {
        int ticks = (int) Math.round(tiles * TICKS_PER_TILE);
        return move(ticks, ticks, ticks, ticks, DRIVE_POWER);
    }

    private boolean strafeRight(double tiles) {
        int ticks = (int) Math.round(tiles * TICKS_PER_TILE * STRAFE_MULTIPLIER);
        return move(ticks, -ticks, -ticks, ticks, STRAFE_POWER);
    }

    private boolean move(int fl, int fr, int bl, int br, double power) {
        if (!opModeIsActive()) return false;

        FL.setTargetPosition(FL.getCurrentPosition() + fl);
        FR.setTargetPosition(FR.getCurrentPosition() + fr);
        BL.setTargetPosition(BL.getCurrentPosition() + bl);
        BR.setTargetPosition(BR.getCurrentPosition() + br);

        boolean completed;
        try {
            for (DcMotorEx motor : motors) {
                motor.setTargetPositionTolerance(10);
                motor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                motor.setPower(Math.abs(power));
            }

            ElapsedTime timer = new ElapsedTime();
            while (opModeIsActive() && timer.seconds() < 10
                    && (FL.isBusy() || FR.isBusy() || BL.isBusy() || BR.isBusy())) {
                telemetry.addData("FL", FL.getCurrentPosition());
                telemetry.addData("FR", FR.getCurrentPosition());
                telemetry.addData("BL", BL.getCurrentPosition());
                telemetry.addData("BR", BR.getCurrentPosition());
                telemetry.update();
                idle();
            }

            completed = opModeIsActive()
                    && !FL.isBusy() && !FR.isBusy() && !BL.isBusy() && !BR.isBusy();
        } finally {
            for (DcMotorEx motor : motors) {
                motor.setPower(0);
                motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            }
        }

        if (!completed) {
            telemetry.addLine("Movement interrupted or timed out");
            telemetry.update();
        }
        return completed;
    }
}
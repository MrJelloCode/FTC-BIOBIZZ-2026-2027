package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Constants;

public class Catapult {

    private DcMotorEx catapult1;
    private DcMotorEx catapult2;


    public Catapult(HardwareMap hw) {

        catapult1 = hw.get(DcMotorEx.class, "c1");
        catapult2 = hw.get(DcMotorEx.class, "c2");


        // Motors are physically mirrored
        catapult1.setDirection(DcMotorSimple.Direction.REVERSE);
        catapult2.setDirection(DcMotorSimple.Direction.FORWARD);




        // The catapult MUST physically be at rest when INIT is pressed.
        // This makes that position encoder position 0.
        catapult1.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        catapult2.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);


        // Initial target = resting position
        catapult1.setTargetPosition(
                Constants.Catapult.CATAPULT_REST_POSITION
        );

        catapult2.setTargetPosition(
                Constants.Catapult.CATAPULT_REST_POSITION
        );


        // Enable closed-loop position control
        catapult1.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        catapult2.setMode(DcMotor.RunMode.RUN_TO_POSITION);


        // Don't move during INIT
//        setPower(0);
    }


    public void setPower(double power) {

        catapult1.setPower(power);
        catapult2.setPower(power);
    }

    public void fireSequence() {

        catapult1.setTargetPosition(Constants.Catapult.CATAPULT_FIRE_POSITION);
        catapult2.setTargetPosition(Constants.Catapult.CATAPULT_FIRE_POSITION);


        catapult1.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        catapult2.setMode(DcMotor.RunMode.RUN_TO_POSITION);


        // Full power toward firing position
        catapult1.setPower(Constants.Catapult.CATAPULT_MOVE_POWER);
        catapult2.setPower(Constants.Catapult.CATAPULT_MOVE_POWER);
    }



    public void resetSequence() {
        catapult1.setTargetPosition(Constants.Catapult.CATAPULT_REST_POSITION);
        catapult2.setTargetPosition(Constants.Catapult.CATAPULT_REST_POSITION);


        catapult1.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        catapult2.setMode(DcMotor.RunMode.RUN_TO_POSITION);


        // Return slower than firing
        catapult1.setPower(Constants.Catapult.CATAPULT_MOVE_POWER );

        catapult2.setPower(Constants.Catapult.CATAPULT_MOVE_POWER );
    }

    public int getPosition1() {
        return catapult1.getCurrentPosition();
    }


    public int getPosition2() {
        return catapult2.getCurrentPosition();
    }


    public boolean isBusy() {
        return catapult1.isBusy() || catapult2.isBusy();
    }
}
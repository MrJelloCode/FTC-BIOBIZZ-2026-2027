package org.firstinspires.ftc.teamcode.OpMode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.Catapult;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Mecanum;

@TeleOp(name = "Trojan")
public class Trojan extends OpMode {

    // ------ SUBSYSTEMS -----

    private Mecanum drivetrain;
    private Intake intake;
//    private Catapult catapult;

    private DcMotorEx catapult1;
    private DcMotorEx catapult2;

    private double slowMode = 1.0;
    private double slowTurn = 0.8;


    @Override
    public void init() {
        drivetrain  = new Mecanum(hardwareMap);
        intake = new Intake(hardwareMap);
//        catapult = new Catapult(hardwareMap);
        catapult1 = hardwareMap.get(DcMotorEx.class, "c1");
        catapult2 = hardwareMap.get(DcMotorEx.class, "c2");


        // Motors are physically mirrored
        catapult1.setDirection(DcMotorSimple.Direction.REVERSE);
        catapult2.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    @Override
    public void loop() {

        if (gamepad1.right_trigger > 0.1){
            slowMode = 0.5;
            slowTurn = 0.3;
        } else {
            slowMode = 1.0;
            slowTurn = 0.8;
        };

        if(gamepad1.dpad_up){
            drivetrain.reset();
        }

        drivetrain.robotCentricDrive(gamepad1, slowMode, slowTurn);

        intake.setPower(-gamepad2.right_stick_y);

        boolean catapultFireButton = gamepad2.right_trigger > 0.2;
        boolean catapultResetButton = gamepad2.left_trigger > 0.2;


       if(gamepad2.right_trigger > 0.1){
           catapult1.setPower(1);
           catapult2.setPower(1);
       }
        else if(gamepad2.left_trigger > 0.1){
            catapult1.setPower(-1);
            catapult2.setPower(-1);
        }else {
           catapult1.setPower(0);
           catapult2.setPower(0);
       }






    }
}

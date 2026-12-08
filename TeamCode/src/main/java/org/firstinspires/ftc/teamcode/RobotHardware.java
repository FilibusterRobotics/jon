package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;


public class RobotHardware {

    // ---- Driver Station configuration names ----
    public static final String FRONT_LEFT  = "FL";
    public static final String BACK_LEFT   = "BL";
    public static final String FRONT_RIGHT = "FR";
    public static final String BACK_RIGHT  = "BR";

    public static final String IMU_NAME    = "gyro";
    public static final String PINPOINT    = "pp";

    // ---- Drivetrain ----
    public final DcMotor frontLeft, backLeft, frontRight, backRight;


    public final IMU imu;

    public RobotHardware(HardwareMap hardwareMap) {
        frontLeft  = hardwareMap.get(DcMotor.class, FRONT_LEFT);
        backLeft   = hardwareMap.get(DcMotor.class, BACK_LEFT);
        frontRight = hardwareMap.get(DcMotor.class, FRONT_RIGHT);
        backRight  = hardwareMap.get(DcMotor.class, BACK_RIGHT);

        frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        frontRight.setDirection(DcMotorSimple.Direction.FORWARD);
        backRight.setDirection(DcMotorSimple.Direction.FORWARD);

        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);



        imu = hardwareMap.get(IMU.class, IMU_NAME);
        imu.initialize(new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
                RevHubOrientationOnRobot.UsbFacingDirection.DOWN)));
    }
    //mec drive system vvv
    public void drive(double forward, double strafe, double turn) {
        double fl = forward + strafe + turn;
        double bl = forward - strafe + turn;
        double fr = forward - strafe - turn;
        double br = forward + strafe - turn;
        double max = Math.max(1.0, Math.max(Math.max(Math.abs(fl), Math.abs(bl)),
                Math.max(Math.abs(fr), Math.abs(br))));
        frontLeft.setPower(fl / max);
        backLeft.setPower(bl / max);
        frontRight.setPower(fr / max);
        backRight.setPower(br / max);
    }

    public void stopAll() {
        drive(0, 0, 0);

    }
}

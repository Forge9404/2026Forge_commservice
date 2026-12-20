package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

import com.revrobotics.spark.SparkMax;
import frc.robot.Constants;
public class MecanumSubsystem extends SubsystemBase{
    //front left
    SparkMax m_magma = new SparkMax(Constants.MecanumConstants.fl_canID, MotorType.kBrushless);
    //back right
    SparkMax m_stableRonaldo = new SparkMax(Constants.MecanumConstants.br_canID,MotorType.kBrushless);
    
    //back left
    SparkMax m_rowley = new SparkMax(Constants.MecanumConstants.bl_canID, MotorType.kBrushless);
    //front right
    SparkMax m_wrong = new SparkMax(Constants.MecanumConstants.fr_canID, MotorType.kBrushless);
    public void drive(double xSpeed, double ySpeed, double rot, boolean fieldRelative) {
        double denominator = Math.max(Math.abs(ySpeed) + Math.abs(xSpeed) + Math.abs(rot), 1);
        m_magma.set((ySpeed + xSpeed+rot)/denominator);
        m_stableRonaldo.set((ySpeed + xSpeed +rot)/denominator);
        m_rowley.set((ySpeed + xSpeed +rot)/denominator);
        m_wrong.set((ySpeed + xSpeed +rot)/denominator);
        // double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
        //     double frontLeftPower = (y + x + rx) / denominator;
        //     double backLeftPower = (y - x + rx) / denominator;
        //     double frontRightPower = (y - x - rx) / denominator;
        //     double backRightPower = (y + x - rx) / denominator;

    }
}

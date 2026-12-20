package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.BuiltInAccelerometer;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import com.revrobotics.spark.SparkMax;
import frc.robot.Constants;
public class MecanumSubsystem extends SubsystemBase{
    //front left
    SparkMax m_fl = new SparkMax(Constants.MecanumConstants.fl_canID, MotorType.kBrushless);
    //private BuiltInAccelerometer m_gyro = new BuiltInAccelerometer();
    //back right
    SparkMax m_br = new SparkMax(Constants.MecanumConstants.br_canID,MotorType.kBrushless);
    
    //back left
    SparkMax m_bl = new SparkMax(Constants.MecanumConstants.bl_canID, MotorType.kBrushless);
    //front right
    SparkMax m_fr = new SparkMax(Constants.MecanumConstants.fr_canID, MotorType.kBrushless);
    public void drive(double xSpeed, double ySpeed, double rot) {
        //double currentRotation = Math.IEEEremainder(m_gyro.getYaw().getValueAsDouble(), 360);
        double denominator = Math.max(Math.abs(ySpeed) + Math.abs(xSpeed) + Math.abs(rot), 1);
        m_fl.set((ySpeed + xSpeed+rot)/denominator);
        m_bl.set((ySpeed - xSpeed +rot)/denominator);
        m_fr.set((ySpeed - xSpeed -rot)/denominator);
        m_br.set((ySpeed + xSpeed -rot)/denominator);
    }
}

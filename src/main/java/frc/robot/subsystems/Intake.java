package frc.robot.subsystems;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.SparkClosedLoopController; 
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import edu.wpi.first.units.measure.Distance; 
import edu.wpi.first.units.measure.Angle; 
import static edu.wpi.first.units.Units.Meters; 
import static edu.wpi.first.units.Units.Rotations;

import com.revrobotics.spark.SparkBase.ControlType;

import com.revrobotics.ResetMode;
import com.revrobotics.PersistMode;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.IntakeConstants;

public class Intake extends SubsystemBase {
    private final SparkFlex m_intake;
    


    

    public Intake() {
        m_intake = new SparkFlex(
        IntakeConstants.IntakeMotor.CAN_ID,
        MotorType.kBrushless 
        );
        SparkFlexConfig IntakeConfig = new SparkFlexConfig();
        IntakeConfig
            .smartCurrentLimit(80)
            .idleMode(IdleMode.kBrake);
        
        m_intake.configure(
            IntakeConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );


    }

   @Override 
   public void periodic() {
       
        SmartDashboard.putNumber(
            "Intake/velocity",
            m_intake.getEncoder().getVelocity()
        );

        SmartDashboard.putNumber(
            "Intake/position",
            m_intake.getEncoder().getPosition()
        );
   }


   public void setSpeed(double speed) {
        m_intake.set(speed);
   }

}

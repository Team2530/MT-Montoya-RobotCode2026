package frc.robot.subsystems;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkClosedLoopController; 
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import edu.wpi.first.units.measure.Distance; 
import edu.wpi.first.units.measure.Angle; 
import static edu.wpi.first.units.Units.Meters; 
import static edu.wpi.first.units.Units.Rotations;

import javax.sound.sampled.Control;

import com.revrobotics.ResetMode;
import com.revrobotics.PersistMode;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ArmConstants;

public class Arm extends SubsystemBase {
    private final SparkFlex m_arm;
    private final SparkClosedLoopController ArmController; 


    private Distance targetAngle;

    public Arm() {
        m_arm = new SparkFlex(
        ArmConstants.ArmMotor.CAN_ID,
        MotorType.kBrushless 
        ); 
        ArmController = m_arm.getClosedLoopController();
        SparkFlexConfig ArmConfig = new SparkFlexConfig();
        ArmConfig 
            .closedLoop
                .pid(ArmConstants.kP, ArmConstants.kI, ArmConstants.kD)
            .feedForward
                .svag(ArmConstants.kS, ArmConstants.kV, ArmConstants.kA, ArmConstants.kG);
        ArmConfig
            .smartCurrentLimit(80)
            .idleMode(IdleMode.kBrake);
        
        m_arm.configure(
            ArmConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );


    }

   @Override 
   public void periodic() {


        Angle setPosition = 
            Rotations.of(
                targetAngle.in(Meters)
            );
        
        ArmController.setSetpoint(
            setPosition.in(Rotations),
            SparkBase.ControlType.kPosition
        );



        SmartDashboard.putNumber(
            "Arm/targetPosition",
            setPosition.in(Rotations)
        );

        SmartDashboard.putNumber(
            "Arm/velocity",
            m_arm.getEncoder().getVelocity()
        );

        SmartDashboard.putNumber(
            "Arm/position",
            m_arm.getEncoder().getPosition()
        );
   }


   public void setTargetAngle(double height) {
        targetAngle = Meters.of(height);
   }

}

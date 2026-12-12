package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkClosedLoopController; 
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import edu.wpi.first.units.measure.Distance; 
import edu.wpi.first.units.measure.Angle; 
import static edu.wpi.first.units.Units.Meters; 
import static edu.wpi.first.units.Units.Rotations;
import static edu.wpi.first.units.Units.Degree;
import static edu.wpi.first.units.Units.Degrees;


import javax.sound.sampled.Control;

import com.revrobotics.ResetMode;
import com.ctre.phoenix6.controls.Follower;
import com.revrobotics.PersistMode;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ArmConstants;

public class Arm extends SubsystemBase {
    private final SparkMax m_frontArm;
    private final SparkMax m_backArm;
    private final SparkClosedLoopController ArmController; 


    private Angle targetAngle = Degrees.of(0);

    public Arm() {
        m_frontArm = new SparkMax(
            ArmConstants.FrontMotor.CAN_ID,
            MotorType.kBrushless 
        ); 

        m_backArm = new SparkMax(
            ArmConstants.BackMotor.CAN_ID, 
            MotorType.kBrushless
        );

        ArmController = m_frontArm.getClosedLoopController();

        SparkMaxConfig ArmConfig = new SparkMaxConfig();
        ArmConfig 
            .closedLoop
                .pid(ArmConstants.kP, ArmConstants.kI, ArmConstants.kD)
            .feedForward
                .svag(ArmConstants.kS, ArmConstants.kV, ArmConstants.kA, ArmConstants.kG);
        ArmConfig
            .smartCurrentLimit(80)
            .idleMode(IdleMode.kBrake);

        SparkMaxConfig BackArmConfig = new SparkMaxConfig();
        BackArmConfig 
            .closedLoop
                .pid(ArmConstants.kP, ArmConstants.kI, ArmConstants.kD)
            .feedForward
                .svag(ArmConstants.kS, ArmConstants.kV, ArmConstants.kA, ArmConstants.kG);
        BackArmConfig
            .smartCurrentLimit(80)
            .idleMode(IdleMode.kBrake)
            .follow(m_frontArm, true);

        m_frontArm.configure(
            ArmConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );

        m_backArm.configure(
            BackArmConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );

    }

   @Override 
   public void periodic() {


        Angle setPosition = 
            Rotations.of(
                targetAngle.in(Degrees)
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
            m_frontArm.getEncoder().getVelocity()
        );

        SmartDashboard.putNumber(
            "Arm/position",
            m_frontArm.getEncoder().getPosition()
        );
   }


   public void setTargetAngle(double degrees) {
        targetAngle = Degrees.of(degrees);
   }

}

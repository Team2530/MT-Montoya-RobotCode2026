package frc.robot.subsystems;

import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.Rotations;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkFlexConfig;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ArmConstants;
import yams.mechanisms.config.ArmConfig;

public class Arm extends SubsystemBase {
    private final SparkFlex m_front;
    private final SparkClosedLoopController FrontMotorController; 

    private final SparkFlex m_back;
    private final SparkClosedLoopController BackMotorController;

    private Distance targetAngle;

    public Arm() {
        m_front = new SparkFlex(
        ArmConstants.FrontMotor.CAN_ID,
        MotorType.kBrushless 
        ); 
        FrontMotorController = m_front.getClosedLoopController();
        SparkFlexConfig FrontConfig = new SparkFlexConfig();
        FrontConfig 
            .closedLoop
                .pid(ArmConstants.kP, ArmConstants.kI, ArmConstants.kD)
            .feedForward
                .svag(ArmConstants.kS, ArmConstants.kV, ArmConstants.kA, ArmConstants.kG);
        FrontConfig
            .smartCurrentLimit(80)
            .idleMode(IdleMode.kBrake);
        
        m_front.configure(
            FrontConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );
        
        
        m_back = new SparkFlex(
        ArmConstants.BackMotor.CAN_ID,
        MotorType.kBrushless 
        );
        BackMotorController = m_back.getClosedLoopController();
        SparkFlexConfig BackConfig = new SparkFlexConfig();
        BackConfig 
            .closedLoop
                .pid(ArmConstants.kP, ArmConstants.kI, ArmConstants.kD)
            .feedForward
                .svag(ArmConstants.kS, ArmConstants.kV, ArmConstants.kA, ArmConstants.kG);
        BackConfig
            .smartCurrentLimit(80)
            .idleMode(IdleMode.kBrake);
        
        m_back.configure(
            BackConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );
        BackConfig.follow(m_front, ArmConstants.BackMotor.INVERTED);
    }

   @Override 
   public void periodic() {


        Angle setPosition = 
            Rotations.of(
                targetAngle.in(Meters)
            );
        
        BackMotorController.setSetpoint(
            setPosition.in(Rotations),
            ControlType.kPosition
        );



        SmartDashboard.putNumber(
            "Arm/targetPosition",
            setPosition.in(Rotations)
        );

        SmartDashboard.putNumber(
            "Arm/velocity",
            m_front.getEncoder().getVelocity()
        );

        SmartDashboard.putNumber(
            "Arm/position",
            m_front.getEncoder().getPosition()
        );
   }


   public void setTargetAngle(double height) {
        targetAngle = Meters.of(height);
   }

}

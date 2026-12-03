package frc.robot.subsystems;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.SparkClosedLoopController; 
import edu.wpi.first.units.measure.Distance; 

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ArmConstants;

public class Arm extends SubsystemBase {
    private final SparkFlex m_arm;
    private final SparkClosedLoopController ArmController; 


    private Distance targetHeight;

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
            .smatrtCurrentLimit(stallLimit:80)
            .idleMode(IdleMode.kBrake);
        
        m_arm.configure(
            protConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );


    }

   @Overide 
   public void periotic() {


        Angle setPosition = 
            Rotations.of(
                targetHeight.in(meters)
                *ArmConstants.MOTOR_ROTATIONS_PER_METER
            );
        
        ArmController.setSetpoint(
            setPosition.in(Rotations),
            ControlType.kPosition
        );



        SmarDashboard.putNumber(
            key."Arm/targetPosition",
            setPosition.in(Rotations)
        );

        SmartDashboard.putNumber(
            key:"Arm/velocity",
            m_arm.getEncoder().getVelocity()
        );

        SmartDashboard.putNumber(
            key:"Arm/position"
            m_arm.getEncoder().getPosition()
        );
   }


   public void setTargetHeight(double height) {
        targetHeight = Meters.of(height);
   }

}

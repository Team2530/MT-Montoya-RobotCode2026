// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.commands.IntakeCommand;
import frc.robot.Constants.*;
import frc.robot.commands.DriveCommand;
import frc.robot.commands.AutonomousDrive;
import frc.robot.subsystems.DriveTrain;
import frc.robot.subsystems.Intake;
import frc.robot.subsystems.Arm;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

import static edu.wpi.first.units.Units.Degrees;
import edu.wpi.first.units.measure.Angle;

/**
 * This class is where the bulk of the robot should be declared. Since
 * Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in
 * the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of
 * the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // Driver/Operator Controllers
  public static final CommandXboxController driverXboxController = new CommandXboxController(XboxControllers.driverPort);
  public static final CommandXboxController operatorXboxController = new CommandXboxController(XboxControllers.operatorPort);

  public static final DriveTrain driveTrain = new DriveTrain();
  public static final Intake intake = new Intake();
  public static final Arm arm = new Arm();
  /**
   * The container for the robot. Contains subsystems, OI devices, and commands.
   */
  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
  }

  /**
   * Use this method to define your trigger->command mappings. Triggers can be
   * created via the
   * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with
   * an arbitrary
   * predicate, or via the named factories in {@link
   * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for
   * {@link
   * CommandXboxController
   * Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
   * PS4} controllers or
   * {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
   * joysticks}.
   */
  
  private void configureBindings() {
    // Set the default command for the drive train to a new instance of DriveCommand
    driveTrain.setDefaultCommand(new DriveCommand(driveTrain, driverXboxController));
    
    operatorXboxController.leftTrigger()
      .whileTrue(
        new IntakeCommand(intake, true)
      );

    operatorXboxController.rightTrigger()
      .whileTrue(
        new IntakeCommand(intake, false)
      );

    operatorXboxController.a()
      .onTrue(
        new InstantCommand(() -> {
            arm.setTargetAngle(0);
        })
      );

    operatorXboxController.b()
      .onTrue(
        new InstantCommand(() -> {
            arm.setTargetAngle(45);
        })
      );

    operatorXboxController.x()
      .onTrue(
        new InstantCommand(() -> {
            arm.setTargetAngle(90);
        })
      );
  }
  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    // Example Leave Auto Command: Drive forward for 1 second, then turn right for 0.5 seconds
    return new SequentialCommandGroup(
      new AutonomousDrive(driveTrain, 0.5, 0.0, 1.0),
      new AutonomousDrive(driveTrain, 0.0, 0.5, 0.5)
    );
  }
}
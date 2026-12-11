package frc.robot.commands;

import frc.robot.subsystems.Arm;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants.XboxControllers;;

public class ArmCommand extends Command{
  /** Creates a new ArmCommand. */
  private final Arm arm;
  private boolean isRaising;


  public ArmCommand(Arm arm, boolean isRaising) {
    this.arm = arm;
    this.isRaising = isRaising; 
    addRequirements(this.arm);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    if (isRaising) {
        arm.setSpeed(0.5);
    } else {
        arm.setSpeed(-0.5);
    }

  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {}

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
        arm.setSpeed(0.0);
  }


  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false; 
  }
  
}
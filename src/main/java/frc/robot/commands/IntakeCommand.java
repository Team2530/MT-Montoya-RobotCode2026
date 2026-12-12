package frc.robot.commands;

import frc.robot.subsystems.Intake;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants.XboxControllers;;

public class IntakeCommand extends Command{
  /** Creates a new IntakeCommand. */
  private final Intake intake;
  private boolean isIntaking;


  public IntakeCommand(Intake intake, boolean isIntaking) {
    this.intake = intake;
    this.isIntaking = isIntaking; 
    addRequirements(this.intake);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    if (isIntaking = true) {
        intake.setSpeed(0.4);
    } else {
        intake.setSpeed(-0.4);
    }

  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {}

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    intake.setSpeed(0.0);
  }


  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false; 
  }
  
}

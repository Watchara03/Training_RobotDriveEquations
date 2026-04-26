/*----------------------------------------------------------------------------*/
/* Copyright (c) 2019 FIRST. All Rights Reserved.                             */
/* Open Source Software - may be modified and shared by FRC teams. The code   */
/* must be accompanied by the FIRST BSD license file in the root directory of */
/* the project.                                                               */
/*----------------------------------------------------------------------------*/

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.CommandBase;
import frc.robot.RobotContainer;
import frc.robot.subsystems.DriveTrain;

public class YDrive extends CommandBase {
  /**
   * Creates a new YDrive.
   */
  
  private static final DriveTrain driveTrain = RobotContainer.driveTrain;

  private double speedx;
  private double speedy;
  private double speedz;


  public YDrive(double speedx , double speedy , double speedz) {
    // Use addRequirements() here to declare subsystem dependencies.

    this.speedx = speedx;
    this.speedy = speedy;
    this.speedz = speedz;

  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    driveTrain.TriangleMotorControl(0, 0, 0);
  }
  
  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    driveTrain.TriangleMotorControl(speedx, speedy, speedz);
  }
  
  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    driveTrain.TriangleMotorControl(0, 0, 0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}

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
import frc.robot.subsystems.Sensor;

public class BasicMotor extends CommandBase {
  /**
   * Creates a new BasicMotor.
   */

  private static final DriveTrain driveTrain = RobotContainer.driveTrain;
  private static final Sensor sensor = RobotContainer.sensor;

  private double speedleft;
  private double speedright;


  public BasicMotor(double speedleft, double speedright) {
    // Use addRequirements() here to declare subsystem dependencies.

    this.speedleft = speedleft;
    this.speedright = speedright;

  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    driveTrain.Motorleft(0.0);
    driveTrain.Motorright(0.0);

    sensor.resetEncoder();
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    driveTrain.Motorleft(speedleft);
    driveTrain.Motorright(speedright);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    driveTrain.Motorleft(0.0);
    driveTrain.Motorright(0.0);

    
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}

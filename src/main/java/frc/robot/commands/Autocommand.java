/*----------------------------------------------------------------------------*/
/* Copyright (c) 2019 FIRST. All Rights Reserved.                             */
/* Open Source Software - may be modified and shared by FRC teams. The code   */
/* must be accompanied by the FIRST BSD license file in the root directory of */
/* the project.                                                               */
/*----------------------------------------------------------------------------*/

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;

// NOTE:  Consider using this command inline, rather than writing a subclass.  For more
// information, see:
// https://docs.wpilib.org/en/latest/docs/software/commandbased/convenience-features.html
public class Autocommand extends SequentialCommandGroup {
  /**
   * Creates a new Autocommand.
   */
  public Autocommand() {
    // Add your commands in the super() call, e.g.
    // super(new FooCommand(), new BarCommand());
    super(

    // new BasicMotor(0.2, 0.2).withTimeout(5) ,  
    // new BasicMotor(-0.2, 0.2).withTimeout(5) , 
    // new BasicMotor(0.2, -0.2).withTimeout(5) ,  
    // new BasicMotor(-0.2, -0.2).withTimeout(5) 

    //round 1
    new YDrive(0.2, 0.0, 0.0).withTimeout(5),
    new YDrive(0.0, 0.2, 0.0).withTimeout(5),
    new YDrive(0.0, 0.0, 0.2).withTimeout(5),

    // round 2
    new YDrive(0.2, 0.0, 0.0).withTimeout(5),
    new YDrive(0.0, 0.2, 0.0).withTimeout(5),
    new YDrive(0.0, 0.0, 0.2).withTimeout(5)

    );
  }
}

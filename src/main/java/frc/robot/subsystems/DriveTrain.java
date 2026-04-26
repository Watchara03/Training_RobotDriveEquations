/*----------------------------------------------------------------------------*/
/* Copyright (c) 2019 FIRST. All Rights Reserved.                             */
/* Open Source Software - may be modified and shared by FRC teams. The code   */
/* must be accompanied by the FIRST BSD license file in the root directory of */
/* the project.                                                               */
/*----------------------------------------------------------------------------*/

package frc.robot.subsystems;

import com.studica.frc.TitanQuad;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;



public class DriveTrain extends SubsystemBase {
  /**
   * Creates a new DriveTrain.
   */

  private TitanQuad motorLeft;
  private TitanQuad motorRight;
  private TitanQuad motorBack;


  public DriveTrain() {
     
    motorLeft = new TitanQuad(Constants.TITAN_ID, Constants.MOTOR_LEFT);
    motorRight = new TitanQuad(Constants.TITAN_ID, Constants.MOTOR_RIGHT);
    motorBack = new TitanQuad(Constants.TITAN_ID, Constants.MOTOR_BACK);
    motorLeft.setInverted(true);
    motorRight.setInverted(true);
    motorBack.setInverted(true);

  }

  public void Motorleft(final double left){
    motorLeft.set(left);
  }
  public void Motorright(final double right){
    motorRight.set(right);
  }


  /**
   * 
   * Kiwi Drive Equation
   * 
   * 
   * @param x
   * @param y
   * @param z
   */
  
   // หน้าหุ่นยนต์แกน Y
   public void TriangleMotorControl(double x, double y, double z) {

    double rightSpeed = ((x / 3) - (y / Math.sqrt(3)) + z) * Math.sqrt(3);
    double leftSpeed = ((x / 3) + (y / Math.sqrt(3)) + z) * Math.sqrt(3);
    double backSpeed = (-3 * x / 3) + z;

    double max = Math.abs(rightSpeed);
    if (Math.abs(leftSpeed) > max) max = Math.abs(leftSpeed);
    if (Math.abs(backSpeed) > max) max = Math.abs(backSpeed);

    if (max > 1)
    {
        rightSpeed /= max;
        leftSpeed /= max;
        backSpeed /= max;
    }

    motorLeft.set(leftSpeed);
    motorRight.set(rightSpeed);
    motorBack.set(backSpeed);
    }


    /**
     * 
     * Differential Drive Equation
     * 
     */

    // public void twoWheelMotorControl(final double y, final double x) {
    //   motorLeft.set((y + x));
    //   motorRight.set((y - x));
    // }


    /**
     * 
     * Mecanum Drive Equation
     * 
     */

    // public void XDriveMotorControl(final double x, final double y, final double z) {
    //   final double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(z), 1.0);
    //       motorLeft_front.set((y + x + z) / denominator);
    //       motorRight_front.set((y - x - z) / denominator);
    //       motorLeft_back.set((y - x + z) / denominator);
    //       motorRight_back.set((y + x - z) / denominator);
    //   }


  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}

/*----------------------------------------------------------------------------*/
/* Copyright (c) 2019 FIRST. All Rights Reserved.                             */
/* Open Source Software - may be modified and shared by FRC teams. The code   */
/* must be accompanied by the FIRST BSD license file in the root directory of */
/* the project.                                                               */
/*----------------------------------------------------------------------------*/

package frc.robot.subsystems;

import com.studica.frc.TitanQuad;
import com.studica.frc.TitanQuadEncoder;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Sensor extends SubsystemBase {
  /**
   * Creates a new Sensor.
   */

    /**
     * Motors
     */
    private TitanQuad motor;

    /**
     * Sensors
     */
    private TitanQuadEncoder encoder;

  public Sensor() {
  //Motors
  motor = new TitanQuad(Constants.TITAN_ID, Constants.MOTOR_LEFT);

  //Sensors
  encoder = new TitanQuadEncoder(motor, Constants.MOTOR_LEFT, Constants.distancePerTick);
  encoder.setReverseDirection();
  }

  /**
   * Gets the distance traveled of the motor
   * <p>
   * @return the distance traveled
   */
  public double getEncoderDistance()
  {
      return encoder.getEncoderDistance();
  }

  public void resetEncoder() {
      encoder.reset();
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run

    SmartDashboard.putNumber("EncoderDistance", getEncoderDistance());
    SmartDashboard.putNumber("EncoderPeriod", encoder.getPeriod());
    SmartDashboard.putNumber("EncodergetRaw", encoder.getRaw());
    SmartDashboard.putNumber("EncodergetSpeed", encoder.getSpeed());
    SmartDashboard.putNumber("Encoderget", encoder.get());
    SmartDashboard.putBoolean("EncodergetDirection", encoder.getDirection());
    SmartDashboard.putBoolean("EncodergetStopped", encoder.getStopped());

  }
}




package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class Flywheel extends SubsystemBase {
    private TalonFX motor;
    private double speed;

    public Flywheel() {
        motor = new TalonFX(3);
        speed = 0;
    }

    public void rotateFlyWheelClockwise(double speed) {
        this.speed = speed;
        motor.set(speed);
    }

    public void rotateFlyWheelCounterClockwise(double speed) {
        this.speed = -speed;
        motor.set(-speed);
    }

    public void stopFlyWheel() {
        speed = 0;
        motor.stopMotor();
    }

    public double getFlyWheelSpeed() {
        return speed;
    }

    // Binds commands
    public Command clockWiseCommand() {
        return new RunCommand(()->rotateFlyWheelClockwise(speed),this);
    }

    public Command counterClockWiseCommand() {
        return new RunCommand(()->rotateFlyWheelCounterClockwise(speed),this);
    }

    public Command stopCommand() {
        return new RunCommand(()->stopFlyWheel(),this);
    }

    public Command returnSpeedCommand() {
        return new RunCommand(()->getFlyWheelSpeed(),this);
    }
}

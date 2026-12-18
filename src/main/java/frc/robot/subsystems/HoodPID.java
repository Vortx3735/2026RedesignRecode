package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class HoodPID extends SubsystemBase{
    private TalonFX hoodMotor;

    public HoodPID(int newID) {
        var config = new TalonFXConfiguration();
        var slot0config = config.slot0config;

        slot0config.kP = 0.3;
        slot0config.kI = 0.2;
        slot0config.kD = 0.5;

        hoodMotor.getConfigurator().apply(config);

        hoodMotor = new TalonFX(newID);
    }

    public void rotateHood(double speed) {
        HoodPID.set(speed);
    }

    public void stopRotation() {
        HoodPID.stopMotor();
    }
    
    public Command stopCommand() {
        return new RunCommand(()->stopRotation(), this);
    } 

    public Command move(double inputSpeed) {
        return new RunCommand(()->rotateHood(inputSpeed), this);
    }
}

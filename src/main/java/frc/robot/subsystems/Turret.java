package frc.robot.subsystems;


import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Turret extends SubsystemBase{
    private TalonFX motor;
    private double targetPosition;
    private double position;


    public Turret(int turretID){
        motor = new TalonFX(turretID);
        var TalonFXConfiguration = new TalonFXConfiguration();
        var slot0Configs = TalonFXConfiguration.Slot0;
        slot0Configs.kP = 1;
        slot0Configs.kI = 0;
        slot0Configs.kD = 0;

        motor.getConfigurator().apply(TalonFXConfiguration);
    }

    public void stop(){
        motor.stopMotor();
    }

    public void setPosition(double position){
        final PositionVoltage m_rep = new PositionVoltage(position);
        motor.setControl(m_rep);
        targetPosition = position;
    }

    public Command stopCommand(){
        return new RunCommand(()->stop(), this);
    }

    public Command setTargetPositionCommand(double position){
        return new RunCommand(()->setPosition(position), this);
    }

}

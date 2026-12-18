package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase{
    private TalonFX intakeMotor;
    public Intake(){
        intakeMotor = new TalonFX(13);
    }
    

}

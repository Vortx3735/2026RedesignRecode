import frc.robot.subsystems;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Tunnel {
    private TalonFX tunnelMotor;
    
    public Tunnel() {
        tunnelMotor = new TalonFX(5);

    }
    
    public void runClockwise(double speed){
        tunnelMotor.set(speed);
    }

    public void runCounterClockwise(double speed){
        tunnelMotor.set(-speed);
    }

    public void stopMotor(){
        tunnelMotor.stopMotor();
    }

    public Command clockWiseCommand(double speed){
        return new RunCommand(()->runClockwise(speed), this);
    }

    public Command counterClockWiseCommand(double speed){
        return new RunCommand(()->runCounterClockwise(speed), this);
    }

    public Command stopCommand(){
        return new RunCommand(()->stopMotor(), this);
    }
}

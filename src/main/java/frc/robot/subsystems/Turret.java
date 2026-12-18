package frc.robot.subsystems;


import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Turret extends SubsystemBase{
    private TalonFX motor;
    private double targetPosition;
    private double position;
    private static final double kGearRatio = 1.0;
private final DCMotorSim m_motorSimModel = new DCMotorSim(
   LinearSystemId.createDCMotorSystem(
      DCMotor.getKrakenX60Foc(1), 0.001, kGearRatio
   ),
   DCMotor.getKrakenX60Foc(1)
);


    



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





    @Override
    public void simulationPeriodic() {
   var talonFXSim = motor.getSimState();

   // set the supply voltage of the TalonFX
   talonFXSim.setSupplyVoltage(RobotController.getBatteryVoltage());

   // get the motor voltage of the TalonFX
   var motorVoltage = talonFXSim.getMotorVoltageMeasure();

   // use the motor voltage to calculate new position and velocity
   // using WPILib's DCMotorSim class for physics simulation
   m_motorSimModel.setInputVoltage(motorVoltage.in(Volts));
   m_motorSimModel.update(0.020); // assume 20 ms loop time

   // apply the new rotor position and velocity to the TalonFX;
   // note that this is rotor position/velocity (before gear ratio), but
   // DCMotorSim returns mechanism position/velocity (after gear ratio)
   talonFXSim.setRawRotorPosition(m_motorSimModel.getAngularPosition().times(kGearRatio));
   talonFXSim.setRotorVelocity(m_motorSimModel.getAngularVelocity().times(kGearRatio));
}

@Override
public void periodic(){
    position = motor.getPosition().getValueAsDouble();
    Logger.recordOutput("Turret/Position",postion);
    Logger.recordOutput("Turret/Target Position", targetPosition);
}
}

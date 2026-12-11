public class FlyWheel {
    private TalonFX motor;
    private double speed;

    public FlyWheel() {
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
        return new RunCommand(()->rotateFlyWheelClockwise(speed),this)
    }

    public command counterClockWiseCommand() {
        return new RunCommand(()->rotateFlyWheelCounterClockwise(speed),this)
    }

    public command stopCommand() {
        return new RunCommand(()->stopFlyWheel(),this)
    }

    public command returnSpeedCommand() {
        return new RunCommand(()->getFlyWheelSpeed(),this)
    }
}

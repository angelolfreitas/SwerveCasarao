package frc.robot.command;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystem.Lever;

public class LeverCommand extends Command{
    private final Lever lever;
    private final double power;
    public LeverCommand(Lever lever, double power){
        this.lever = lever;
        this.power = power;
        addRequirements(lever);
    }
    @Override
    public void execute() {
        lever.setPower(power);
    }
    @Override
    public void end(boolean interrupted) {
        lever.setPower(0.0);
    }
}

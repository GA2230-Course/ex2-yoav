package frc.robot.commands;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Intake;

public class OpenIntakeWithTimeout extends Command {
    private final Intake intakeSubsystem;
    private final double time;
    private Timer timer;

    public OpenIntakeWithTimeout(
            Intake intakeSubsystem,
            double time) {
        this.intakeSubsystem = intakeSubsystem;
        this.time = time;
        addRequirements(intakeSubsystem);
    }

    @Override
    public void initialize() {
        intakeSubsystem.open();
        timer = new Timer();
        timer.start();
    }

    @Override
    public void execute() {}

    @Override
    public boolean isFinished() {
        return (timer.hasElapsed(time));
    }

    @Override
    public void end(boolean interrupted) {
        intakeSubsystem.close();
    }

}

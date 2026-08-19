package frc.robot.commands;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Intake;
import frc.robot.subsystems.Shooter;

public class IntakeAndShoot extends Command {
    private final Intake intakeSubsystem;
    private final Shooter shooterSubsystem;
    private final double intakeTime;
    private final double shootTime;
    private Timer timer;

    public IntakeAndShoot(Intake intakeSubsystem, Shooter shooterSubsystem, double intakeTime, double shootTime) {
        this.intakeSubsystem = intakeSubsystem;
        this.shooterSubsystem = shooterSubsystem;
        this.intakeTime = intakeTime;
        this.shootTime = shootTime;
        
        // Declare that this command uses BOTH subsystems
        addRequirements(intakeSubsystem, shooterSubsystem);
    }
    
    @Override
    public void initialize() {
        timer = new Timer();
        timer.start();
        intakeSubsystem.open();
    }

    @Override
    public void execute() {
        if (timer.hasElapsed(intakeTime)) {
            shooterSubsystem.shoot();
        }
    }
    
    @Override
    public boolean isFinished() {
        return timer.hasElapsed(intakeTime + shootTime);
    }

    @Override
    public void end(boolean interrupted) {
        intakeSubsystem.close();
    }
}
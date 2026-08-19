// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandPS4Controller;
import edu.wpi.first.wpilibj2.command.button.CommandPS5Controller;
import frc.robot.commands.IntakeAndShoot;
import frc.robot.commands.OpenIntakeWithTimeout;
import frc.robot.subsystems.Intake;
import frc.robot.subsystems.Shooter; // Import Shooter

public class RobotContainer {
  
  // 1. Create your subsystem instances
  public static final Intake intake = new Intake();
  public static final Shooter shooter = new Shooter(); // Added Shooter

  // 2. Pass subsystems into your commands
  private final OpenIntakeWithTimeout openIntakeAuto = new OpenIntakeWithTimeout(intake, 5);
  private final IntakeAndShoot fastShoot = new IntakeAndShoot(intake, shooter, 0.5, 0.5);
  private final IntakeAndShoot longShoot = new IntakeAndShoot(intake, shooter, 2, 2);

  private final CommandPS5Controller driveController = new CommandPS5Controller(0);

  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    driveController.circle().onTrue(fastShoot);
    driveController.square().onTrue(longShoot);
  }

  public Command getAutonomousCommand() {
    // 3. Return a command for auto (e.g., your open intake command)
    return openIntakeAuto;
  }
}
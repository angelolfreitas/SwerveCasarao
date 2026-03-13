// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import java.io.File;

import edu.wpi.first.wpilibj.Filesystem;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.subsystem.Swerve;

public class RobotContainer {
  private final Swerve swerve;
  //private final Lever lever;
  private final XboxController xboxController;
  public RobotContainer() {
    swerve = new Swerve(new File(Filesystem.getDeployDirectory(),
                                                                                "swerve"));
   // lever = new Lever(15);
    xboxController = new XboxController(0);
    configureBindings();
  }

  private void configureBindings() {
    swerve.setDefaultCommand(
      swerve.driveCommand(()->Math.pow(xboxController.getLeftY(), 3)*0.3,
       ()->Math.pow(xboxController.getLeftX(), 3)*0.3, 
       ()->Math.pow(xboxController.getRawAxis(2), 3)*0.3)

    );
    /*
     * new Trigger(()->xboxController.botao).whileTrue(
     * new LeverCommand(lever, potencia)
     * );
     
    new Trigger(()->xboxController.getStartButton()).toggleOnTrue(
      new SequentialCommandGroup(
        new LeverCommand(lever, 0.1).withTimeout(2),
        new LeverCommand(lever, -0.1).withTimeout(2)
      )
    );
    */
    new Trigger(()->xboxController.getRawButton(10)).onTrue(
      Commands.runOnce(swerve::reset)
    );
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}

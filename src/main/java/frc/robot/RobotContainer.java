// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import java.io.File;

import edu.wpi.first.wpilibj.Filesystem;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.command.LeverCommand;
import frc.robot.subsystem.Lever;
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
      swerve.driveCommand(()->xboxController.getLeftY(), ()->xboxController.getLeftX(), ()->xboxController.getRawAxis(2))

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

    new Trigger(()->xboxController.getRawButton(1)).whileTrue(
      swerve.setAngleEngine(0, 1)
    );
    new Trigger(()->xboxController.getRawButton(2)).whileTrue(
      swerve.setAngleEngine(1, 1)
    );
    new Trigger(()->xboxController.getRawButton(3)).whileTrue(
      swerve.setAngleEngine(2, 1)
    );
    new Trigger(()->xboxController.getRawButton(4)).whileTrue(
      swerve.setAngleEngine(3, 1)
    );


    
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}

// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import java.io.File;

import edu.wpi.first.wpilibj.Filesystem;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.RepeatCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.Constants.ControllerConstants;
import frc.robot.Constants.LeverConstants;
import frc.robot.command.LeverCommand;
import frc.robot.subsystem.Lever;
import frc.robot.subsystem.Swerve;

public class RobotContainer {
  private final Swerve swerve;
  private final Lever lever;
  private final XboxController xboxController;
  public RobotContainer() {
    swerve = new Swerve(new File(Filesystem.getDeployDirectory(),
                                                                                "swerve"));
    lever = new Lever(LeverConstants.leverId);
    xboxController = new XboxController(0);
    configureBindings();
  }

  private void configureBindings() {
    swerve.setDefaultCommand(
      swerve.driveCommandRobotRelative(()->-xboxController.getLeftX()*ControllerConstants.joystickLimiter,
       ()->xboxController.getLeftY()*ControllerConstants.joystickLimiter, 
       ()->-xboxController.getRawAxis(2)*ControllerConstants.joystickLimiter)
    );

    /*new Trigger(()->xboxController.getRawButton(7)).whileTrue(
      swerve.driveCommand(()->-xboxController.getLeftX()*ControllerConstants.joystickLimiter,
       ()->xboxController.getLeftY()*ControllerConstants.joystickLimiter, 
       ()->-xboxController.getRawAxis(2)*ControllerConstants.joystickLimiter)
    );*/
    new Trigger(()->xboxController.getRawButton(12)).onTrue(
      Commands.runOnce(swerve::reset, swerve)
    );

    /*new Trigger(()->xboxController.getRawButton(10)).toggleOnTrue(
      new RepeatCommand(
        new SequentialCommandGroup(
          swerve.driveAuto(()->0, ()->0.1, ()->0.2, true).withTimeout(3),
          swerve.driveAuto(()->0, ()->-0.1, ()->-0.2, true).withTimeout(3)
        )
      )
    );*/
    /*new Trigger(()->xboxController.getStartButton()).toggleOnTrue(
      new SequentialCommandGroup(
        new LeverCommand(lever, 0.1).withTimeout(2),
        new LeverCommand(lever, -0.1).withTimeout(2)
      )
    ); */
    /*new Trigger(()->xboxController.getRawButton(10)).toggleOnTrue(
      new SequentialCommandGroup(
        swerve.driveCommand(()->0.0, ()->0.0, ()->0.3).withTimeout(2),
        swerve.driveCommand(()->0.0, ()->0.0, ()->-0.3).withTimeout(2),
        swerve.driveCommand(()->0.0, ()->0.0, ()->0.4).withTimeout(2),
        swerve.driveCommand(()->0.0, ()->0.0, ()->-0.1).withTimeout(2),
        swerve.driveCommand(()->0.0, ()->0.0, ()->-0.2).withTimeout(2)
      )
    );*/
    
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}

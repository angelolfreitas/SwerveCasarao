package frc.robot.subsystem;

import java.io.File;
import java.util.function.DoubleSupplier;


import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.networktables.StructArrayPublisher;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import swervelib.SwerveDrive;
import swervelib.parser.SwerveParser;
import swervelib.telemetry.SwerveDriveTelemetry;
import swervelib.telemetry.SwerveDriveTelemetry.TelemetryVerbosity;

public class Swerve extends SubsystemBase{
    SwerveDrive swerveDrive;
    
    StructArrayPublisher<SwerveModuleState> publisher = NetworkTableInstance.getDefault()
.getStructArrayTopic("MyStates", SwerveModuleState.struct).publish();
    public Swerve(File directory){
        SwerveDriveTelemetry.verbosity = TelemetryVerbosity.HIGH;

        try {
            swerveDrive = new SwerveParser(directory).createSwerveDrive(4);
            swerveDrive.resetDriveEncoders();
        } catch (Exception e) {
           e.printStackTrace();
        }
    }

    @Override
    public void periodic() {
        publisher.set(swerveDrive.getStates());
    }

    public Command setAngleEngine(int index, double power){
        return run(()->{
            swerveDrive.getModules()[index].getAngleMotor().set(power);
        });
    }
    public Command setVelocityEngine(int index, double power){
        return run(()->{
            swerveDrive.getModules()[index].getDriveMotor().set(power);
        });
    }
    public Command driveCommand(DoubleSupplier translationX, DoubleSupplier translationY, DoubleSupplier heading){

        return run(()->
            swerveDrive.drive(
                new Translation2d(translationX.getAsDouble()*swerveDrive.getMaximumChassisVelocity(),
                                    translationY.getAsDouble()*swerveDrive.getMaximumChassisVelocity()),
                                    heading.getAsDouble()*swerveDrive.getMaximumChassisAngularVelocity(),
                                    true,
                                    false
            )
        );
        
    }

    public void reset(){
        swerveDrive.zeroGyro();
    }


    
}

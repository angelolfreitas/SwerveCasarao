package frc.robot.subsystem;

import java.io.File;
import java.util.function.DoubleSupplier;

import edu.wpi.first.math.filter.SlewRateLimiter;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.networktables.StructArrayPublisher;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants.ControllerConstants;
import swervelib.SwerveDrive;
import swervelib.parser.SwerveParser;
import swervelib.telemetry.SwerveDriveTelemetry;
import swervelib.telemetry.SwerveDriveTelemetry.TelemetryVerbosity;

public class Swerve extends SubsystemBase{
    private SwerveDrive swerveDrive;
    
private StructArrayPublisher<SwerveModuleState> publisher = NetworkTableInstance.getDefault()
.getStructArrayTopic("MyStates", SwerveModuleState.struct).publish();


    private SlewRateLimiter xAxis, yAxis, zAxis;
    public Swerve(File directory){
        SwerveDriveTelemetry.verbosity = TelemetryVerbosity.HIGH;

        try {
            swerveDrive = new SwerveParser(directory).createSwerveDrive(4);
            swerveDrive.resetDriveEncoders();

            xAxis = new SlewRateLimiter(ControllerConstants.maxAcceleration);
            yAxis = new SlewRateLimiter(ControllerConstants.maxAcceleration);
            zAxis = new SlewRateLimiter(ControllerConstants.maxAcceleration);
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

        return driveCommand(translationX, translationY, heading, true);
        
    }
     public Command driveCommandRobotRelative(DoubleSupplier translationX, DoubleSupplier translationY, DoubleSupplier heading){

        return driveCommand(translationX, translationY, heading, false);
        
    }
    public Command driveCommand(DoubleSupplier translationX, DoubleSupplier translationY, DoubleSupplier heading, boolean isFieldRelative){

        return run(()->{
            double x = rateVerifier(translationX.getAsDouble(), xAxis),
                y = rateVerifier(translationY.getAsDouble(), yAxis),
                z = rateVerifier(heading.getAsDouble(), zAxis);

            SmartDashboard.putNumber("xAxis", x);
            SmartDashboard.putNumber("yAxis", y);
            SmartDashboard.putNumber("zAxis", z);

            swerveDrive.drive(
                new Translation2d(x*swerveDrive.getMaximumChassisVelocity(),
                                    y*swerveDrive.getMaximumChassisVelocity()),
                                    z*swerveDrive.getMaximumChassisAngularVelocity(),
                                    isFieldRelative,
                                    false
            );
        }
            
        );
        
    }

    public Command driveAuto(DoubleSupplier translationX, DoubleSupplier translationY, DoubleSupplier heading, boolean isFieldRelative){

        return run(()->{
            double x = translationX.getAsDouble(),
                y = translationY.getAsDouble(),
                z = heading.getAsDouble();

            SmartDashboard.putNumber("xAxis", x);
            SmartDashboard.putNumber("yAxis", y);
            SmartDashboard.putNumber("zAxis", z);

            swerveDrive.drive(
                new Translation2d(x*swerveDrive.getMaximumChassisVelocity(),
                                    y*swerveDrive.getMaximumChassisVelocity()),
                                    z*swerveDrive.getMaximumChassisAngularVelocity(),
                                    isFieldRelative,
                                    false
            );
        }
            
        );
        
    }

    public void reset(){
        swerveDrive.resetDriveEncoders();
    }

    private double rateVerifier(double measure, SlewRateLimiter slewRateLimiter){
        if(Math.abs(measure)<ControllerConstants.deadband)slewRateLimiter.reset(0.0);

       return slewRateLimiter.calculate(measure);

    }


    
}

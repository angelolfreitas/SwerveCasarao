package frc.robot.subsystem;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Lever extends SubsystemBase{

    private final SparkMax motor;
    public Lever(int id){
        motor = new SparkMax(id, MotorType.kBrushless);
    }

    public void setPower(double potencia){
        motor.set(potencia);
    }
    
}

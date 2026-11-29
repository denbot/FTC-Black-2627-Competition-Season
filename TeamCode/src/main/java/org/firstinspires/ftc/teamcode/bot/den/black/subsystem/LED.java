package org.firstinspires.ftc.teamcode.bot.den.black.subsystem;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.bot.den.black.Constants;

public class LED {
    private int numberLEDs = 35;
    private CRServo leds = null;
    private final Telemetry telemetry;

    public LED(Telemetry telemetry){
        this.telemetry=telemetry;
    }

    public void init(HardwareMap hardwareMap){
        leds = hardwareMap.get(CRServo.class, Constants.Robot.ConfigNames.LEDs);
    }

    public void setLEDValue(double value)  {
        leds.setPower(value);
    }

    public void setResting(){
        setLEDValue(0.28);
    }
    public void setFire(){setLEDValue(-0.51);}
public void scanner(){setLEDValue(-0.34);}
    public void raceBackAndForthOrange(){
        setLEDValue(0);
    }
    public void spin(){
        setLEDValue(0.07);
    }public void policelights(){setLEDValue(-0.22);}


    public void setValueNegOne(){
        setLEDValue(-0.8);
    }

}

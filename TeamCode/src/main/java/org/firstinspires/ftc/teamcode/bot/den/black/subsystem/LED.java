package org.firstinspires.ftc.teamcode.bot.den.black.subsystem;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.bot.den.black.Constants;

public class LED {
    private CRServo leds = null;
    private final Telemetry telemetry;

    public LED(Telemetry telemetry){
        this.telemetry=telemetry;
    }

    public void init(HardwareMap hardwareMap){
        leds = hardwareMap.get(CRServo.class, Constants.Robot.ConfigNames.LEDs);
    }

    //Theoretical max/min is plus/minus 0.495
    public void setLEDValue(double value)  {
        leds.setPower(value);
    }
    public void setResting(){
        setLEDValue(0.285);
    }
    public void setFire(){
        setLEDValue(-0.515);
    }
    public void scannerGreen(){
        setLEDValue(-0.345);
    }
    public void raceBackAndForthOrange(){
        setLEDValue(0.005);
    }
    public void spinOrange(){
        setLEDValue(0.075);
    }
    public void policeLights(){
        setLEDValue(-0.225);
    }
}

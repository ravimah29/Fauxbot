package frc.robot.mechanisms;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import frc.lib.driver.IDriver;
import frc.lib.mechanisms.IMechanism;
import frc.lib.robotprovider.IRobotProvider;
import frc.lib.robotprovider.RobotMode;

@Singleton
public class GarageDoor implements IMechanism
{
    private boolean GarageButton;
 @Inject
    public GarageDoor(IDriver driver, IRobotProvider provider)
    { 
        
    }

    @Override
    public void readSensors()
    {
        
    }

    @Override
    public void update(RobotMode mode)
    {
        
    }

    @Override
    public void stop()
    {
        
    }
    
}


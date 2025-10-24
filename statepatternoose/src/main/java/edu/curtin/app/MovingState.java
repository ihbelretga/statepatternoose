package edu.curtin.app;

public class MovingState implements ProbeState{ 
	@Override
	public void newDestination(Probe pb, double longg, double latt){ 
        pb.setdestination(longg, latt);

		//set destination values in the probe 
        pb.addtohistory("       in Low Power Mode State: New Destiantion Declared");
	} 
	@Override
	public void pendingresults(Probe pb){ 
		
	} 
	@Override
	public void startMeasurements(Probe pb, double longg, double latt){ 
		//delete values for measuring state 
		//change the measuring state 
        pb.addtohistory("       In Moving State: We have decided to switch to Measurement State");
		pb.setState(new MeasuringState());
		//initialise measuring values for the probe 
	} 
	@Override
	public void endMeasurements(Probe pb){ 
		//change to measuring state 
        pb.addtohistory("       In Moving State: We have decided to switch to Measurement State");
        pb.setState(new MeasuringState());
		//make values null 
	} 
	@Override
	public void startMoving(Probe pb){ 

	} 
	@Override
	public void goIdle(Probe pb){ 
		System.out.println("In Moving State now moving to Low Power mode state ");
        pb.addtohistory("       In Moving State: We have decided to switch to Low Power Mode");
		pb.setState(new LowPowerModeState());
		//change the pb to lose all its values 
		pb.changeValues(0.0,0.0,0.0,0.0, 0, ""); 
	} 

    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
} 

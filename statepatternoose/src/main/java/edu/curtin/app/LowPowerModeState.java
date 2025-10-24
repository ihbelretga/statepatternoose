package edu.curtin.app;

public class LowPowerModeState implements ProbeState{ 
	@Override
	public void newDestination(Probe pb, double longg, double latt){ 
		//change to destination state 
		pb.setState(new MovingState());
        pb.setdestination(longg, latt);

		//set destination values in the probe 
        pb.addtohistory("       in Low Power Mode State: New Destiantion Declared");
	} 
	@Override
	public void pendingresults(Probe pb){ 
		//changes the measuring state 
		pb.setState(new MeasuringState());
        pb.addtohistory("       In Low Power Mode State: Changing to Measuring State");
        pb.pendingresults(pb);
		//calls pending results 
	} 
	@Override
	public void startMeasurements(Probe pb, double longg, double latt){ 
		//change the measuring state 
		pb.setState(new MeasuringState());
        pb.addtohistory("       In Low Power Mode State: Changing to Measuring State");
		//initialise measuring values for the probe 
	} 
	@Override
	public void endMeasurements(Probe pb){ 
		//change to measuring state 
		pb.setState(new MeasuringState());
        pb.setmeasurements(0, null);
        pb.addtohistory("       In Low Power Mode, switching off measurements");   
        pb.addtohistory("       In Low Power Mode State: Changing to Measuring State");
		//make values null 
	} 
	@Override
	public void startMoving(Probe pb){ 

	} 
	@Override
	public void goIdle(Probe pb){ 
		pb.changeValues(0.0,0.0,0.0,0.0, 0, ""); 
	} 

    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
} 

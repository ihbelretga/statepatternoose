package edu.curtin.app;

public class MeasuringState implements ProbeState{ 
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

		//checks if measuring type string is null 
		//checks if sol is also null 
		//if both values are null we will print out that they are null and we are no longer measuring anymore 
		//change to idle or low power mode 
        int sols = pb.getSols(); 
        String measure = pb.getMeasuringType(); 
        if((sols != 0) && (measure != "")){ 
            System.out.println("	" +	pb.getName() + "  We are currently measuring: " + measure  + " we have " + sols + " left");
        }
        else if(sols == 0){ 
            //nothing happens
        }
        pb.stillMeasuring(pb);
		
	} 
	@Override
	public void startMeasurements(Probe pb, double longg, double latt){ 
        pb.setState(new MeasuringState());
		//do nothing here
	} 
	@Override
	public void endMeasurements(Probe pb){ 
        pb.setmeasurements(0, null);
        pb.setState(new MeasuringState());
		//do nothing here 
	} 
	@Override
	public void startMoving(Probe pb){ 
		//get the measurements from the runner and then update the longitude and latitude values accordingly 
	} 
	@Override
	public void goIdle(Probe pb){ 
		System.out.println("In moving state, now changing to idle state");
        pb.addtohistory("       In low Power Mode State: We have decided to switch to Low Power Mode");
		pb.setState(new LowPowerModeState());
		//change the pb to lose all its values 
		pb.changeValues(0.0,0.0,0.0,0.0, 0, ""); 
	} 

    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
}

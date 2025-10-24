package edu.curtin.app;

interface ProbeState{ 
	void newDestination(Probe pb, double ll, double lo); 
	void pendingresults(Probe pb); 
	void startMeasurements(Probe pb, double longg, double latt); 
	void endMeasurements(Probe pb); 
	void startMoving(Probe pb); 
	void goIdle(Probe pb); 
}
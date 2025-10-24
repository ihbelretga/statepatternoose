package edu.curtin.app;

import java.util.ArrayList;
import java.util.List;

class Probe{ 
	private double longitude; 
	private double latitude; 
	private double destinationlongitude; 
	private double destinationlatitude; 
	private ProbeState currentstate; 
	private int sol; 
	private String MeasuringType; 
	private List<String> historyList;
    private String name;
    //private List<Object> parameterList;
    public String getName() {
        return name;
    }

	public void setcoordinates(double longitude , double latitude ){ 
		this.longitude = longitude; 
		this.latitude = latitude; 
        String lon = Double.toString(longitude);
        String lat = Double.toString(latitude);
        historyList.add("       Coordinates are: " + lon + " " + lat);
	} 

	public void setdestination(double destiantionlongitude, double destiantionlatitude) { 
		this.destinationlongitude = destiantionlongitude; 
		this.destinationlatitude = destiantionlatitude; 
        String destl = Double.toString(destiantionlatitude); 
        String destlo = Double.toString(destiantionlongitude);
        historyList.add("       Desired Destination: " + destl + " " + destlo);
		//add this to parameter list 
	}

	public void setState(ProbeState state){ 
		this.currentstate = state; 
        historyList.add("       Changed the state to: " + currentstate );
	} 

	public void setmeasurements(int sol, String measuringType){ 
		this.sol = sol; 
		this.MeasuringType = measuringType; 
        String myString = Integer.toString(sol);
        historyList.add("       Measurement Type is " + MeasuringType + " " + "RemainingSols is: " + myString);
	} 

    public void decodemessage(Probe probe, String message){
        try{
            String messagearray[] = message.split(" "); 
            boolean checker = true; 
            while(checker){  
                if(messagearray[1].contains("status")){ 
                    probe.allparameters();
                    checker = false; 
                }
                else if(messagearray[1].contains("at")){ 
                    double cor1 = Double.parseDouble(messagearray[2]); 
                    double cor2 = Double.parseDouble(messagearray[3]); 
                    probe.setcoordinates(cor1, cor2); 
                    checker = false; 
                }
                else if(messagearray[1].contains("history")){ 
                    for(String his: historyList){ 
                        System.out.println(his); 
                    }
                    checker = false; 
                }
                else if(messagearray[1].contains("move")){ 
                    double updown = Double.parseDouble(messagearray[2]); 
                    double leftright = Double.parseDouble(messagearray[3]);
                    longitude += updown; 
                    latitude += leftright; 
                    historyList.add("       we have moved the probe by " + messagearray[2] + " " + messagearray[3]); 
                    checker = false; 
                }
                else if(messagearray[1].contains("measure")){ 
                    int numberofsols = Integer.parseInt(messagearray[3]);
                    MeasuringType = messagearray[2]; 
                    sol = numberofsols; 
                    historyList.add("       We have just started measuring" +  MeasuringType +" and we have this many sols remaining for this measurement" + sol); 
                    checker = false; 
                }
                else{ 
                    System.out.println("this is an error message"); 
                    checker = false; 
                }
            }
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid message format: " + message);
        }
    }

    public void allparameters(){ 
        if((longitude != 0.0) && (latitude != 0.0)){ 
            System.out.println("Current lonitude is:" + longitude + " " + "Current latitude is:" + latitude);
        }
        if((destinationlatitude != 0.0 ) && (destinationlongitude != 0.0)){ 
            System.out.println("destination longitude is:" + destinationlatitude+" " + "destination longitude is: " + destinationlongitude );
        }
        if((sol != 0) && (MeasuringType != null)){ 
            System.out.println("the probe is currently measuring: " + MeasuringType + " " + "The pending sols for this measurement is" + sol + "\n");
        }
        historyList.add("       Printing all parameters"); 
    }

    public void history(){ 
        System.out.println("\n");
        System.out.println("    The History of the Probe");
        for(String his : historyList){ 
            System.out.println(his);
        }
    }

    public void addtohistory(String aTTT){ 
        historyList.add(aTTT);
    }

	public Probe(String name){ 
		this.currentstate = new LowPowerModeState(); 
		this.historyList = new ArrayList<>(); 
        this.name = name; 
        //this.parameterList = new ArrayList<>();
        historyList.add("       Created a probe");
	}

    public void stillMeasuring(Probe pb) {
        int sols = pb.getSols();
        String measure = pb.getMeasuringType();

        if (sols > 0 && measure != null && !measure.isEmpty()) {
            pb.setmeasurements(sols - 1, measure);
            pb.addtohistory("       Still measuring " + measure + ": remaining sols = " + (sols - 1));
        } else {
            pb.addtohistory("       Finished measuring, switching to idle state.");
            pb.setState(new LowPowerModeState());
        }
    }
    public int getSols(){ 
        return sol; 
    }

    public String getMeasuringType(){ 
        return MeasuringType; 
    }

	//all the stuff for the probe 
	public void newDestination(Probe pb, double long3, double lat3){ 
		currentstate.newDestination(pb, long3, lat3); 
	} 
	public void pendingresults(Probe pb){ 
		currentstate.pendingresults(pb); 
	} 
	public void startMeasurements(Probe pb, double long3, double lat3){ 
		currentstate.startMeasurements(pb, long3, lat3);
	} 
	public void endMeasurements(Probe pb){ 
		currentstate.endMeasurements(pb); 
	} 
	public void startMoving(Probe pb){ 
		currentstate.startMoving(pb); 
	} 
	public void goIdle(Probe pb){ 
		currentstate.goIdle(pb); 
	}

    public void getHistoryList() {
        historyList.clear();
    }
    public void changeValues(double object, double object2, double object3, double object4, int object5, String object6) {
        longitude = (double) object; 
        latitude = (double) object2; 
        destinationlatitude = (double) object3; 
        destinationlongitude = (double) object4; 
        sol = (int) object5; 
        MeasuringType =  (String) object6; 
        historyList.add("       Changed to Low Power Mode: All values changed to null");
    } 
} 

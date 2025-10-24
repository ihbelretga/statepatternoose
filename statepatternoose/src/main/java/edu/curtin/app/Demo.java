package edu.curtin.app;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Use this code to get started on Assignment 2. You are free to modify or replace this file as
 * needed (to fulfil the assignment requirements, of course).
 */
public class Demo
{
    public static void main(String[] args)
    {
        CommsGenerator inp = new CommsGenerator();
        // CommsGenerator inp = new CommsGenerator(123);  // Seed for the random number generator
        // inp.setErrorProbability(0.0);

        double long2 = 2.0, lat= 3.0, destlong = 4.0 , destlat= 9.0; 
        int sol = 3; 
        int solys = 0; 
        String measuringtype = "Dust"; 

        List<Probe> ProbeList = new ArrayList<>();
        Probe rover0 = new Probe("rover0"); 
        ProbeList.add(rover0);
        Probe rover1 = new Probe("rover1"); 
        ProbeList.add(rover1);
        Probe rover2 = new Probe("rover2"); 
        ProbeList.add(rover2);
        Probe rover3 = new Probe("rover3");
        ProbeList.add(rover3);
        Probe rover4 = new Probe("rover4");
        ProbeList.add(rover4);
        Probe drone0 = new Probe("drone0"); 
        ProbeList.add(drone0);
        Probe drone1 = new Probe("drone1");  
        ProbeList.add(drone1);
        Probe drone2 = new Probe("drone2"); 
        ProbeList.add(drone2);
        
        //String messagearray2[] = msg.split(" "); 
        //targetName = messagearray2[0].replace("-", "");
        //for (Probe prob: ProbeList){ 
            //if (prob.getName().equals(targetName)) {
                //prob.decodemessage(prob, message);
                //break; // found the matching probe, no need to keep looping
            //}
        //}

        try
        {
            while(System.in.available() == 0)
            {
                // ... ?

                // For illustration purposes -- this just prints out the messages as they come in.
                System.out.println("---");
                String msg = inp.nextMessage();
                while(msg != null)
                {
                    System.out.println(msg);
                    String messagearray2[] = msg.split(" "); 
                    String targetName = messagearray2[0].replace("-", "");
                    for (Probe prob: ProbeList){ 
                        boolean checked = true;
                        //while(checked) 
                        //{ 
                            if (prob.getName().equals(targetName)) {
                                prob.decodemessage(prob, msg);
                                //checked = false; // found the matching probe, no need to keep looping
                            }
                        //}
                    }
                    for (Probe prob: ProbeList){ 
                        prob.pendingresults(prob); 
                    }

                    
                    // System.out.println("\033[34;1m" + msg + "\033[m");  // Blue text, if your terminal supports it and you want to be fancy
                    msg = inp.nextMessage();
                }

                for (Probe prob : ProbeList) {
                    prob.getHistoryList();
                }
                // Wait 1 second
                try
                {
                    Thread.sleep(1000);
                }
                catch(InterruptedException e)
                {
                    throw new AssertionError(e);
                }
            }
        }
        catch(IOException e)
        {
            System.out.println("Error reading user input");
        }

    }
}
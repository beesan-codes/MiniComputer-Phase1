/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author HITECH
 */
public class Monitor implements Connectable{
    private String deviceName;
    private boolean connected;
    private double screenSize;
    private String resolution;

    public Monitor(String deviceName,  double screenSize, String resolution) {
        this.deviceName = deviceName;
        this.connected = false;
        this.screenSize = screenSize;
        this.resolution = resolution;
    }

    @Override
    public boolean connect() {
       if(connected) {
           return false;
       }
       connected = true;
       return true;
    }
    

    @Override
    public boolean disconnect() {
        if(!connected){
            return false;
        }
        connected =false;
        return true;
    }

    @Override
    public boolean isConnected() {
       return connected;
    }

    @Override
    public String getDeviceName() {
        return deviceName;
    }
        public void displayScreenInfo() {
        System.out.println("Monitor Name: " + deviceName);
        System.out.println("Screen Size: " + screenSize + " inches");
        System.out.println("Resolution: " + resolution);
    }

    public double getScreenSize() {
        return screenSize;
    }

    public String getResolution() {
        return resolution;
    }
    
    
    
    
    
    
    
    
}

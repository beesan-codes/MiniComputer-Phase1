/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author HITECH
 */
public class Printer implements Connectable{
    private String deviceName;
    private boolean connected;
      private int inkLevel;
    private int paperCount;

    public Printer(String deviceName, int inkLevel, int paperCount) {
        this.deviceName = deviceName;
        this.connected = false;
        this.inkLevel = inkLevel;
        this.paperCount = paperCount;
    }

   
    
    @Override
    public boolean connect() {
        if(connected){
            return false;
            
        }
        connected =true;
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
      public int getInkLevel() {
        return inkLevel;
    }

    public int getPaperCount() {
        return paperCount;
    }
      public void displayInfo() {
        System.out.println("Printer Name: " + deviceName);
        System.out.println("Connected: " + connected);
        System.out.println("Ink Level: " + inkLevel + "%");
        System.out.println("Paper Count: " + paperCount);
    }
    
    
}

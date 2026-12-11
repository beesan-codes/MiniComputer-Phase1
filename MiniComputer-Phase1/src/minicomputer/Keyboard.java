/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author HITECH
 */
public class Keyboard implements Connectable{
    
   
    private String deviceName;
    private boolean connected;
    private String keyboardType;
    private int numberOfKeys;

   
    public Keyboard(String deviceName, String keyboardType,
                    int numberOfKeys) {
        this.deviceName = deviceName;
        this.keyboardType = keyboardType;
        this.numberOfKeys = numberOfKeys;
        this.connected = false;
    }

  
    @Override
    public boolean connect() {
        if (connected) {
            return false;
        }

        connected = true;
        return true;
    }

   
    @Override
    public boolean disconnect() {
        if (!connected) {
            return false;
        }

        connected = false;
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

    
    public String typeText(String text) {

        if (!connected) {
            return "Keyboard is not connected.";
        }

        if (text == null || text.trim().isEmpty()) {
            return "No text entered.";
        }

        return "Typed text: " + text;
    }

   
    public String getKeyboardType() {
        return keyboardType;
    }

    public int getNumberOfKeys() {
        return numberOfKeys;
    }

    
    public void displayInfo() {
        System.out.println("Keyboard Name: " + deviceName);
        System.out.println("Connected: " + connected);
        System.out.println("Keyboard Type: " + keyboardType);
        System.out.println("Number of Keys: " + numberOfKeys);
    }
}

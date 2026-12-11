/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package minicomputer;

/**
 *
 * @author HITECH
 */
public interface Connectable {
    boolean connect();
    boolean disconnect();
    boolean isConnected();
    String getDeviceName();
    
    
    
}

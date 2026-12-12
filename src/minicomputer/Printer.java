/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author M.T
 */
public class Printer implements Connectable{
    private String deviceName;
    private boolean connected;

    public Printer(String deviceName) {
        this.deviceName = deviceName;
        this.connected = false;
    }

    @Override
    public String getDeviceName() {
        return deviceName;
    }

    @Override
    public boolean isConnected() {
        return connected;
    }
    
     @Override
    public void connect(){
        connected=true;
        System.out.println("Printer Connected");
        System.out.println("Printer Ready for Printing");
    }
    @Override
    public void disconnect(){
    connected = false;
        System.out.println("Printer Disconnected");
    }
    
    
}

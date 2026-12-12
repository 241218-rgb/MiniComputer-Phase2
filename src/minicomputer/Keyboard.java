/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author M.T
 */
public class Keyboard implements Connectable{
    
    private String deviceName;
    private boolean connected;

    public Keyboard(String deviceName) {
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
        System.out.println("Keyboard Connected");
        System.out.println("Keyboard Ready for Typing");
    }
    @Override
    public void disconnect(){
    connected = false;
        System.out.println("keyboard Disconnected");
    }
}

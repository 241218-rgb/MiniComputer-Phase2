/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package minicomputer;

/**
 *
 * @author M.T
 */
public interface Connectable {
    public void connect();
    
    public void disconnect();
    
    public String getDeviceName();
    
    public boolean isConnected();
            
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author M.T
 */
public abstract class Storage {
    
    private String deviceName;
    private int totalCapacity;
    private int usedCapacity;

    public Storage(String deviceName, int totalCapacity) {
        this.deviceName = deviceName;
        
        if(totalCapacity>0)
        this.totalCapacity = totalCapacity;
        else
            this.totalCapacity=1;
        
        this.usedCapacity = 0;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedCapacity() {
        return usedCapacity;
    }
    
    public int getAvailableSpace(){
        return totalCapacity-usedCapacity;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }
    
    public boolean storeData(int amount){
        if (amount > 0 && amount <= getAvailableSpace()) {
            usedCapacity = usedCapacity + amount;
            return true;
        }

        return false;
    }
    
    
    public boolean removeData(int amount){
        if (amount>0&&amount<=usedCapacity) {
            usedCapacity=usedCapacity-amount;
            return true;
        }
        return false;
    }
    
    public void displaySpecifications() {
        System.out.println("Storage Name: " + deviceName);
        System.out.println("Total Storage: " + totalCapacity + " GB");
        System.out.println("Used Storage: " + usedCapacity + " GB");
        System.out.println("Available Storage: " + getAvailableSpace() + " GB");
    }
    public abstract void readData(int amount);
    public abstract void writeData(int amount);

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author M.T
 */
public class SSD extends Storage{

    public SSD(String deviceName, int totalCapacity) {
        super(deviceName, totalCapacity);
    }
    @Override
    public void readData(int amount){
        if(amount >0 && amount <= getUsedCapacity()){
            System.out.println("Reading data from SDD");
            System.out.println("Read Speed: 500 MB/s");
        }
        else{
            System.out.println("Invalid Read Operation");
        }
    }
    @Override
    public void writeData(int amount){
        if (storeData(amount)) {
            System.out.println("Writing data to SDD");
            System.out.println("write Speed: 450 MB/s");
            
        } else {
            System.out.println("Invalid Write Operation");
        }
    }
    @Override
    public void displaySpecifications(){
        System.out.println("Storage Tybe: SDD");
        super.displaySpecifications();
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author M.T
 */
public class HDD extends Storage{

    public HDD(String deviceName, int totalCapacity) {
        super(deviceName, totalCapacity);
    }
    
    @Override
    public void readData(int amount){
        if(amount >0 && amount <= getUsedCapacity()){
            System.out.println("Reading data from HDD");
            System.out.println("Read Speed: 100 MB/s");
        }
        else{
            System.out.println("Invalid Read Operation");
        }
    }
    @Override
    public void writeData(int amount){
        if (storeData(amount)) {
            System.out.println("Writing data to HDD");
            System.out.println("write Speed: 80 MB/s");
            
        } else {
            System.out.println("Invalid Write Operation");
        }
    }
    @Override
    public void displaySpecifications(){
        System.out.println("Storage Tybe: HDD");
        super.displaySpecifications();
    }
}

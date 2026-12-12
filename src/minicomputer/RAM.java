/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author M.T
 */
public class RAM 
{
    private int totalCapacity;
    private int usedMemory;

    public RAM(int totalCapacity) {
     
        this.totalCapacity = totalCapacity;
        this.usedMemory = 0;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedMemory() {
        return usedMemory;
    }  
    
    
       public int getAvailableMemory() {
        return totalCapacity - usedMemory;
    }

    public boolean allocateMemory(int amount) {

        if (amount > 0 && amount <= getAvailableMemory()) {
            usedMemory = usedMemory + amount;
            return true;
        }

        return false;
    }

    public boolean releaseMemory(int amount) {

        if (amount > 0 && amount <= usedMemory) {
            usedMemory = usedMemory - amount;
            return true;
        }
        return false;
    }
    
    public void displayMemory(){
        System.out.println("Total RAM: "+totalCapacity+"MB");
        System.out.println("Used RAM: " + usedMemory + " MB");
        System.out.println("Available RAM: " + getAvailableMemory() + " MB");
    }
    
}

       

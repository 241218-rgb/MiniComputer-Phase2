/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

import java.util.ArrayList;

/**
 *
 * @author M.T
 */
public class Computer {
    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;
    private ArrayList<Connectable> devices;

    public Computer(String name, CPU cpu, RAM ram, Storage storage) {
        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.poweredOn = false;
        
        devices = new ArrayList<Connectable>();
    }

    public String getName() {
        return name;
    }

    public CPU getCpu() {
        return cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public boolean isPoweredOn() {
        return poweredOn;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public void powerOn() {

        if (poweredOn == false) {
            poweredOn = true;
            cpu.resetRegisters();
            System.out.println("Computer is ON");
        } else {
            System.out.println("Computer is already ON");
        }
    }

    public void shutDown() {

        if (poweredOn == true) {
            poweredOn = false;
            System.out.println("Computer is OFF");
        } else {
            System.out.println("Computer is already OFF");
        }
    }
    
    
     public void displayPowerStatus() {

        if (poweredOn == true)
            System.out.println("Power Status: ON");
        else
            System.out.println("Power Status: OFF");
    }
     
    public void displaySpecifications() {

        System.out.println("Computer Name: " + name);

        cpu.displaySpecifications();
        ram.displayMemory();
        storage.displaySpecifications();
        displayPowerStatus();
    }

    Object getRAM() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public boolean replaceCPU(CPU cpu){
        if(poweredOn == false && cpu != null){
            
            this.cpu=cpu;
            return true;
        }
        return false;
    }
    
     public boolean replaceRAM(RAM ram){
        if(poweredOn == false && ram != null){
            
            this.ram=ram;
            return true;
        }
        return false;
    }
     
      public boolean replaceStorage(Storage storage){
        if(poweredOn == false && storage != null){
            
            this.storage=storage;
            return true;
        }
        return false;
    }
      
    public boolean connectDevice(Connectable device){
        if(device != null && !devices.contains(device) && !device.isConnected()){
            device.connect();
            devices.add(device);
            return true;
        }
        return false;
    }
    
     public boolean disconnectDevice(int index){
        if(index >= 0 && index < devices.size()){
            devices.get(index).disconnect();
            devices.remove(index);
            return true;
        }
        return false;
    }
     
     public void displayDevices(){
       if(devices.isEmpty()){
        System.out.println("No connected Devices");}
       else{
        for(int i=0; i<devices.size();i++){
            System.out.println(i+". "+devices.get(i).getDeviceName());
        }
       }
    }  
}


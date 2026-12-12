/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minicomputer;

/**
 *
 * @author M.T
 */
public class CPU {
    private String model;
    private int cores;
    private double clockSpeed;
    private int accumulator;
    private int programCounter;

    public CPU(String model, int cores, double clockSpeed) {
     
        this.model = model;
        this.cores = cores;
        this.clockSpeed = clockSpeed;
        this.accumulator=0;
        this.programCounter=0;
    }
   
    public String getModel() {
        return model;
    }

    public int getCores() {
        return cores;
    }

    public double getClockSpeed() {
        return clockSpeed;
    }

    public int getAccumulator() {
        return accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setCores(int cores) {
        this.cores = cores;
    }

    public void setClockSpeed(double clockSpeed) {
        if (clockSpeed>0&& clockSpeed<=Double.MAX_VALUE) {
            this.clockSpeed = clockSpeed;
        }
    }
    public void resetRegisters(){
        accumulator=0;
        programCounter=0;
    }
    
         public void displaySpecifications() {

        System.out.println("CPU Model: " + model);
        System.out.println("Number of Cores: " + cores);
        System.out.println("Clock Speed: " + clockSpeed + " GHz");
        System.out.println("Accumulator: "+accumulator);
        System.out.println("Program Counter: "+programCounter);
    }
     
}

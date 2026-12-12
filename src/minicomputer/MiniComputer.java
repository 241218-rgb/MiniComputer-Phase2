/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package minicomputer;
import java.util.Scanner;
public class MiniComputer {

    /**
     * @param args the command line arguments
     */
  public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Computer pc = null;
        int choice;

        do {

            System.out.println("\n===== MiniComputer =====");
            System.out.println("1. Create Computer");
            System.out.println("2. Power ON");
            System.out.println("3. Power OFF");
            System.out.println("4. Display Specifications");
            System.out.println("5. Display Power Status");
            System.out.println("6. Display RAM");
            System.out.println("7. Allocate RAM");
            System.out.println("8. Release RAM");
            System.out.println("9. Display Storage");
            System.out.println("10. Store Data");
            System.out.println("11. Remove Data");
            System.out.println("12. Read Data");
            System.out.println("13. Write Data");
            System.out.println("14. Replace CPU");
            System.out.println("15. Replace RAM");
            System.out.println("16. Replace Storage");
            System.out.println("17. Connect Device");
            System.out.println("18. Disconnect Device");
            System.out.println("19. Display Connected Devices");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            if (pc == null && choice >= 2 && choice <= 19) {
                System.out.println("Create a computer first!");
                continue;
            }

            switch (choice) {

                case 1:

                    input.nextLine();

                    System.out.print("Computer Name: ");
                    String name = input.nextLine();

                    System.out.print("CPU Model: ");
                    String model = input.nextLine();

                    System.out.print("Number of Cores: ");
                    int cores = input.nextInt();

                    System.out.print("Clock Speed: ");
                    double speed = input.nextDouble();

                    System.out.print("RAM Capacity (MB): ");
                    int ramSize = input.nextInt();

                    input.nextLine();

                    System.out.print("Storage Name: ");
                    String storageName = input.nextLine();

                    System.out.print("Storage Capacity (GB): ");
                    int storageSize = input.nextInt();

                    if (cores > 0 && speed > 0 &&
                        speed <= Double.MAX_VALUE &&
                        ramSize > 0 && storageSize > 0) {

                        CPU cpu = new CPU(model, cores, speed);

                        RAM ram = new RAM(ramSize);

                        Storage storage = new SSD(storageName, storageSize);

                        pc = new Computer(name, cpu, ram, storage);

                        System.out.println("Computer Created");

                    } else {
                        System.out.println("Invalid specifications");
                    }

                    break;

                case 2:
                    pc.powerOn();
                    break;

                case 3:
                    pc.shutDown();
                    break;

                case 4:
                    pc.displaySpecifications();
                    break;

                case 5:
                    pc.displayPowerStatus();
                    break;

                case 6:
                    pc.getRam().displayMemory();
                    break;

                case 7:

                    System.out.print("Enter amount: ");
                    int allocate = input.nextInt();

                    if (pc.getRam().allocateMemory(allocate))
                        System.out.println("Memory allocated");
                    else
                        System.out.println("Invalid allocation");

                    break;

                case 8:

                    System.out.print("Enter amount: ");
                    int release = input.nextInt();

                    if (pc.getRam().releaseMemory(release))
                        System.out.println("Memory released");
                    else
                        System.out.println("Invalid release");

                    break;

                case 9:
                    pc.getStorage().displaySpecifications();
                    break;

                case 10:

                    System.out.print("Enter data size: ");
                    int store = input.nextInt();

                    if (pc.getStorage().storeData(store))
                        System.out.println("Data stored");
                    else
                        System.out.println("Invalid operation");

                    break;

                case 11:

                    System.out.print("Enter data size: ");
                    int remove = input.nextInt();

                    if (pc.getStorage().removeData(remove))
                        System.out.println("Data removed");
                    else
                        System.out.println("Invalid operation");

                    break;
                    
                case 12:
                    System.out.println("Enter read size: ");
                    int read = input.nextInt();
                    
                    pc.getStorage().readData(read);
                    break;
                    
                case 13:
                    System.out.println("Enter write size: ");
                    int write=input.nextInt();
                    
                    pc.getStorage().writeData(write);
                    break;
                    
                case 14:
                    input.nextLine();
                    System.out.println("CPU Model: ");
                    String newModel= input.nextLine();
                    
                    System.out.println("Number of Cores");
                    int newCores= input.nextInt();
                    
                    System.out.println("Clock Speed: ");
                    double newSpeed= input.nextDouble();
                    
                    if(newCores <= 0 || !(newSpeed >0)|| newSpeed > Double.MAX_VALUE ){
                        System.out.println("Invalid CPU");
                        break;
                    }
                    
                    CPU newCPU=new CPU(newModel,newCores,newSpeed);
                       
                    if(pc.replaceCPU(newCPU))
                        System.out.println("CPU Replaced");
                    else
                        System.out.println("Turn Computer OFF First");
                    break;
                
                case 15:
                    System.out.println("New RAM Capacity: ");
                    int newRamcapacity= input.nextInt();
                    
                    if(newRamcapacity<=0){
                        System.out.println("Invalid capacity");
                        break;
                    }
                    
                    RAM newRAM=new RAM(newRamcapacity);
                    if(pc.replaceRAM(newRAM))
                        System.out.println("RAM Replaced");
                    else
                        System.out.println("Turn Computer OFF First");
                    break;
                
                case 16:
                    System.out.println("1.HDD");
                    System.out.println("2.SDD");
                    int newType= input.nextInt();
                    input.nextLine();
                    
                    System.out.println("Storage Name: ");
                    String newStorageName=input.nextLine();
                    
                    System.out.println("Storage Capacity: ");
                    int newCapacity= input.nextInt();
                    
                    if(newCapacity <= 0){
                        System.out.println("Invalid capasity");
                        break;
                    }
                    Storage newStorage;
                    
                    if(newType ==1)
                        newStorage =new HDD(newStorageName,newCapacity);
                    else if(newType==2)
                        newStorage=new SSD (newStorageName,newCapacity);
                    else{
                        System.out.println("Invalid Type");
                        break;
                    }
                    
                    if(pc.replaceStorage(newStorage))
                        System.out.println("Storage Replaced");
                    else
                        System.out.println("Turn Computer OFF First");
                    break;
                
                case 17:
                    System.out.println("1.Keyboard");
                    System.out.println("2. Printer");
                    
                    int deviceType=input.nextInt();
                    input.nextLine();
                    
                    System.out.println("Device Name: ");
                    String newDeviceName=input.nextLine();
                    Connectable device;
                    
                    if(deviceType ==1)
                        device = new Keyboard(newDeviceName);
                    else if(deviceType ==2)
                        device =new Printer(newDeviceName);
                    else{
                        System.out.println("Invalid Device");
                        break;
                    }
                    if(!pc.connectDevice(device))
                        System.out.println("Connection Failed");
                    break;
                    
                case 18:
                    pc.displayDevices();
                    
                    System.out.println("Enter Device Index: ");
                    int index = input.nextInt();
                    if(!pc.disconnectDevice(index))
                        System.out.println("Invalid Index");
                    break;
                    
                case 19:
                    pc.displayDevices();
                    break;
                    
                    

                case 0:
                    System.out.println("Goodbye");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);

        input.close();
    }
}
    

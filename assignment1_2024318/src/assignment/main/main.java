package assignment.main;
// import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.IOException;
import assignment.Exceptions.*;
import assignment.Fleet.*;
import assignment.Interfaces.*;
import assignment.Vehicles.*;

public class main {

    private static void runDemo(){
        FleetManager fl = new FleetManager();
        System.out.println("Running Demo");
        try {
            fl.addVehicle(new Car("C001", "Toyota", 180, 120,4));
            fl.addVehicle(new Truck("T001", "Volvo", 120, 180, 8));
            fl.addVehicle(new Airplane("A171", "Boeing 747", 900, 350, 85000));
            fl.addVehicle(new Bus("Red", "RR" , 150, 20, 8));
            fl.addVehicle(new CargoShip("MAESK", "Titanic", 50, 1500, false));

            for(Vehicle v : fl.searchByType(FuelConsumable.class)){
                ((FuelConsumable)v).refuel(200);
            }
            
            System.out.println("\nStarting a 100km journey");
            try {
                fl.startAllJourneys(100);
            } catch (InsufficientFuelException e) {
                System.out.println("Error: " + e.getMessage());
            }
            
            System.out.println("\nInitial Demo Report");
            System.out.println(fl.generateReport());
            
            System.out.println("Saving demo fleet to demo_fleet.csv");
            fl.saveToFile("demo_fleet.csv");
            System.out.println("Demo Complete\n");
            
        } catch (InvalidOperationException e){
            System.out.println("An error occurred ");
        }
    }

    public static void main(String[] args){
        System.out.println("Program starts");
        Scanner s = new Scanner(System.in);
        FleetManager fl = new FleetManager();
        boolean run = true;


        while (run){
            System.out.println("Menu");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Start Journey");
            System.out.println("4. Refuel All");
            System.out.println("5. Maintain All");
            System.out.println("6. Generate Report");
            System.out.println("7. Save Fleet to File");
            System.out.println("8. Load Fleet from File");
            System.out.println("9. Search by Type");
            System.out.println("10. List Maintenance Needs");
            System.out.println("11. Exit");
            System.out.println("12. Run Demo");
            System.out.print("Enter your choice: ");
            
            int choice = s.nextInt();
            s.nextLine();

            switch(choice){
                case 1:
                    // System.out.println("Enter vehicle type: ");
                    addV(fl, s);
                    break;
                    // fl.addVehicle(null);
                    //call a new func to add vehicle
                case 2:
                    System.out.print("Enter vehicle ID that has to be remove ");
                    String id = s.nextLine().trim();
                    try {
                        fl.removeVehicle(id);
                    } catch (InvalidOperationException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.print("Enter distance: ");
                    double di = Double.parseDouble(s.nextLine().trim());
                    try {
                        fl.startAllJourneys(di);
                    }catch (InvalidOperationException | InsufficientFuelException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Amount of fuel? ");
                    double amt = Double.parseDouble(s.nextLine().trim());
                    List<Vehicle> fle = fl.getCopy();
                    for(Vehicle v:fle){
                        if (v instanceof FuelConsumable){
                            try{
                                // ((FuelConsumable) v).refuel(amt);
                                ((FuelConsumable) v).refuel(amt);
                                // System.out.println("Refueled "+v.getId()+" with "+ amt);
                            }catch(Exception e){
                                System.out.println("Refuel error");
                            }
                        }else if(((Class<?>) v.getClass()) == CargoShip.class){
                            try{
                                ((CargoShip) v).refuel(amt);
                                // System.out.println("Refueled "+v.getId()+" with "+amt);
                            }catch(Exception e){
                                System.out.println("Refuel error");
                            }                            
                        }
                    }
                    // while(i<fle.size()){
                    //     Vehicle v = fle.get(i);

                    //     if (((Class<?>) v.getClass()) == FuelConsumable.class){
                    //         try{
                    //             ((FuelConsumable) v).refuel(amt);
                    //             System.out.println("Refueled "+v.getId()+" with "+ amt);
                    //         }catch(Exception e){
                    //             System.out.println("Refuel error");
                    //         }
                    //     }else if(((Class<?>) v.getClass()) == CargoShip.class){
                    //         try{
                    //             ((CargoShip) v).refuel(amt);
                    //             System.out.println("Refueled "+v.getId()+" with "+amt);
                    //         }catch(Exception e){
                    //             System.out.println("Refuel error");
                    //         }                            
                    //     }
                    //     i++;
                    // }
                    break;
                case 5:
                    fl.maintainAll();
                    break;
                case 6:
                    System.out.println(fl.generateReport());
                    break;
                case 7:
                    System.out.println("Enter filename: ");
                    String fname = s.nextLine().trim();
                    fl.saveToFile(fname);
                    break;
                case 8:
                    System.out.println("Enter filename to load");
                    String fame = s.nextLine().trim();
                    fl.loadFromFile(fame);
                    break;
                case 9:
                    System.out.println("What type to search ");
                    String t = s.nextLine().trim();
                    Class<?> cl = resolveClassByName(t);
                    if (cl==null) {
                        System.out.println("Unknown type");
                    }else{
                        List<Vehicle> fou = fl.searchByType(cl);
                        if (fou.isEmpty()){
                            System.out.println("No vehicle found");
                        }else{
                            for (Vehicle v: fou){v.displayInfo();}
                        }
                    }
                    break;
                case 10:
                    List<Vehicle> duck = fl.getVehiclesNeedingMaintenance();
                    for(Vehicle v :duck){
                        System.out.printf("%s \n", v.getId());
                    }
                    break;
                case 11:
                    System.out.println("Thank you ");
                    String fme = "Fleet.csv"; 
                    fl.saveToFile(fme);
                    s.close();
                    return;
                case 12:
                    runDemo();
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }

    private static Class<?> resolveClassByName(String name){
        switch (name){
            case "Car": return Car.class;
            case "Truck": return Truck.class;
            case "Bus": return Bus.class;
            case "Airplane": return Airplane.class;
            case "CargoShip": return CargoShip.class;
            case "FuelConsumable": return FuelConsumable.class;
            case "PassengerCarrier": return PassengerCarrier.class;
            case "CargoCarrier": return CargoCarrier.class;
            case "Maintainable": return Maintainable.class;
            default: return null;
        }
    }

    //add
    private static void addV(FleetManager fm, Scanner sc){
        System.out.println("Enter vehicle type: ");
        String ty = sc.nextLine().trim();
        try{
            switch (ty){
                case "Car":
                    System.out.println("ID: ");
                    String id = sc.nextLine().trim();
                    System.out.println("Model: ");
                    String m=sc.nextLine().trim();
                    System.out.print("MaxSpeed: "); 
                    double s=Double.parseDouble(sc.nextLine().trim());
                    if (s<0){
                        throw new InvalidOperationException(m);
                    }
                    System.out.print("CurrentMileage: "); 
                    double mil=Double.parseDouble(sc.nextLine().trim());
                    if (mil<0){
                        throw new InvalidOperationException(m);
                    }
                    System.out.print("NumWheels: "); 
                    int w=Integer.parseInt(sc.nextLine().trim());
                    if (w<0){
                        throw new InvalidOperationException(m);
                    }
                    Car c=new Car(id, m, s, mil, w);
                    fm.addVehicle(c);
                    break;
                case "Truck":
                    System.out.print("ID: "); 
                    String id1=sc.nextLine().trim();
                    System.out.print("Model: "); 
                    String m1=sc.nextLine().trim();
                    System.out.print("MaxSpeed: "); 
                    double s1=Double.parseDouble(sc.nextLine().trim());
                    if (s1<0){throw new InvalidOperationException(m1);}
                    System.out.print("CurrentMileage: "); 
                    double mil1=Double.parseDouble(sc.nextLine().trim());
                    if (mil1<0){throw new InvalidOperationException(m1);}
                    System.out.print("NumWheels: "); 
                    int w1=Integer.parseInt(sc.nextLine().trim());
                    if (w1<0){throw new InvalidOperationException(m1);}
                    Truck t=new Truck(id1,m1,s1,mil1,w1);
                    fm.addVehicle(t);
                    break;
                case "Bus":
                    System.out.print("ID: "); 
                    String id2=sc.nextLine().trim();
                    System.out.print("Model: "); 
                    String m2=sc.nextLine().trim();
                    System.out.print("MaxSpeed: "); 
                    double s2=Double.parseDouble(sc.nextLine().trim());
                    if (s2<0){throw new InvalidOperationException(m2);}
                    System.out.print("CurrentMileage: "); 
                    double mil2=Double.parseDouble(sc.nextLine().trim());
                    if (mil2<0){throw new InvalidOperationException(m2);}
                    System.out.print("NumWheels: "); 
                    int w2=Integer.parseInt(sc.nextLine().trim());
                    if (w2<0){throw new InvalidOperationException(m2);}
                    Bus b=new Bus(id2,m2,s2,mil2,w2);
                    fm.addVehicle(b);
                    System.out.println("Bus added.");
                    break;
                case "Airplane":
                    System.out.print("ID: "); 
                    String id3=sc.nextLine().trim();
                    System.out.print("Model: "); 
                    String m3=sc.nextLine().trim();
                    System.out.print("MaxSpeed: "); 
                    double s3=Double.parseDouble(sc.nextLine().trim());
                    if (s3<0){throw new InvalidOperationException(m3);}
                    System.out.print("CurrentMileage: "); 
                    double mil3=Double.parseDouble(sc.nextLine().trim());
                    if (mil3<0){throw new InvalidOperationException(m3);}
                    System.out.print("MaxAltitude: "); 
                    int alt3=Integer.parseInt(sc.nextLine().trim());
                    if (alt3<0){throw new InvalidOperationException(m3);}
                    // Airplane a=new Airplane(id3,m3,s3,mil3,alt3);
                    Airplane a = new Airplane(id3, m3, s3, mil3, alt3);
                    fm.addVehicle(a);
                    break;
                case "CargoShip":
                    System.out.print("ID: "); 
                    String id4=sc.nextLine().trim();
                    System.out.print("Model: "); 
                    String m4=sc.nextLine().trim();
                    System.out.print("MaxSpeed: "); 
                    double s4=Double.parseDouble(sc.nextLine().trim());
                    if (s4<0){throw new InvalidOperationException(m4);}
                    System.out.print("CurrentMileage: "); 
                    double mil4=Double.parseDouble(sc.nextLine().trim());
                    if (mil4<0){throw new InvalidOperationException(m4);}
                    System.out.print("HasSail (true/false): "); 
                    boolean hs4=Boolean.parseBoolean(sc.nextLine().trim());
                    CargoShip sh=new CargoShip(id4, m4, s4, mil4, hs4);
                    fm.addVehicle(sh);
                    break;
                default:
                    System.out.println("Please enter valid type");
            }
        }
        catch (InvalidOperationException e){
            System.out.println("Not valid input");
        }
    }
}

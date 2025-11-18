package assignment.Fleet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Collections;
import assignment.Exceptions.*;
import assignment.Interfaces.*;
import assignment.Vehicles.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FleetManager {
    private List<Vehicle> fleet;

    public FleetManager(){
        fleet = new ArrayList<>();
    }

    public void addVehicle(Vehicle v)throws InvalidOperationException{
        for (int i=0;i<fleet.size();i++){
            if ((fleet.get(i)).getId().equals(v.getId())){
                throw new InvalidOperationException("Id already exists");
            }
        }
        fleet.add(v);
    }

    public void removeVehicle(String id) throws InvalidOperationException{
        for (int i=0;i<fleet.size();i++){
            if ((fleet.get(i)).getId().equals(id)){
                fleet.remove(i);
                return;
            }
        }
        throw new InvalidOperationException("id not found in fleet");
    }

    public void startAllJourneys(double distance)throws InvalidOperationException,InsufficientFuelException{
        for (int i=0;i<fleet.size();i++){
            fleet.get(i).move(distance);
        }
    }

    public double getTotalFuelConsumption(double distance)throws InsufficientFuelException{
        double tfc = 0;int i=0;
        while(i<fleet.size()){
            // FuelConsumable fc = (FuelConsumable)fleet.get(i);
            // tfc += fc.consumeFuel(distance);
            if (fleet.get(i).calculateFuelEfficiency()>0){tfc += distance/fleet.get(i).calculateFuelEfficiency();}
            i++;
        }
        return tfc;
    }

    public void maintainAll(){
        int i=0;
        while(i<fleet.size()){
            Maintainable mb = (Maintainable) fleet.get(i);
            if (mb.needsMaintenance()){
                mb.performMaintenance();
            }
            i++;
        }
    }

    public List<Vehicle> searchByType(Class<?> type){
        int i=0;
        List<Vehicle> searchByTypeAns = new ArrayList<>();
        while(i<fleet.size()){
            if(type.isInstance(fleet.get(i))){
                searchByTypeAns.add(fleet.get(i));
            }
            i++;
        }
        return searchByTypeAns;
    }

    public List<Vehicle> getVehiclesNeedingMaintenance(){
        int i=0;
        List<Vehicle> searchByTypeAns = new ArrayList<>();
        while(i<fleet.size()){
            Maintainable mb = (Maintainable) fleet.get(i);
            if (mb.needsMaintenance()){
                searchByTypeAns.add(fleet.get(i));
            }
            i++;
        }
        return searchByTypeAns;
    }

    public void sortFleetByEfficiency(){
        Collections.sort(fleet);
    }

    public String generateReport(){
        //tv= total vehicle, n= no of..., c=car,b=bus,t=truck,a=airplane,cS=cargoShip
        int tv = fleet.size();
        int nc =0; 
        int nb = 0; 
        int nt=0;
        int na = 0;
        int ncS =0;
        double eff_t = 0;
        double mil_t = 0;
        for(int i=0;i<fleet.size();i++){
            Vehicle v = fleet.get(i);
            if (v.getClass() == Car.class){
                nc++;
            }else if(v.getClass() == Truck.class){
                nt++;
            }else if(v.getClass() == Bus.class){
                nb++;
            }else if(v.getClass() == Airplane.class){
                na++;
            }else if(v.getClass() == CargoShip.class){
                ncS++;
            }
            Maintainable mb = (Maintainable) v;
            eff_t+= v.calculateFuelEfficiency();
            mil_t += v.getCurrentMileage();
            System.out.println("Maintainance status for this vehicle is: "+mb.needsMaintenance());
        }
        double avgeff = eff_t/tv;  
        String Report = "Total no of vehicle are "+tv+" and cars are "+nc+" ,trucks are "+nt+" ,buses are "+nb+" ,airplanes are "+na+" ,Cargo ships are"+ ncS+".Average efficiency is "+avgeff+" with total mileage of "+mil_t+", the maintainance status of each vehicle in fleet was given before.";
        return Report;
    }

    public List<Vehicle> getCopy(){
        return new ArrayList<>(fleet);
    }

    // public void saveToFile(String filename) throws IOException{
    //     PrintWriter duck = new PrintWriter(filename);

    //     int i=0;
    //     while(i<fleet.size()){
    //         if (fleet.get(i).getClass() == Car.class){
    //             Car c = (Car) fleet.get(i);
    //             duck.println("Car, "+c.getId()+","+c.getModel()+","+c.getMaxSpeed()+","+c.getNumWheels()+","+c.getFuelLevel()+","+c.getPassengerCapacity()+","+c.getCurrentPassengers());
    //         } else if(fleet.get(i).getClass() == Truck.class){
    //             Truck t = (Truck) fleet.get(i);
    //              duck.println("Truck,"+t.getId()+","+t.getModel()+","+t.getMaxSpeed()+","+t.getNumWheels()+","+t.getFuelLevel()+","+t.getCargoCapacity()+t.getCurrentCargo());
    //         }else if(fleet.get(i).getClass() == Bus.class){
    //             Bus b = (Bus) fleet.get(i);
    //             duck.println("Bus,"+b.getId()+","+b.getModel()+","+b.getMaxSpeed()+","+b.getNumWheels()+","+b.getFuelLevel()+","+b.getPassengerCapacity()+","+b.getCurrentPassengers());
    //         }else if (fleet.get(i).getClass() == Airplane.class){
    //             Airplane a = (Airplane) fleet.get(i);
    //             duck.println("Airplane,"+a.getId()+","+a.getModel()+","+a.getMaxSpeed()+","+a.getmaxAltitude()+","+a.getFuelLevel()+","+a.getPassengerCapacity()+","+a.getCurrentPassengers());
    //         }else if (fleet.get(i).getClass() == CargoShip.class){
    //             CargoShip cs = (CargoShip) fleet.get(i);
    //             duck.println("CargoShip,"+cs.getId()+","+cs.getModel()+","+cs.getMaxSpeed()+","+cs.getHasSail()+","+cs.getFuelLevel()+","+cs.getCargoCapacity()+","+cs.getCurrentCargo());
    //         }
            
    //         i++;
    //     }
    //     duck.close();
	// }

    public void saveToFile(String filename) {
    try (PrintWriter w = new PrintWriter(new FileWriter(filename))) {
        for (Vehicle v : this.fleet) {
            if (v instanceof Car){
                w.println(v.getClass().getSimpleName()+","+v.getId()+","+v.getModel()+","+v.getMaxSpeed()+","+v.getCurrentMileage()+","+((Car) v).getFuelLevel()+","+((Car) v).getCurrentPassengers()+","+((Car) v).needsMaintenance()+","+((Car) v).getNumWheels());
            }else if(v instanceof Truck){
                w.println(v.getClass().getSimpleName()+","+v.getId()+","+v.getModel()+","+v.getMaxSpeed()+","+v.getCurrentMileage()+","+((Truck) v).getFuelLevel()+","+((Truck) v).getCurrentCargo()+","+((Truck) v).needsMaintenance()+","+((Truck) v).getNumWheels());
            }else if (v instanceof Bus){
                w.println(
                        v.getClass().getSimpleName() + "," +
                        v.getId() + "," +
                        v.getModel() + "," +
                        v.getMaxSpeed() + "," +
                        v.getCurrentMileage() + "," +
                        ((Bus) v).getFuelLevel() + "," +
                        ((Bus) v).getCurrentPassengers() + "," +
                        ((Bus) v).getCurrentCargo() + "," +
                        ((Bus) v).needsMaintenance()+","+
                        ((Bus) v).getNumWheels()
                );
            }else if (v instanceof Airplane){
                w.println(
                        v.getClass().getSimpleName() + "," +
                        v.getId() + "," +
                        v.getModel() + "," +
                        v.getMaxSpeed() + "," +
                        v.getCurrentMileage() + "," +
                        ((Airplane) v).getFuelLevel() + "," +
                        ((Airplane) v).getCurrentPassengers() + "," +
                        ((Airplane) v).getCurrentCargo() + "," +
                        ((Airplane) v).getmaxAltitude() + "," +
                        ((Airplane) v).needsMaintenance()
                );
            } 
            else if (v instanceof CargoShip) {
                w.println(
                        v.getClass().getSimpleName() + "," +
                        v.getId() + "," +
                        v.getModel() + "," +
                        v.getMaxSpeed() + "," +
                        v.getCurrentMileage() + "," +
                        ((CargoShip) v).getFuelLevel() + "," +
                        ((CargoShip) v).getCurrentCargo() + "," +
                        ((CargoShip) v).getHasSail() + "," +
                        ((CargoShip) v).needsMaintenance()
                );
            }
        }
        System.out.println("Saved");
        }catch(IOException e){
        System.err.println("There is error in saving the Fleet.");
        }
    }

    public void loadFromFile(String filename) {
    this.fleet.clear();
    try (BufferedReader r = new BufferedReader(new FileReader(filename))) {
        String l;
        while ((l = r.readLine()) != null) {
            String[] Comps = l.split(",");
            String classType = Comps[0];

            if (Objects.equals(classType, "Car")) {
                String Id1=Comps[1];
                String Model1=Comps[2];
                double MaxSpeed1 = Double.parseDouble(Comps[3]);
                double CMil1 = Double.parseDouble(Comps[4]);
                double Fuel1 = Double.parseDouble(Comps[5]);
                int CPassenger1 = Integer.parseInt(Comps[6]);
                boolean Maintenance1 = Boolean.parseBoolean(Comps[7]);
                int NumWheels1 = Integer.parseInt(Comps[8]);
                this.addVehicle(new Car(Id1,Model1,MaxSpeed1,CMil1,NumWheels1));
            }

            else if (Objects.equals(classType, "Truck")) {
                String Id2 = Comps[1];
                String Model2 = Comps[2];
                double MaxSpeed2 = Double.parseDouble(Comps[3]);
                double CurrentMileage2 = Double.parseDouble(Comps[4]);
                double Fuel2 = Double.parseDouble(Comps[5]);
                double CCargo2 = Double.parseDouble(Comps[6]);
                boolean Maintenance2 = Boolean.parseBoolean(Comps[7]);
                int NumWheels2 = Integer.parseInt(Comps[8]);
                this.addVehicle(new Truck(Id2,Model2,MaxSpeed2,CurrentMileage2,NumWheels2));
            }

            else if (Objects.equals(classType,"Bus")){
                String Id = Comps[1];
                String Model = Comps[2];
                double MaxSpeed = Double.parseDouble(Comps[3]);
                double CurrentMileage = Double.parseDouble(Comps[4]);
                double Fuel = Double.parseDouble(Comps[5]);
                int CPassenger = Integer.parseInt(Comps[6]);
                double CCargo = Double.parseDouble(Comps[7]);
                boolean Maintenance = Boolean.parseBoolean(Comps[8]);
                int NumWheels3 = Integer.parseInt(Comps[9]);
                this.addVehicle(new Bus(Id, Model, MaxSpeed, CurrentMileage,NumWheels3));
            }

            else if (Objects.equals(classType, "Airplane")) {
                String Id = Comps[1];
                String Model = Comps[2];
                double MaxSpeed = Double.parseDouble(Comps[3]);
                double CurrentMileage = Double.parseDouble(Comps[4]);
                double Fuel = Double.parseDouble(Comps[5]);
                int CPassenger = Integer.parseInt(Comps[6]);
                double CCargo = Double.parseDouble(Comps[7]);
                Double MAltitude = Double.parseDouble(Comps[8]); // before maintenance
                boolean Maintenance = Boolean.parseBoolean(Comps[9]);
                this.addVehicle(new Airplane(Id, Model, MaxSpeed, CurrentMileage, MAltitude));
            }

            else if (Objects.equals(classType, "CargoShip")){
                String Id = Comps[1];
                String Model = Comps[2];
                double MaxSpeed = Double.parseDouble(Comps[3]);
                double CurrentMileage = Double.parseDouble(Comps[4]);
                double Fuel = Double.parseDouble(Comps[5]);
                double CCargo = Double.parseDouble(Comps[6]);
                boolean Sail = Boolean.parseBoolean(Comps[7]);
                boolean Maintenance = Boolean.parseBoolean(Comps[8]);
                this.addVehicle(new CargoShip(Id, Model, MaxSpeed, CurrentMileage, Sail));
            }
        }
    } catch (IOException e) {
        System.err.println("There is error when loading Fleet.");
    } catch (InvalidOperationException e) {
        throw new RuntimeException(e);
    }
}




    // public static Vehicle createVehicle(String[] pt) throws InvalidOperationException{
    //     String ty = pt[0];
    //     switch (ty){
    //         //the entry is csv should be like car,id,model,maxSpeed, currentMileage, numWheels
    //         case "Car":
    //             return new Car(pt[1],pt[2],Double.parseDouble(pt[3]),Double.parseDouble(pt[4]),Integer.parseInt(pt[5]));
                
    //         case "Truck":
    //             return new Truck(pt[1],pt[2],Double.parseDouble(pt[3]),Double.parseDouble(pt[4]),Integer.parseInt(pt[5]));
    //         case "Bus":
    //             return new Bus(pt[1],pt[2],Double.parseDouble(pt[3]),Double.parseDouble(pt[4]),Integer.parseInt(pt[5]));
    //         case "Airplane":
    //         //airplane,id,model,maxSpeed,currentMileage,maxaltitude
    //             return new Airplane(pt[1],pt[2],Double.parseDouble(pt[3]),Double.parseDouble(pt[4]),Integer.parseInt(pt[5]));
    //         case "CargoShip":
    //         //CargoShip, id,model,maxspeed,mileage,hasSail
    //             return new CargoShip(pt[1],pt[2],Double.parseDouble(pt[3]),Double.parseDouble(pt[4]),Boolean.parseBoolean(pt[5]));
    //         default:
    //             throw new InvalidOperationException("Unknown vehicle type: "+ty);
    //     }

    // }   

    // private List<Vehicle> in_fleet = new ArrayList<>();
    // public void making(String filename) {
    //     try {
    //         List<String> lines =Files.readAllLines(Paths.get(filename));
    //         int i =0;
    //         while (i<lines.size()){
    //             String line = lines.get(i);
    //             String[] pt = line.split(",");
    //             try {
    //                 Vehicle v = createVehicle(pt);
    //                 in_fleet.add(v);
    //             } catch (InvalidOperationException e) {
    //                 System.out.println("Error creating vehicle: " + e.getMessage());
    //             }
    //             i++;
    //         }
    //     }catch(IOException e){
    //         System.out.println("Error reading file");
    //     }
    // }
}

// public class saveToFile{
//     private List<Vehicle> fleet;

//     //constructor?

// 	public void saveToFile(String filename) throws IOException{
//         PrintWriter duck = new PrintWriter(filename);

//         int i=0;
//         while(i<fleet.size()){
//             if (fleet.get(i).getClass() == Car.class){
//                 Car c = (Car) fleet.get(i);
//                 duck.println("Car, "+c.getId()+","+c.getModel()+","+c.getMaxSpeed()+","+c.getNumWheels()+","+c.getFuelLevel()+","+c.getPassengerCapacity()+","+c.getCurrentPassengers());
//             } else if(fleet.get(i).getClass() == Truck.class){
//                 Truck t = (Truck) fleet.get(i);
//                  duck.println("Truck,"+t.getId()+","+t.getModel()+","+t.getMaxSpeed()+","+t.getNumWheels()+","+t.getFuelLevel()+","+t.getCargoCapacity()+t.getCurrentCargo());
//             }else if(fleet.get(i).getClass() == Bus.class){
//                 Bus b = (Bus) fleet.get(i);
//                 duck.println("Bus,"+b.getId()+","+b.getModel()+","+b.getMaxSpeed()+","+b.getNumWheels()+","+b.getFuelLevel()+","+b.getPassengerCapacity()+","+b.getCurrentPassengers()+","+b.getCargoCapacity()+","+b.getCurrentCargo());
//             }else if (fleet.get(i).getClass() == Airplane.class){
//                 Airplane a = (Airplane) fleet.get(i);
//                 duck.println("Airplane,"+a.getId()+","+a.getModel()+","+a.getMaxSpeed()+","+a.getmaxAltitude()+","+a.getFuelLevel()+","+a.getPassengerCapacity()+","+a.getCurrentPassengers()+","+a.getCargoCapacity()+","+a.getCurrentCargo());
//             }else if (fleet.get(i).getClass() == CargoShip.class){
//                 CargoShip cs = (CargoShip) fleet.get(i);
//                 duck.println("CargoShip,"+cs.getId()+","+cs.getModel()+","+cs.getMaxSpeed()+","+cs.getHasSail()+","+cs.getFuelLevel()+","+cs.getCargoCapacity()+","+cs.getCurrentCargo());
//             }
//             duck.close();
//             i++;
//         }
// 	}
// }

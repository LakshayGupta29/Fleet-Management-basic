package assignment.Fleet;
import assignment.Exceptions.*;
import assignment.Interfaces.*;
import assignment.Vehicles.*;

public class Truck extends LandVehicle implements FuelConsumable,CargoCarrier,Maintainable{
    private double fuelLevel = 0;
    private double cargoCapacity = 5000;
    private double currentCargo;
    private boolean maintenanceNeeded;

    //constructor
    public Truck(String id1,String model1,double maxSpeed1, double currentMileage1, int numWheels1)throws InvalidOperationException{
        super(numWheels1,id1,model1,maxSpeed1,currentMileage1);
    }

    @Override
    public void refuel(double amount) throws InvalidOperationException{
        if (amount<=0){
            throw new InvalidOperationException("Fuel amount to be more than 0");
        }else{fuelLevel += amount;}
    }

    @Override
    public double getFuelLevel(){
        return fuelLevel;
    }

    @Override
    public double consumeFuel(double distance) throws InsufficientFuelException{
        double fuelNeded = distance/calculateFuelEfficiency();
        double a = getFuelLevel()-fuelNeded; 
        if (a<0){
            throw new InsufficientFuelException("Low fuel");
        }else{
            fuelLevel -= fuelNeded;
            return fuelNeded;
        }
    }

    //Implementing maintainance interface class methods
    @Override
    public void scheduleMaintenance(){
        maintenanceNeeded = true;
    }

    @Override
    public boolean needsMaintenance(){
        double k = getCurrentMileage();
        if (k>10000){return true;}
        return false;
    }
    
    @Override
    public void performMaintenance(){
        System.out.println("Maintainance done");
        maintenanceNeeded = false;
    }

    @Override
    public double calculateFuelEfficiency(){
        if (currentCargo>(cargoCapacity/2)){
            return 7.2;
        }else{
            return 8.0;
        }
    }

    @Override
    public void loadCargo(double weight)throws OverloadException{
        if (weight+currentCargo<=cargoCapacity){
            currentCargo += weight;
        }else{
            throw new OverloadException("Cargo capacticy not enough");
        }
    }

    @Override
    public void unloadCargo(double weight) throws InvalidOperationException{
        if (weight<=currentCargo){
            currentCargo-=weight;
        }else{
            throw new InvalidOperationException("Not enough cargo");
        }
    }

    @Override
    public double getCargoCapacity(){
        return cargoCapacity;
    }

    @Override
    public double getCurrentCargo(){
        return currentCargo;
    }

    @Override
    public void move(double distance) throws InvalidOperationException,InsufficientFuelException{
       if (distance<0){throw new InvalidOperationException(getId());}
        else{
            System.out.println("Hauling cargo...");
            consumeFuel(distance);
            upMil(distance);
        } 
    }
}
package assignment.Fleet;
import assignment.Exceptions.*;
import assignment.Interfaces.*;
import assignment.Vehicles.*;

public class CargoShip extends WaterVehicle implements CargoCarrier, Maintainable, FuelConsumable{
    private double cargoCapacity = 50000;
    private double currentCargo;
    private boolean maintenanceNeeded;
    private double fuelLevel;

    //constructor
    public CargoShip(String id1,String model1,double maxSpeed1, double currentMileage1, boolean hasSail)throws InvalidOperationException{
        super(hasSail,id1,model1,maxSpeed1,currentMileage1);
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
            System.out.println("Sailing with Cargo...");
            consumeFuel(distance);
            upMil(distance);
        } 
    }

    @Override
    public void refuel(double amount)throws InvalidOperationException{
        if (getHasSail()){
            System.out.println("No fuel as hasSail is true");
            return;
        }
        if (amount<=0){
            throw new InvalidOperationException("Fuel amount to be more than 0");
        }else{fuelLevel += amount;}
    }

    @Override
    public double getFuelLevel(){
        if(getHasSail()){
            System.out.println("No fuel as hasSail is true");
            return 0;
        }
        return fuelLevel;
    }

    @Override
    public double consumeFuel(double distance)throws InsufficientFuelException{
        if(getHasSail()){
            System.out.println("No fuel as hasSail is true");
            return 0;
        }
        double fuelNeded = distance/calculateFuelEfficiency();
        double a = getFuelLevel()-fuelNeded; 
        if (a<0){
            throw new InsufficientFuelException("Low fuel");
        }else{
            fuelLevel -= fuelNeded;
            return fuelNeded;
        }
    }

    @Override
    public double calculateFuelEfficiency(){
        if(getHasSail()){
            return 0;
        }
        return 4.0;
    }
}

package assignment.Fleet;
import assignment.Exceptions.*;
import assignment.Interfaces.*;
import assignment.Vehicles.*;

public class Airplane extends AirVehicle implements FuelConsumable, PassengerCarrier,CargoCarrier, Maintainable {
    //fuelLevel, passengerCapacity (200), currentPassengers, cargoCapacity
//(10000 kg), currentCargo, maintenanceNeeded.

    private double fuelLevel = 0;
    private int passengerCapacity = 200;
    private int currentPassengers;
    private double cargoCapacity = 10000;
    private double currentCargo;
    private boolean maintenanceNeeded;

    //constructor
    public Airplane(String id1,String model1,double maxSpeed1, double currentMileage1, double maxAltitude)throws InvalidOperationException{
        super(maxAltitude,id1,model1,maxSpeed1,currentMileage1);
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

    //Implementing PassengerCarrier interface class methods
    @Override
    public void boardPassengers(int count)throws OverloadException{
        if (count+currentPassengers<=passengerCapacity){
            currentPassengers+= count;
        }else{
            throw new OverloadException(getId());
        }
    }

    @Override
    public void disembarkPassengers(int count)throws InvalidOperationException{
        if (currentPassengers>=count){
            currentPassengers -= count;
        }else{
            throw new InvalidOperationException(getId());
        }
    }

    @Override
    public int getPassengerCapacity(){
        return passengerCapacity;
    }

    @Override
    public int getCurrentPassengers(){
        return currentPassengers;
    }

    @Override
    public double calculateFuelEfficiency(){
        return 5.0;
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
            System.out.println("Flying at "+getmaxAltitude()+"...");
            consumeFuel(distance);
            upMil(distance);
        } 
    }
}

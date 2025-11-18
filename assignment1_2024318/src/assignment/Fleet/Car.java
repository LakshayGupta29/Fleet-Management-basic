package assignment.Fleet;
import assignment.Exceptions.*;
import assignment.Interfaces.*;
import assignment.Vehicles.*;

public class Car extends LandVehicle implements FuelConsumable, PassengerCarrier, Maintainable{
    private double fuelLevel = 0;
    private int passengerCapacity = 5;
    private int currentPassengers;
    private boolean maintenanceNeeded;
    

    //constructor
    public Car(String id1,String model1,double maxSpeed1, double currentMileage1, int numWheels1)throws InvalidOperationException{
        super(numWheels1,id1,model1,maxSpeed1,currentMileage1);
    }

    //Implementing FuelComsumable interface class methods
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
            this.fuelLevel -= fuelNeded;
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
        return 15.0;
    }

    @Override
    public void move(double distance) throws InvalidOperationException,InsufficientFuelException{
        if (distance<0){throw new InvalidOperationException(getId());}
        else{
            System.out.println("Driving on road...");
            consumeFuel(distance);
            upMil(distance);
        }
    }

    // public void move(double distance){
    //     System.out.println("Driving on road...");
    //     fuelLevel -= distance/calculateFuelEfficiency();
    //     double fuelNeded = distance/calculateFuelEfficiency();
    //     // Vehicle.currentMileage = getCurrentMileage()+distance;
    //     if (fuelNeded>fuelLevel){
    //         upMil(getCurrentMileage()+distance);
    //     }
    //     // what if say distance is 8km and we have enough fuel for 7km, do we move 7km or not?

    // }

    // public double upMil(double distance){
    //     return getCurrentMileage()+distance;
    // }
}

package assignment.Vehicles;
import assignment.Exceptions.InsufficientFuelException;
import assignment.Exceptions.InvalidOperationException;

public abstract class LandVehicle extends Vehicle{
    private int numWheels;

    public LandVehicle(int numWheels1,String id1,String model1,double maxSpeed1, double currentMileage1) throws InvalidOperationException{
        super(id1,model1,maxSpeed1,currentMileage1);
        this.numWheels = numWheels1;
    }        
    @Override 
    public double estimateJourneyTime(double distance){
        double bT = distance/getMaxSpeed();
        return bT*1.1;
    }

    public int getNumWheels(){
        return numWheels;
    }
    public abstract void move(double distance) throws InvalidOperationException,InsufficientFuelException;
    public abstract double calculateFuelEfficiency();
}

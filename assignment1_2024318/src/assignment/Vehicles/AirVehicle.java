package assignment.Vehicles;
import assignment.Exceptions.*;

public abstract class AirVehicle extends Vehicle{
    private double maxAltitude;

    public AirVehicle(double maxAltitude1,String id1,String model1,double maxSpeed1, double currentMileage1)throws InvalidOperationException{
        super(id1,model1,maxSpeed1,currentMileage1);
        this.maxAltitude = maxAltitude1;
    }
    
    @Override 
    public double estimateJourneyTime(double distance){
        double bT = distance/getMaxSpeed();
        return bT*0.95;
    }

    // making a getter to get maxAltitude in Airplane.java
    public double getmaxAltitude(){
        return maxAltitude;
    }
}

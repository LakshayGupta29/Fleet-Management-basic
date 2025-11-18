package assignment.Vehicles;
import assignment.Exceptions.*;

public abstract class WaterVehicle extends Vehicle{
    private boolean hasSail;

    public WaterVehicle(boolean hasSail,String id1,String model1,double maxSpeed1, double currentMileage1)throws InvalidOperationException{
        super(id1,model1,maxSpeed1,currentMileage1);
        this.hasSail = hasSail;
    }
    
    @Override 
    public double estimateJourneyTime(double distance){
        double bT = distance/getMaxSpeed();
        return bT*1.15;
    }

    //a function to acess value of pvt bool hasSail;
    public boolean getHasSail(){
        return hasSail;
    }
}
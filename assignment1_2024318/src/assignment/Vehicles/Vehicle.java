package assignment.Vehicles;
import assignment.Exceptions.InsufficientFuelException;
import assignment.Exceptions.InvalidOperationException;

public abstract class Vehicle implements Comparable<Vehicle>{
    private String id;
    private String model;
    private double maxSpeed;
    private double currentMileage;

    public Vehicle(String id1,String model1,double maxSpeed1, double currentMileage1)throws InvalidOperationException{
        validId(id1);
        this.id = id1;
        this.model = model1;
        this.maxSpeed = maxSpeed1;
        this.currentMileage = currentMileage1;
    }

    private void validId(String id1)throws InvalidOperationException{
        if (id1 == null || id1.isEmpty()){
//            System.out.println("Invalid id");
            throw new InvalidOperationException("Invalid id");
        }
    }

    public abstract void move(double distance) throws InvalidOperationException,InsufficientFuelException;
    public abstract double calculateFuelEfficiency();
    public abstract double estimateJourneyTime(double distance);

    public void displayInfo(){
        System.out.printf("The String id is %s and model is %s with its maxSpeed equal to %.1f and the current mileage is %.1f%n", id, model, maxSpeed, currentMileage);
    }

    public double getCurrentMileage(){
        return currentMileage;
    }

    //making one setter to access pvt currentMileage, as it is pvt so it can not be accessed in other package of fleet and cause error in class.java
    protected void upMil(double distance){
        this.currentMileage += distance;
    }

    public String getId(){
        return id;
    }

    public double getMaxSpeed(){
        return maxSpeed;
    }

    public String getModel(){
        return model;
    }

    //
    @Override
    public int compareTo(Vehicle oth){
        double hehe = this.calculateFuelEfficiency()-oth.calculateFuelEfficiency();
        if (hehe<0){
            return -1;
        }else if (hehe>0){
            return 1;
        }else{
            return 0;
        }
    }
}



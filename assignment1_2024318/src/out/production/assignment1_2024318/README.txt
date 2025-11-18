My code demonstrates inheritance in following ways as Vehicle class is the topmost parent class then LandVehicle, WaterVehicle, AirVehicle inherits it.

My code demonstrates polymorphism in following ways in many ways, such as add function, move and many ways.

My code demonstrates abstract class in following ways as in the vehicle class some abstract methods were defined and then they were overridden over time in different concrete classes.

My code demonstrates interfaces in following ways as concrete classes implements all the interfaces.



How to compile 
cd /d "D:\University\SEM3\AP\assignment\assignment1_2024318\src" && javac assignment\Exceptions\*.java assignment\Interfaces\*.java assignment\Vehicles\*.java assignment\Fleet\*.java assignment\main\*.java && java assignment.main.main

In my computer, the assignment is saved at D:\University\SEM3\AP\assignment, in anyone else computer, the address need to be changed accordingly, to test persistance, there are features availble in the CLI loop at option 7 and 8, if someone closes the files unexpectedly also then the file is automaticaly saved to a file name "fleet.csv"



It is very easy to use the CLI, on running the program the CLI appears as follows:

Program starts
Menu
1. Add Vehicle
2. Remove Vehicle
3. Start Journey
4. Refuel All
5. Maintain All
6. Generate Report
7. Save Fleet to File
8. Load Fleet from File
9. Search by Type
10. List Maintenance Needs
11. Exit
12. Run Demo
Enter your choice:

To add a vehicle, 1 should be chosen, to remove, 2 should be chosen, to start journey, 3 should be chosen, to refuel all vehicle, 4 should be chosen, and to maintain all,5 should be chosen, to generate report, 6 should be chosen, to save fleet to file, 7 should be chosen, to load from a given csv file, 8 should be chosen, to search vehicle by type, 9 should be chosen, to check which vehicle needs maintainance, 10 should be chosen, to run demo, 12 should be chosen, to exit, 11 should be chosen.


To run the demo, on the CLI select 12, it will run the demo and store the sample data in a CSV named demo_fleet.csv, it will also simulate a journey and generate report.


Some other testcases can be:
1) Adding a Car and a Truck, and viewing report.

Input and Output Walkthrough:

Menu
1. Add Vehicle
2. Remove Vehicle
3. Start Journey
4. Refuel All
5. Maintain All
6. Generate Report
7. Save Fleet to File
8. Load Fleet from File
9. Search by Type
10. List Maintenance Needs
11. Exit
12. Run Demo
Enter your choice: 1
Enter vehicle type:
Car
ID:
45
Model:
45
MaxSpeed: 45
CurrentMileage: 45
NumWheels: 45
Menu
1. Add Vehicle
2. Remove Vehicle
3. Start Journey
4. Refuel All
5. Maintain All
6. Generate Report
7. Save Fleet to File
8. Load Fleet from File
9. Search by Type
10. List Maintenance Needs
11. Exit
12. Run Demo
Enter your choice: 1
Enter vehicle type:
Truck
ID: 52
Model: 52
MaxSpeed: 52
CurrentMileage: 52
NumWheels: 52
Menu
1. Add Vehicle
2. Remove Vehicle
3. Start Journey
4. Refuel All
5. Maintain All
6. Generate Report
7. Save Fleet to File
8. Load Fleet from File
9. Search by Type
10. List Maintenance Needs
11. Exit
12. Run Demo
Enter your choice: 6
Maintainance status for this vehicle is: false
Maintainance status for this vehicle is: false
Total no of vehicle are 2 and cars are 1 ,trucks are 1 ,buses are 0 ,airplanes are 0 ,Cargo ships are0.Average efficiency is 11.5 with total mileage of 97.0, the maintainance status of each vehicle in fleet was given before.


2) Searching Truck by it's type after adding running previous test case

Input and Output Walkthrough:

Menu
1. Add Vehicle
2. Remove Vehicle
3. Start Journey
4. Refuel All
5. Maintain All
6. Generate Report
7. Save Fleet to File
8. Load Fleet from File
9. Search by Type
10. List Maintenance Needs
11. Exit
12. Run Demo
Enter your choice: 9
What type to search
Truck
The String id is 52 and model is 52 with its maxSpeed equal to 52.0 and the current mileage is 52.0.

THANK YOU FOR READING

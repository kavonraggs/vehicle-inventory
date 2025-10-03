package com.pluralsight;

import java.util.Scanner;

public class VehicleInventory {
    int i;
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[20];

        vehicles[0] = new Vehicle(101121, "Ford Explorer", "Red", 45000, 13500);
        vehicles[1] = new Vehicle(101122, "Toyota Camry", "Blue", 60000, 11000);
        vehicles[2] = new Vehicle(101123, "Chevrolet Malibu", "Black", 50000, 9700);
        vehicles[3] = new Vehicle(101124, "Honda Civic", "White", 70000, 7500);
        vehicles[4] = new Vehicle(101125, "Subaru Outback", "Green", 55000, 14500);
        vehicles[5] = new Vehicle(101126, "Jeep Wrangler", "Yellow", 30000, 16000);

        System.out.println("Select a menu option:");
        System.out.println(" 1 - List all vehicles");
        System.out.println(" 2 - Search by make/model");
        System.out.println(" 3 - Search by price range");
        System.out.println(" 4 - Search by color");
        System.out.println(" 5 - Add a vehicle");
        System.out.println(" 6 - Quit");
        System.out.print(" Enter your command: ");

        int command = scanner.nextInt();
    }

    public void listVehicles(Vehicle[] vehicles) {
        for (i = 0; i < vehicles.length; i++){
            if (vehicles[i] != null) {
                System.out.println(vehicles[i]);
            }
        }
    }

    public void searchByMake(Scanner scanner, Vehicle[] vehicles){
        System.out.print("Enter make/model: ");
        String searchTerm = scanner.nextLine();
        boolean makeFound = false;

        for (i = 0; i < vehicles.length; i++) {
            if (vehicles[i].getMakeModel().equalsIgnoreCase(searchTerm)) {
                System.out.println(vehicles[i]);
                makeFound = true;
            }
        }
        if (!makeFound) {
            System.out.println("No matches found");
        }
    }

    public void searchPrice(Scanner scanner, Vehicle[] vehicles){
        System.out.print("Minimum Price: ");
        double minimumPrice = scanner.nextDouble();

        System.out.print("Maximum Price: ");
        double maximumPrice = scanner.nextDouble();

        scanner.nextLine();
        boolean priceFound = false;

        for (i = 0; i < vehicles.length; i++) {
            if ((vehicles[i].getPrice() >= minimumPrice && vehicles[i].getPrice() <= maximumPrice)) {
                System.out.println(vehicles[i]);
                priceFound = true;
            }
        }
        if (!priceFound) {
            System.out.println("No matches found");
        }
    }
    public void searchByColor(Scanner scanner, Vehicle[] vehicles){
        System.out.print("Enter color: ");
        String searchTerm = scanner.nextLine();
        boolean colorFound = false;

        for (i = 0; i < vehicles.length; i++) {
            if (vehicles[i].getColor().equalsIgnoreCase(searchTerm)) {
                System.out.println(vehicles[i]);
                colorFound = true;
            }
        }
        if (!colorFound) {
            System.out.println("No matches found");
        }
    }

    public void addVehicle(Scanner scanner, Vehicle[] vehicles){
        System.out.println("Enter Vehicle ID: ");
        int vehicleId = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter Make/Model: ");
        String makeModel = scanner.nextLine();

        System.out.println("Enter Color: ");
        String color = scanner.nextLine();

        System.out.println("Enter Odometer Reading: ");
        int odometerReading = scanner.nextInt();

        System.out.println("Enter Price: ");
        double price = scanner.nextDouble();

        vehicles[vehicles.length - 1] = new Vehicle(vehicleId, makeModel, color, odometerReading, price);
    }

}

import model.Car;
import model.Customer;
import service.CarService;
import service.CustomerService;
import service.RentalService;
import utility.Validation;

import java.util.Scanner;

import static service.CustomerService.findCustomer;

public class IO {
    private static Scanner scanner = new Scanner(System.in);

    private static void addRegularCar(){
        System.out.println("Enter car id: ");
        int id = scanner.nextInt();
        System.out.println("Enter brand: ");
        String brand = scanner.next();
        System.out.println("Enter model: ");
        String model = scanner.next();
        System.out.println("Enter year: ");
        int year = scanner.nextInt();
        System.out.println("Enter rental price per day: ");
        double pricePerDay = scanner.nextDouble();

        int result = CarService.addRegularCar(id, brand, model, year, pricePerDay);
        if (result == 1)
            System.out.println("Car added successfully with id: " + id);
        else if (result == -1)
            System.out.println("Fleet reached to maximum number of cars");
        else
            System.out.println("Car id already exist");

    }

    private static void addLuxuryCar(){
        System.out.println("Enter car id: ");
        int id = scanner.nextInt();
        System.out.println("Enter brand: ");
        String brand = scanner.next();
        System.out.println("Enter model: ");
        String model = scanner.next();
        System.out.println("Enter year: ");
        int year = scanner.nextInt();
        System.out.println("Enter rental price per day: ");
        double pricePerDay = scanner.nextDouble();
        System.out.println("Enter insurance fee: ");
        double insuranceFee = scanner.nextDouble();

        int result = CarService.addLuxuryCar(id, brand, model, year, pricePerDay, insuranceFee);
        if (result == 1)
            System.out.println("Luxury car added successfully with id: " + id);
        else if (result == -1)
            System.out.println("Fleet reached to maximum number of cars");
        else
            System.out.println("Car id already exist");

    }

    private static void addCustomer(){
        System.out.println("Enter customer id: ");
        int id = scanner.nextInt();
        System.out.println("Enter name: ");
        String name = scanner.next();
        System.out.println("Enter phone number: ");
        String phone = scanner.next();

        int result = CustomerService.addCustomer(id, name, phone);
        if (result == 1)
            System.out.println("Customer added successfully with id: " + id);
        else if (result == -1)
            System.out.println("You are reached to maximum number of customer");
        else
            System.out.println("Customer id already exist");
    }

    private static void displayAllCars(){
        if(CarService.isEmpty()) {
            System.out.println("No car added!");
            return;
        }
        Car[] cars = CarService.getCars();
        for(var car : cars) {
            if (car != null) {
                System.out.println(car);
                System.out.println("-------------------------------------------------------");
            }
        }
    }

    private static void displayAvailableCars() {
        Car[] availableCars = CarService.getAvailableCar();
        if (availableCars[0] == null){
            System.out.println("There is no available cars found! ");
            return;
        }
        for (var car : availableCars)
            if( car != null)
                System.out.println(car);
        System.out.println("Total count of cars is: " + Car.getCount());
    }

    private static void rentCar(){
        System.out.println("Enter customer id: ");
        int customerId = scanner.nextInt();
        if(findCustomer(customerId) == null){
            System.out.println("Customer not found! ");
            return;
        }
        else if (findCustomer(customerId).getRentedCarId() != -1) {
            System.out.println("Customer already holding car. ");
            return;
        }

        System.out.println("Enter car id: ");
        int carId = scanner.nextInt();
        if(CarService.findCarById(carId) == null){
            System.out.println("Car not found! ");
            return;
        }
        else if (! CarService.findCarById(carId).isAvailable()) {
            System.out.println("Car not available right now! ");
            return;
        }

        System.out.println("Enter number of days: ");
        int days = scanner.nextInt();
        if (days < CarService.minimumRentalDays(carId)){
            System.out.println("Number of days is less than minimum number of rental days. ");
            return;
        }

        double cost = CarService.calculateCost(carId,days);
        CarService.markCarUnavailable(carId);
        RentalService.recordRentedCar(customerId, carId, days, cost);

        System.out.println
                (RentalService.receipt(customerId,carId,cost));
    }

    private static void returnCar(){
        System.out.println("Enter customer id: ");
        int customerId = scanner.nextInt();
        Customer customer = findCustomer(customerId);

        if(customer == null) {
            System.out.println("Customer not found! ");
            return;
        }
        else if(customer.getRentedCarId() == -1){
            System.out.println("This customer doesn't have a car.");
            return;
        }

        System.out.println
                ("The " +
                RentalService.returnedCar(customerId, customer.getRentedCarId())
                + " car returned successfully");
    }

    private static void searchCarById(){
        System.out.println("Enter car id: ");
        int carId = scanner.nextInt();
        Car car = CarService.findCarById(carId);
        if(car == null)
            System.out.println("Car not found! ");
        else
            System.out.println(car);
    }

    private static void searchCarByBrand(){
        System.out.println("Enter brand name: ");
        String brand = scanner.next();
        Car car = CarService.findCarByBrand(brand);
        if(car == null)
            System.out.println("Car not found! ");
        else
            System.out.println(car);
    }

    private static void displayAllCustomer(){
        if(CustomerService.isEmpty()) {
            System.out.println("No customers are added!");
            return;
        }

        Customer[] customers = CustomerService.getCustomers();

        for (var customer : customers) {
            if(customer != null) {
                System.out.println(customer);

                if (customer.getRentedCarId() == -1) {
                    System.out.println("Current Car: None");
                }
                else {
                    Car car = CarService.findCarById(customer.getRentedCarId());
                    System.out.println("Current Car: "
                            + car.getBrand());
                }
                System.out.println("-------------------------------------------------------");
            }
        }
    }

    private static void displayMenu(){
        System.out.println("""
                ========================================
                         SPEEDWAY RENTALS SYSTEM
                ========================================
                1. Add Regular Car
                2. Add Luxury Car
                3. Add Customer
                4. Display All Cars
                5. Display Available Cars
                6. Rent a Car
                7. Return a Car
                8. Search Car by ID
                9. Search Car by Brand
                10. Display All Customers
                0. Exit
                ========================================
                Enter your choice:
                """);
    }

    public static void menuChoice(){
        boolean exit = false;

        while (!exit) {
            displayMenu();

            int choice = scanner.nextInt();

            while (!Validation.validateMenueChoice(choice)){
                System.out.println("Enter a valid menu choice: ");
                choice = scanner.nextInt();
            }

            switch (choice){
                case 1 -> addRegularCar();
                case 2 -> addLuxuryCar();
                case 3 -> addCustomer();
                case 4 -> displayAllCars();
                case 5 -> displayAvailableCars();
                case 6 -> rentCar();
                case 7 -> returnCar();
                case 8 -> searchCarById();
                case 9 -> searchCarByBrand();
                case 10 -> displayAllCustomer();
                default -> exit = true;
            }
        }

        System.out.println(RentalService.finalSummary());

        System.out.println("Do you want to display menu again? Y/N");
        char again = scanner.next().charAt(0);

        while(!Validation.validateRepeatMenu(again)){
            System.out.println("Enter a valid option (Y/N)");
            again = scanner.next().charAt(0);
        }
        if(Character.toLowerCase(again) == 'y')
            menuChoice();
        else
            System.out.println("Thank You");
    }

}

package service;

import model.Car;
import model.Customer;

import static service.CustomerService.findCustomer;

public class RentalService {
    private static int numberOfRentedCar = 0;
    private static double totalIncome = 0;

    public static void recordRentedCar(int customerId, int rentedCarId, int rentedDays, double cost){
        Customer customer = findCustomer(customerId);
        customer.setRentedCarId(rentedCarId);
        customer.setRentedDays(rentedDays);
        customer.setTotalPaid(cost);

        numberOfRentedCar++;
        totalIncome += cost;
    }

    public static String returnedCar(int customerId, int rentedCarId){
        Customer customer = findCustomer(customerId);
        Car car = CarService.findCarById(rentedCarId);
        customer.setRentedCarId(-1);
        car.setAvailable(true);
        return car.getBrand();
    }

    public static String receipt(int customerId, int rentedCarId, double cost){
        Customer customer = findCustomer(customerId);
        Car car = CarService.findCarById(rentedCarId);

        return "Customer name: " + customer.getName() + ", Car brand: "
                + car.getBrand() + ", Car model: " + car.getModel()
                + ", Number od renal days: " + customer.getRentedDays()
                + ", Car cost: " + cost + ", Total paid till now: "
                + customer.getTotalPaid();
    }

    public static String finalSummary(){
        return "Total number of customers: " + Customer.getCount()
                + ", Total number of cars: " + Car.getCount()
                + ", Total number of rented car: " + numberOfRentedCar
                + ", Total money income: " + totalIncome;
    }
}

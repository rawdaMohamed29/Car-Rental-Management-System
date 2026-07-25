package service;

import model.Car;
import model.LuxuryCar;
import utility.Constants;

public class CarService {
    private static Car[] cars = new Car[Constants.MAX_NUMBER_OF_CARS];
    private static final int size = cars.length - 1;
    private static int index = 0;
    public static Car[] getCars() {return cars;}

    public static boolean isEmpty(){return index == 0;}

    public static Car findCarById(int carId) {
        for (var car : cars) {
            if (car != null && car.getId() == carId)
                return car;
        }
        return null;
    }
    public static Car findCarByBrand(String carBrand) {
        for (var car : cars) {
            if (car != null && car.getBrand().equals(carBrand))
                return car;
        }
        return null;
    }

    public static int addRegularCar(int carId, String brand, String model, int year, double pricePerDay){
        if (index > size)
            return -1;

        for(var car : cars)
            if(findCarById(carId) != null)
                return -2;

        cars[index++] = new Car(carId, brand, model, year, pricePerDay);
        return 1;
    }

    public static int addLuxuryCar(int carId, String brand, String model, int year, double pricePerDay, double insuranceFee){
        if (index > size)
            return -1;

        for(var car : cars)
            if(findCarById(carId) != null)
                return -2;

        cars[index++] = new LuxuryCar(carId, brand, model, year, pricePerDay, insuranceFee);
        return 1;
    }

    public static int minimumRentalDays(int carId){
        return (findCarById(carId).getMinimumRentalDays());
    }

    public static double calculateCost(int carId, int days){
        return (findCarById(carId).calculateRentalCost(days));
    }

    public static void markCarUnavailable(int carId){
        Car car = findCarById(carId);
        car.setAvailable(false);
    }

    public static Car[]getAvailableCar() {
        Car[] available = new Car[cars.length];
        int i = 0;
        for (var car : cars) {
            if (car != null && car.isAvailable())
                available[i++] = car;
        }
        return available;
    }
}

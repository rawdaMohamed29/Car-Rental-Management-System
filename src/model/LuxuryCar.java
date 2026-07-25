package model;

public class LuxuryCar extends Car {
    private double insuranceFee;
    private static final int MIN_RENTAL_DAYS = 3;

    public LuxuryCar(int id, String brand, String model, int year, double pricePerDay, double insuranceFee) {
        super(id, brand, model, year, pricePerDay);
        this.insuranceFee = insuranceFee;
    }

    public void setInsuranceFee(double insuranceFee) {this.insuranceFee = insuranceFee;}
    public double getInsuranceFee() {return insuranceFee;}

    @Override
    public int getMinimumRentalDays() {
        return MIN_RENTAL_DAYS;
    }

    @Override
    public double calculateRentalCost(int days) {
        return (getPricePerDay() * days + insuranceFee)
                * (1 + Car.getTaxRate());
    }

    @Override
    public String toString(){
        return super.toString()
                + ", Insurance Fee: " + insuranceFee;
    }
}

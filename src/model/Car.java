package model;

public class Car {
    private final int id;
    private final String brand;
    private final String model;
    private final int year;
    private double pricePerDay;
    private boolean available;

    private static int count;
    private static final double TAX_RATE = 0.14;

    public Car(int id, String brand, String model, int year, double pricePerDay) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.pricePerDay = pricePerDay;
        this.available = true;
        count++;
    }

    public void setPricePerDay(double pricePerDay) {this.pricePerDay = pricePerDay;}
    public void setAvailable(boolean available) {this.available = available;}

    public int getId() {return id;}
    public String getBrand() {return brand;}
    public String getModel() {return model;}
    public int getYear() {return year;}
    public double getPricePerDay() {return pricePerDay;}
    public boolean isAvailable() {return available;}
    public static int getCount() {return count;}
    public static double getTaxRate(){return TAX_RATE;}

    public int getMinimumRentalDays() {return 1;}
    public double calculateRentalCost(int days) {
        return pricePerDay * days * (1 + TAX_RATE);
    }
    @Override
    public String toString(){
        return "ID: " + id + ", Brand: " + brand + ", Model: " + model +
                ", Year: " + year + ", Price per day: " + pricePerDay +
                ", Availability: " + available ;
    }
}

package model;

public class Customer {
    private final int id;
    private final String name;
    private String phone;

    private int rentedCarId;
    private int rentedDays;
    private double totalPaid;

    private static int count;

    public Customer(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;

        this.rentedCarId = -1;
        this.rentedDays = 0;
        this.totalPaid = 0;

        count++;
    }

    public void setRentedCarId(int rentedCarId) {this.rentedCarId = rentedCarId;}
    public void setRentedDays(int rentedDays) {this.rentedDays = rentedDays;}
    public void setPhone(String phone) {this.phone = phone;}
    public void setTotalPaid(double totalPaid) {this.totalPaid += totalPaid;}

    public int getId() {return id;}
    public String getName() {return name;}
    public String getPhone() {return phone;}
    public int getRentedCarId() {return rentedCarId;}
    public int getRentedDays() {return rentedDays;}
    public double getTotalPaid() {return totalPaid;}
    public static int getCount() {return count;}

    @Override
    public String toString(){
        return "Customer name: " + name + ", Id: " + id
                + ", Phone: " + phone + ", Total paid: " + totalPaid;
    }
}

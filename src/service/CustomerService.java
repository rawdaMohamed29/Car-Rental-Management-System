package service;

import model.Car;
import model.Customer;
import utility.Constants;

public class CustomerService {
    private static Customer[] customers = new Customer[Constants.MAX_NUMBER_OF_CUSTOMERS];
    private static final int size = customers.length - 1;
    private static int index = 0;
    public static Customer[] getCustomers() {return customers;}
    public static boolean isEmpty(){return index == 0;}

    public static Customer findCustomer(int id) {
        for (var customer : customers) {
            if (customer != null && customer.getId() == id)
                return customer;
        }
        return null;
    }

    public static int addCustomer(int id, String name, String phone){
        if (index > size)
            return -1;

        for(var customer : customers)
            if(findCustomer(id) != null)
                return -2;

        customers[index++] = new Customer(id,name, phone);
        return 1;
    }


}

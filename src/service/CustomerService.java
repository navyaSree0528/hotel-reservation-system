package service;

import model.Customer;
import java.util.HashMap;
import java.util.Map;

public class CustomerService {

    private Map<String, Customer> customers = new HashMap<>();

    public void addCustomer(String firstName, String lastName, String email) {
        if (!customers.containsKey(email)) {
            customers.put(email, new Customer(firstName, lastName, email));
        }
    }

    public Customer getCustomer(String email) {
        return customers.get(email);
    }
}

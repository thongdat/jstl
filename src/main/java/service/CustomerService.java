package service;

import model.Customer;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CustomerService implements ICustomerService {
    private static final List<Customer> customers = new ArrayList<>();
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    static {
        customers.add(new Customer(
                "Mai Văn Hoàn",
                LocalDate.parse("20/08/1983", formatter),
                "Hà Nội",
                "images/OIP (2).jpg"
        ));
        customers.add(new Customer(
                "Nguyễn Văn Nam",
                LocalDate.parse("21/08/1983", formatter),
                "Nam Định",
                "images/OIP (2).jpg"
        ));
        customers.add(new Customer(
                "Nguyễn Thái Hòa",
                LocalDate.parse("21/08/1983", formatter),
                "Nam Định",
                "images/OIP (2).jpg"
        ));
        customers.add(new Customer(
                "Trần Đăng Khoa",
                LocalDate.parse("22/08/1983", formatter),
                "Hà Tây",
                "images/OIP (2).jpg"
        ));
    }

    @Override
    public List<Customer> findAll() {
        return customers;
    }
}



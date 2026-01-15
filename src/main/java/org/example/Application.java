package org.example;

import org.example.entities.Customer;
import org.example.entities.Order;
import org.example.entities.Product;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Application {

    public static void main(String[] args) {
        List<Product> productList = new ArrayList();
        productList.add(new Product(1L, "Il Nome della Rosa", "Book", (double)65.0F));
        productList.add(new Product(2L, "Il Codice Da Vinci", "Book", (double)70.0F));
        productList.add(new Product(3L, "Il Silmarillion", "Book", (double)80.0F));
        productList.add(new Product(4L, "Harry Potter e la Pietra Filosofale", "Book", (double)75.0F));
        productList.add(new Product(5L, "Il Signore degli Anelli", "Book", (double)120.0F));
        productList.add(new Product(6L, "La Ragazza con il Tatuaggio del Drago", "Book", (double)90.0F));
        productList.add(new Product(7L, "Il Gioco delle Ombre", "Book", (double)85.0F));
        productList.add(new Product(8L, "La Storia Infinita", "Book", (double)100.0F));
        productList.add(new Product(9L, "Il Pendolo di Foucault", "Book", (double)110.0F));
        productList.add(new Product(10L, "La Città & La Città", "Book", (double)125.0F));
        List<Customer> customerlist = new ArrayList();
        Customer c1 = new Customer(9L, "Peppe Sbrescia", 7);
        Customer c2 = new Customer(2L, "Checco Lecco", 5);
        Customer c3 = new Customer(4L, "Ugo Ugolino", 2);
        Customer c4 = new Customer(7L, "Giovanni Battilapesca", 8);
        Customer c5 = new Customer(1L, "Gino Lecchino", 3);
        Customer c6 = new Customer(2L, "Gustavo La Mazza", 9);
        customerlist.add(c1);
        customerlist.add(c2);
        customerlist.add(c3);
        customerlist.add(c4);
        customerlist.add(c5);
        customerlist.add(c6);
        List<Order> orderList = new ArrayList<>();

        orderList.add(new Order(1L, "delivered", LocalDate.now(), LocalDate.now().plusDays(3), List.of(productList.get(2)), c1));
        orderList.add(new Order(2L, "delivered", LocalDate.now(), LocalDate.now().plusDays(3), List.of(productList.get(3)), c2));
        orderList.add(new Order(3L, "delivered", LocalDate.now(), LocalDate.now().plusDays(3), List.of(productList.get(1)), c3));
        orderList.add(new Order(4L, "delivered", LocalDate.now(), LocalDate.now().plusDays(3), List.of(productList.get(4)), c4));
        orderList.add(new Order(5L, "delivered", LocalDate.now(), LocalDate.now().plusDays(3), List.of(productList.get(5)), c5));
        orderList.add(new Order(6L, "delivered", LocalDate.now(), LocalDate.now().plusDays(3), List.of(productList.get(6)), c6));


        List<Product> bookinEMammt = productList.stream()
                .filter(p -> p.getCategory().equals("Book"))
                .filter(p -> p.getPrice() >= 100.0)
                .toList();

        System.out.println(bookinEMammt);



        //EXE1
        Map<Customer, List<Order>> UserOrder = orderList.stream().collect(Collectors.groupingBy(customer -> customer.getCustomer()));
        System.out.println(UserOrder);
    }
}

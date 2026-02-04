package opgave03;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        Product product1 = new Product(1, "Støvle", 400.00);
        Product product2 = new Product(2, "Kondisko", 300.00);
        Product product3 = new Product(3, "Gummistøvle", 200.00);
        Product product4 = new Product(4, "Sandal", 150.00);
        Product product5 = new Product(5, "Lædersko", 500.00);
        Customer customer1 = new Customer("Hans", LocalDate.of(1989, 11, 3));
        Customer customer2 = new Customer("Henriette", LocalDate.of(2001, 4, 6));

        Order order1 = new Order(101);
        order1.createOrderLine(1, product1);
        order1.createOrderLine(2, product2);
        customer1.addOrder(order1);

        Order order2 = new Order(102);
        order2.createOrderLine(1, product3);
        order2.createOrderLine(1, product4);
        customer1.addOrder(order2);

        Order order3 = new Order(201);
        order3.createOrderLine(1, product1);
        order3.createOrderLine(1, product5);
        customer2.addOrder(order3);

        Order order4 = new Order(202);
        order4.createOrderLine(3, product2);
        order4.createOrderLine(1, product4);
        customer2.addOrder(order4);

        Order order5 = new Order(203);
        order5.createOrderLine(1, product3);
        order5.createOrderLine(1, product5);
        customer2.addOrder(order5);

        Order order6 = new Order(204);
        order6.createOrderLine(2, product1);
        order6.createOrderLine(2, product2);
        customer2.addOrder(order6);

        System.out.println("Kunde " + customer1.getName());
        System.out.println("Antal ordrer: " + customer1.getOrders().size());
        System.out.println("Samlet køb før rabat: " + customer1.totalBuy() + "kr");

        AgeDiscount hansRabat = new AgeDiscount(customer1.getBirthday().getYear());
        order1.setDiscount(hansRabat);

        System.out.println("Pris for Hans' ordre efter alder rabat: " + order1.getTotalPrice() + "kr");

        System.out.println("Kunde: " + customer2.getName());
        System.out.println("Samlet køb: " + customer2.totalBuy() + "kr");
    }
}

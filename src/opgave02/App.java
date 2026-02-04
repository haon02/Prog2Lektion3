package opgave02;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        Customer[] customers = {
                new Customer("Anders", "And", 30),
                new Customer("Mickey", "Mouse", 40),
                new Customer("Anders", "And", 10),
                new Customer("Minnie", "Mouse", 20)
        };
        Customer last = lastCustomer(customers);
        if (last != null) {
            System.out.println("Den sidste kunde i listen er: " + last.getForNavn() + " " + last.getEfterNavn() + ", alder: " + last.getAlder());
        }

    }

    public static Customer lastCustomer(Customer[] customers) {
        if (customers == null || customers.length == 0) {
            return null;
        }

        Customer last = customers[0];
        for (int i = 1; i < customers.length; i++) {
            if (customers[i].compareTo(last) > 0) {
                last = customers[i];
            }

        }
        return last;

    }

    public static Customer[] afterCustomer(Customer[] customers, Customer customer) {
        int count = 0;
        for (Customer c : customers) {
            if (c.compareTo(customer) > 0) {
                count++;
            }
        }

        Customer[] result = new Customer[count];
        int index = 0;
        for (Customer c : customers) {
            if (c.compareTo(customer) > 0) {
                result[index] = c;
                index++;
            }
        }

        return result;
    }
}

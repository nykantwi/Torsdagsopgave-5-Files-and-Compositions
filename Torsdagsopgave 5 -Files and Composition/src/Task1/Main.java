package Task1;
import java.util.ArrayList;


public class Main {

    public static void main(String[] args) {
        ArrayList<String> customers = new ArrayList<>();
        customers.add("Kim Bøetggar");
        customers.add("Edgar");
        printCustomers(customers);
    }

    public static void printCustomers(ArrayList<String> customers) {
        for (String c : customers) {
            System.out.println(c);
        }
    }
}

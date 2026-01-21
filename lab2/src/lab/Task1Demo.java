package lab;

import java.util.HashMap;
import java.util.Map;

public class Task1Demo {
    public static void main(String[] args) {
        Map<Book, String> map = new HashMap<>();
        Book book1 = new Book("Moby Dick", "Herman Melville");
        map.put(book1, "A-101");

        Book book2 = new Book("Moby Dick", "Herman Melville");

        String location = map.get(book2);
        System.out.println("Lookup with book2 -> " + location);

    }
}

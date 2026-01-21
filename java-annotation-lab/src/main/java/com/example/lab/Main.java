package com.example.lab;

public class Main {
    public static void main(String[] args) throws Exception {

        // CourseInfo değerlerini yazdır
        System.out.println("=== Course Info ===");
        CourseInfoPrinter.printCourseInfo();

        System.out.println("\n=== Validation Tests ===");

        // Geçerli öğrenci (hata fırlatmaz)
        Student s1 = new Student("Ali", "ali@example.com");
        Validator.validate(s1);
        System.out.println("s1 validation OK");

        // Geçersiz öğrenci (name boş, hata fırlatacak)
        Student s2 = new Student("", "test@example.com");
        Validator.validate(s2);   // burada IllegalArgumentException bekliyoruz

        System.out.println("Bu satıra gelmemesi lazım, çünkü exception fırlatılacak.");
    }
}

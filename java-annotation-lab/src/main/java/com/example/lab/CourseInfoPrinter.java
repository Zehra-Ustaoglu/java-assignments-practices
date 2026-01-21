package com.example.lab;

public class CourseInfoPrinter {

    public static void printCourseInfo() {
        Class<JavaCourse> clazz = JavaCourse.class;

        if (clazz.isAnnotationPresent(CourseInfo.class)) {

            CourseInfo courseInfo = clazz.getAnnotation(CourseInfo.class);

            // 3) Değerleri alıp yazdır
            System.out.println("Course Name: " + courseInfo.name());
            System.out.println("Instructor: " + courseInfo.instructor());
            System.out.println("Credits: " + courseInfo.credits());
        } else {
            System.out.println("JavaCourse sınıfında @CourseInfo anotasyonu yok!");
        }
    }
}

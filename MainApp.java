/ File: MainApp.java

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// --- Dependent Class ---
class Course {
    private String courseName;

    public Course() {
        this.courseName = "Spring Framework Essentials";
    }

    public String getCourseName() {
        return courseName;
    }
}

// --- Dependent Consumer Class ---
class Student {
    private Course course;

    // Constructor-based injection
    public Student(Course course) {
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("Student is enrolled in: " + course.getCourseName());
    }
}

// --- Configuration Class ---
@Configuration
class AppConfig {

    @Bean
    public Course course() {
        return new Course(); // Bean for Course
    }

    @Bean
    public Student student() {
        return new Student(course()); // Inject Course into Student
    }
}

// --- Main Class ---
public class MainApp {
    public static void main(String[] args) {

        // Initialize Spring context
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Retrieve the Student bean
        Student student = context.getBean(Student.class);

        // Call method to verify DI
        student.displayInfo();
    }
}
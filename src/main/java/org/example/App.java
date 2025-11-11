package org.example;

import org.example.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args){
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        StudentService service = context.getBean(StudentService.class);

        service.addStudent(new Student(1, "Alice", 20));
        service.addStudent(new Student(2, "Bob", 22));

        service.getAllStudents().forEach(s -> System.out.println(s.getName()));
    }
}

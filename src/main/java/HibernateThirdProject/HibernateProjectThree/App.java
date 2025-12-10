package HibernateThirdProject.HibernateProjectThree;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        // Take input from user
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        // Hibernate setup
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        // Fetch student by ID
        Student obj = session.get(Student.class, id);

        if (obj != null) {
            session.remove(obj);
            System.out.println("Student with ID " + id + " deleted successfully!");
        } else {
            System.out.println("Student with ID " + id + " does not exist.");
        }

        transaction.commit();

        // Close resources
        session.close();
        factory.close();
        sc.close();
    }
}

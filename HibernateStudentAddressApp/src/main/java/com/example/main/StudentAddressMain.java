package com.example.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.entity.Address;
import com.example.entity.Student;

public class StudentAddressMain {

    public static void main(String[] args) {

        SessionFactory factory =
                new Configuration().configure().buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Address address = new Address("Mumbai", "Maharashtra", "400001");
        Student student = new Student("Sagar", "Computer Engineering", address);

        session.save(student);

        tx.commit();
        session.close();
        factory.close();

        System.out.println("Student and Address saved successfully!");
    }
}

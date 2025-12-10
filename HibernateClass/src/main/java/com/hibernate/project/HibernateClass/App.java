package com.hibernate.project.HibernateClass;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter mark, name, email");
        Student s1 = new Student(scan.nextInt(), scan.next(), scan.next());
        
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
       SessionFactory factory = configuration.buildSessionFactory();
       
       Session session = factory.openSession();
       
       Transaction transcation = session.beginTransaction();
       
       session.persist(s1);
       
       transcation.commit();
       
       session.close();
       factory.close();

        
    }
}

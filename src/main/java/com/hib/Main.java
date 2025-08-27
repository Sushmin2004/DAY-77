package com.hib;

import org.hibernate.Session;
import org.hibernate.SessionBuilder;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
//        Student stud = new Student();
//        stud.setStud_Id(4);
//        stud.setStud_Name("Harry");
//        stud.setStud_tech("Cloud");

//        Configuration config = new Configuration();
//        config.addAnnotatedClass(com.hib.Student.class);
//        config.configure("hibernate.cfg.xml");
//
//        SessionFactory factory = config.buildSessionFactory();


        SessionFactory factory = new Configuration()
                .addAnnotatedClass(com.hib.Student.class)
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();
        Session session = factory.openSession();

//        session.merge(stud);

        Student stud = session.find(Student.class,2);
        session.remove(stud);

        Transaction transaction = session.beginTransaction();
        transaction.commit();


//        session.persist(stud);
//        Student stud = session.get(Student.class,2);

//        Student stud = session.find(Student.class,2);
//        session.remove(stud);

//        Student stud = session.byId(Student.class).load(2);
//        System.out.println(stud);



    }
}
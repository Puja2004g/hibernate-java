package com.bootspring;

import com.bootspring.entities.Certificates;
import com.bootspring.entities.Student;
import com.bootspring.hibernateUtil.hibernateUtil;
import com.bootspring.services.studentServices;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class App
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        SessionFactory sessionFactory = hibernateUtil.getSessionFactory();

        System.out.println(sessionFactory);
        Session session = sessionFactory.openSession();

//        create a new student and save it into database

//        Student student = new Student(
//                "Harry Potter",
//                "Hogwards school of witchcraft and wizardry",
//                "7864567991" ,
//                true,
//                "I am the chosen one.");
        studentServices services = new studentServices();

        Student harry = session.find(Student.class, 1);

//        Student student1 = new Student(
//                "Hermoine Granger",
//                "Hogwards school of witchcraft and wizardry",
//                "8765432123",
//                true,
//                "Seriously, don't you two read");

//        create certificates
        Certificates certificates = new Certificates(
                "Dark potions",
                "This is dark potions certification given by Severus Snape",
                "Link",
                harry
        );

//        Certificates certificates1 = new Certificates(
//                "Java OOPs certificate",
//                "This is OOPs certificate in java language",
//                "Link",
//                student1
//        );

        harry.getCertificates().add(certificates);
//        student1.getCertificates().add(certificates1);


        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();
            session.persist(harry);
            transaction.commit();
            System.out.println("Saved");
        } catch (Exception e) {
            if(transaction != null){
                transaction.rollback();
            }
            e.printStackTrace();
        }finally {
            session.close();
        }
    }

}

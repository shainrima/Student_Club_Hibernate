package com.kodnest.Student_Club_Hibernate;

import java.util.HashSet;
import java.util.Set;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
      
    	Student student1 = new Student("John", "john123@gmail.com");
    	Student student2 = new Student("Bron", "bron45@gmail.com");
    	
    	Club club1 = new Club("Music");
        Club club2 = new Club("Dance");
        
        Set<Student> studentList = new HashSet<>();
        studentList.add(student1);
        studentList.add(student2);
        
        Set<Club> clubList = new HashSet<>();
        clubList.add(club1);
        clubList.add(club2);
        
        student1.setClubs(clubList);
        student2.setClubs(clubList);
        
        SessionFactory sessionfactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = sessionfactory.openSession();
        Transaction transaction = session.beginTransaction();
        
        session.persist(student1);
        session.persist(student2);
        
        transaction.commit();
        
        session.close();
        sessionfactory.close();
    }
}

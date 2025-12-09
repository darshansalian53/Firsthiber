package com.kodnest.gethibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        
    	Configuration configuration = new Configuration();
    	configuration.configure("hibernate.cfg.xml");
    	
    	SessionFactory factory = configuration.buildSessionFactory();
    	
    	Session session = factory.openSession();
    	
    	Transaction transaction = session.beginTransaction();
    	
    	@SuppressWarnings("removal")
		Student ref = session.get(Student.class, 1);
    	
    	transaction.commit();
    	
    	session.close();
    	factory.close();
    	
    	System.out.println(ref);
    }
}

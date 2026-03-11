package com.klef.fsad.exam;

import java.util.Date;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();

        // I. Insert a new record
        Session session1 = factory.openSession();
        Transaction tx1 = session1.beginTransaction();

        CustomerAccount account = new CustomerAccount("A.Ramcharan", "Savings Account", new Date(), "Active", "ravi@gmail.com", 15000.0);
        session1.save(account);
        System.out.println("Record Inserted: " + account);

        tx1.commit();
        session1.close();

        // II. Update Name and Status based on ID
        Session session2 = factory.openSession();
        Transaction tx2 = session2.beginTransaction();

        CustomerAccount acc = session2.get(CustomerAccount.class, account.getId());
        if (acc != null) {
            acc.setName("A.Ramcharan Updated");
            acc.setStatus("Inactive");
            session2.update(acc);
            System.out.println("Record Updated: " + acc);
        }

        tx2.commit();
        session2.close();

        factory.close();
        System.out.println("Done!");
    }
}

package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory sf = cfg.buildSessionFactory();

        Session session1 = sf.openSession();
        Transaction tx1 = session1.beginTransaction();

        Inventory inv = new Inventory();
        inv.setName("Laptop");
        inv.setDescription("Dell Inspiron 15 Laptop");
        inv.setDate(new Date());
        inv.setStatus("Available");
        inv.setCategory("Electronics");
        inv.setQuantity(10);
        inv.setPrice(55000.00);

        session1.save(inv);
        tx1.commit();
        session1.close();
        System.out.println("Record Inserted Successfully! ID = " + inv.getId());

        Session session2 = sf.openSession();
        Transaction tx2 = session2.beginTransaction();

        Inventory invUpdate = session2.get(Inventory.class, inv.getId());
        if (invUpdate != null) {
            invUpdate.setName("Dell Laptop Pro");
            invUpdate.setStatus("Sold");
            session2.update(invUpdate);
            tx2.commit();
            System.out.println("Record Updated Successfully!");
        } else {
            tx2.rollback();
            System.out.println("Record not found for update.");
        }
        session2.close();

        sf.close();
    }
}

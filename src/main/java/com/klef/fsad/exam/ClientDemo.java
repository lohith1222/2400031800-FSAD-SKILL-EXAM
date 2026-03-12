package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .buildSessionFactory();

        Session session = factory.openSession();
        session.beginTransaction();


        Inventory inv = new Inventory();
        inv.setName("Laptop");
        inv.setDescription("Dell Laptop");
        inv.setDate(new Date());
        inv.setStatus("Available");

        session.save(inv);


        Inventory obj = session.get(Inventory.class, 1);
        if(obj != null)
        {
            session.delete(obj);
        }

        session.getTransaction().commit();

        session.close();
        factory.close();

        System.out.println("Operations completed");
    }
}
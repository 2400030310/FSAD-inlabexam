package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class App 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert record using persistent object
        Invoice inv = new Invoice();
        inv.setId(1);
        inv.setName("Laptop");
        inv.setDate("13-03-2026");
        inv.setStatus("Paid");
        inv.setAmount(55000);

        session.save(inv);

        tx.commit();

        System.out.println("Record Inserted Successfully");

        // HQL Query to view all records
        Query<Invoice> q = session.createQuery("from Invoice", Invoice.class);
        List<Invoice> list = q.list();

        for(Invoice i : list)
        {
            System.out.println(
                i.getId() + " " +
                i.getName() + " " +
                i.getDate() + " " +
                i.getStatus() + " " +
                i.getAmount()
            );
        }

        session.close();
        sf.close();
    }
}
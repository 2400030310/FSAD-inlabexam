package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class ClientDemo {

public static void main(String[] args) {

Configuration cfg = new Configuration();
cfg.configure();

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Transaction tx = session.beginTransaction();

Invoice i = new Invoice();
i.setId(101);
i.setName("Mobile");
i.setDate("13-03-2026");
i.setStatus("Paid");
i.setAmount(25000);

session.save(i);

tx.commit();

System.out.println("Record Inserted");

// HQL Query
Query q = session.createQuery("from Invoice");

List<Invoice> list = q.list();

for(Invoice inv : list)
{
System.out.println(inv.getId()+" "+inv.getName()+" "+inv.getStatus());
}

session.close();
sf.close();

}
}
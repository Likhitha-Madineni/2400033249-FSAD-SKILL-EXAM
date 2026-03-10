package com.klu.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(Delivery.class)
                .buildSessionFactory();

        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert records
        Delivery d1 = new Delivery("Food Delivery","10-03-2026","Delivered");
        Delivery d2 = new Delivery("Parcel Delivery","11-03-2026","Pending");

        session.save(d1);
        session.save(d2);

        tx.commit();

        // HQL Delete
        session.beginTransaction();

        Query q = session.createQuery("delete from Delivery where id=?1");
        q.setParameter(1,2);

        int rows = q.executeUpdate();

        System.out.println("Deleted Records = "+rows);

        session.getTransaction().commit();
        session.close();
    }
}
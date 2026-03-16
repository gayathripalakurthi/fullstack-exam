package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{
   public static void main(String[] args)
   {
      Configuration cfg = new Configuration();
      cfg.configure();

      SessionFactory sf = cfg.buildSessionFactory();
      Session session = sf.openSession();
      Transaction tx = session.beginTransaction();

      Service s = new Service();
      s.setName("Cleaning Service");
      s.setDate(new Date());
      s.setStatus("Active");
      s.setDescription("Home cleaning service");

      session.save(s);

      tx.commit();

      System.out.println("Record Inserted Successfully");

      session.beginTransaction();

      String hql = "update Service set name=:n, status=:s where id=:i";

      Query q = session.createQuery(hql);

      q.setParameter("n","Repair Service");
      q.setParameter("s","Completed");
      q.setParameter("i",1);

      int result = q.executeUpdate();

      session.getTransaction().commit();

      System.out.println("Updated Rows : " + result);

      session.close();
      sf.close();
   }
}

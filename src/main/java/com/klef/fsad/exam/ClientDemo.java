package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

public static void main(String[] args)
{

SessionFactory sf = new Configuration()
.configure()
.addAnnotatedClass(CustomerAccount.class)
.buildSessionFactory();

Session session = sf.openSession();

Transaction tx = session.beginTransaction();

// Insert record
CustomerAccount c = new CustomerAccount();
c.setName("Ravi");
c.setDescription("Savings Account");
c.setStatus("Active");
c.setDate(new Date());

session.save(c);

tx.commit();

System.out.println("Record Inserted");

// Update record
session = sf.openSession();
tx = session.beginTransaction();

CustomerAccount ca = session.get(CustomerAccount.class,1);
ca.setStatus("Inactive");

session.update(ca);

tx.commit();

System.out.println("Record Updated");

session.close();
sf.close();

}

}
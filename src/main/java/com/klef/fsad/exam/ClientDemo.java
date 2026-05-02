package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.*;

public class ClientDemo {

 public static void main(String[] args) {

  Scanner sc = new Scanner(System.in);

  Session s = new Configuration().configure()
              .buildSessionFactory().openSession();

  Transaction t = s.beginTransaction();

  // INSERT
  Vehicle v = new Vehicle();
  System.out.print("Enter Name: ");
  v.setName(sc.next());

  System.out.print("Enter Description: ");
  v.setDescription(sc.next());

  v.setDate(new Date());

  System.out.print("Enter Status: ");
  v.setStatus(sc.next());

  s.save(v);
  System.out.println("Inserted ID: " + v.getId());

  // UPDATE
  System.out.print("Enter ID: ");
  int id = sc.nextInt();

  Vehicle v2 = s.get(Vehicle.class, id);

  if(v2 != null){
   System.out.print("New Name: ");
   v2.setName(sc.next());

   System.out.print("New Status: ");
   v2.setStatus(sc.next());

   s.update(v2);
   System.out.println("Updated Successfully");
   sc.close();
  }

  t.commit();
  s.close();
 }
}
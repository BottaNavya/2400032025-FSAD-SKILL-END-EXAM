package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
public class Vehicle {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private int id;

 private String name;
 private String description;

 @Temporal(TemporalType.DATE)
 private Date date;

 private String status;

 // getters & setters
 public int getId(){ return id; }

 public void setName(String name){ this.name = name; }
 public void setDescription(String description){ this.description = description; }
 public void setDate(Date date){ this.date = date; }
 public void setStatus(String status){ this.status = status; }

 public String getName(){ return name; }
 public String getStatus(){ return status; }
}
package com.training.clinic;

 public class Patient {
    private int id;
    private final String name;
    private final int age;

     public Patient(String name, int age) {
         this.name = name;
         this.age = age;
     }

     public void setId(int id) {
         this.id = id;
     }

     public int getId() {
         return id;
     }

     public String getName() {
         return name;
     }

     public int getAge() {
         return age;
     }
 }

package com.training.clinic;

 public class Patient {
    private int id;
    private final String name;
    private final int age;

     public Patient(String name, int age) {
         this.name = name;
         this.age = age;
     }

     @Override
     public boolean equals(Object o) {
         if (o == null || getClass() != o.getClass()) return false;

         Patient patient = (Patient) o;
         return id == patient.id;
     }

     @Override
     public int hashCode() {
         return id;
     }

     @Override
     public String toString() {
         return "Patient{" +
                 "id=" + id +
                 ", name='" + name + '\'' +
                 ", age=" + age +
                 '}';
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

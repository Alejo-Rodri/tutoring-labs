package com.training.clinic;

public interface IClinicServices {
    void addPatient(Patient patient);
    void checkPatient(int id);
    void deletePatient(int id);
    void showPatients();
    void attendPatient();
}

package com.training.clinic;

import com.training.interfaces.ISinglyLinkedList;
import com.training.structures.SinglyLinkedListImpl;

public class ClinicServicesImpl implements IClinicServices{
    private final ISinglyLinkedList<Patient> patients;
    private int patientsCounter;

    public ClinicServicesImpl() {
        this.patients = new SinglyLinkedListImpl<>();
        patientsCounter = 0;
    }

    @Override
    public void addPatient(Patient patient) {
        patient.setId(++patientsCounter);
        patients.addLast(patient);
    }

    @Override
    public void checkPatient(int id) {
        for (Patient patient : patients) {
            if (patient.getId() == id)
                System.out.println(patient);
        }
    }

    @Override
    public void deletePatient(int id) {
        for (Patient patient : patients) {
            if (patient.getId() == id) patients.removeObject(patient);
        }
    }

    @Override
    public void showPatients() {
        if (patients.isEmpty()) System.out.println("No hay pacientes.");

        System.out.println("Pacientes en espera:");
        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }

    @Override
    public void attendPatient() {
        if (patients.isEmpty()) System.out.println("No hay pacientes para atender.");

        var patient = patients.removeFirst();
        System.out.println("Atendiendo paciente: " + patient);
    }
}

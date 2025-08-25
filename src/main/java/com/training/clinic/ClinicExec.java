package com.training.clinic;

import java.util.Scanner;

public class ClinicExec {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        IClinicServices clinicServices = new ClinicServicesImpl();

        int opcion;
        do {
            System.out.println("\n=== MENÚ DE PACIENTES ===");
            System.out.println("1. Agregar paciente");
            System.out.println("2. Verificar datos de un paciente");
            System.out.println("3. Eliminar paciente");
            System.out.println("4. Mostrar todos los pacientes en la cola");
            System.out.println("5. Atender paciente");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese la edad del paciente: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ingrese nombre del paciente: ");
                    String name = sc.nextLine();

                    Patient patient = new Patient(name, age);
                    clinicServices.addPatient(patient);
                    System.out.println("Paciente agregado a la lista.");
                }
                case 2 -> {
                    System.out.print("Ingrese ID del paciente a buscar: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    clinicServices.checkPatient(id);
                }
                case 3 -> {
                    System.out.print("Ingrese ID del paciente a eliminar: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    clinicServices.deletePatient(id);
                }
                case 4 -> {
                    clinicServices.showPatients();
                }
                case 5 -> {
                    clinicServices.attendPatient();
                }
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }
}

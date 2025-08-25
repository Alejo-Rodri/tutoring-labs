package com.training.bank;

import java.util.Scanner;

public class BankExec {
    public static void main(String[] args) {
        BankService bankService = new BankService();
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n=== BANK SIMULATION ===");
            System.out.println("1. Ingresar persona al banco");
            System.out.println("2. Atender cliente en un cajero");
            System.out.println("3. Mostrar estado de las colas");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese nombre del cliente: ");
                    String name = sc.nextLine();
                    bankService.enqueueClient(name);
                }
                case 2 -> {
                    System.out.print("Ingrese número de cajero (1-4): ");
                    int num = sc.nextInt();
                    sc.nextLine();

                    bankService.attendClient(num);
                }
                case 3 -> {
                    System.out.println("Estado actual de las colas:");

                    bankService.printCashiers();
                }
                case 0 -> System.out.println("Cerrando simulación del banco...");
                default -> System.out.println("Opción inválida. Intente de nuevo.");
            }

        } while (opcion != 0);
    }
}

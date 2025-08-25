package com.training.mail;

import java.time.LocalDate;
import java.util.Scanner;

public class MailExec {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        IMailServices mailService = new MailServicesImpl(); // tu implementación concreta

        int opcion;
        do {
            System.out.println("\n=== GESTIÓN DE CORREOS ===");
            System.out.println("1. Agregar correo (no leído)");
            System.out.println("2. Ver todos los correos");
            System.out.println("3. Ver último correo no leído");
            System.out.println("4. Marcar correo como leído");
            System.out.println("5. Marcar correo como no leído");
            System.out.println("6. Contar correos no leídos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese remitente: ");
                    String from = sc.nextLine();
                    System.out.print("Ingrese destinatario: ");
                    String to = sc.nextLine();
                    System.out.print("Ingrese asunto: ");
                    String subject = sc.nextLine();
                    System.out.print("Ingrese cuerpo del mensaje: ");
                    String body = sc.nextLine();

                    Mail mail = new Mail(from, to, subject, body, LocalDate.now());
                    mailService.addMail(mail);
                    System.out.println("Correo agregado como no leído.");
                }
                case 2 -> {
                    System.out.println("Todos los correos:");
                    mailService.showAllMail();
                }
                case 3 -> {
                    System.out.println("Último correo no leído:");
                    mailService.showLastUnread();
                }
                case 4 -> {
                    System.out.print("Ingrese ID del correo a marcar como leído: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    mailService.setRead(id);
                    System.out.println("Correo marcado como leído.");
                }
                case 5 -> {
                    System.out.print("Ingrese ID del correo a marcar como no leído: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    mailService.setUnread(id);
                    System.out.println("Correo marcado como no leído.");
                }
                case 6 -> {
                    int unread = mailService.getUnreadSize();
                    System.out.println("Cantidad de correos no leídos: " + unread);
                }
                case 0 -> System.out.println("Cerrando gestor de correos...");
                default -> System.out.println("Opción inválida. Intente de nuevo.");
            }

        } while (opcion != 0);
    }
}

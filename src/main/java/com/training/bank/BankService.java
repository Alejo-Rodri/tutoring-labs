package com.training.bank;

import com.training.interfaces.IQueue;
import com.training.structures.QueueImpl;

public class BankService {
    private final IQueue<String>[] cashiers;

    public BankService() {
        cashiers = new QueueImpl[4];

        // 4 cashiers
        for (int i = 0; i < cashiers.length; i++) {
            cashiers[i] = new QueueImpl<>();
        }
    }

    public void attendClient(int numQueue) {
        numQueue--;
        if (numQueue < 0 || numQueue >= 4) return;

        var result = cashiers[numQueue].dequeue();
        System.out.println("Se atendio a un cliente " + result);
        printCashiers();
    }

    public void enqueueClient(String client) {
        int idxMenor = 0;
        for (int i = 1; i < cashiers.length; i++) {
            if (cashiers[i].size() < cashiers[idxMenor].size()) {
                idxMenor = i;
            }
        }

        cashiers[idxMenor].enqueue(client);
        System.out.println("Cliente " + client + " ingresó a la cola del cajero " + (idxMenor + 1));
        printCashiers();
    }

    public void printCashiers() {
        var counter = 0;
        for (IQueue<String> cashier : cashiers) {
            System.out.println("Cashier number: " + ++counter);
            for (String elem : cashier) {
                System.out.print(elem + "\t");
            }
            System.out.println();
        }
    }
}

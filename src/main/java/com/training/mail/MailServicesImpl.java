package com.training.mail;

import com.training.interfaces.ISinglyLinkedList;
import com.training.interfaces.IStack;
import com.training.structures.SinglyLinkedListImpl;
import com.training.structures.StackImpl;

// here I'm not following the single responsibility principle
// this class implementes business logic and print logic
public class MailServicesImpl implements IMailServices {
    private final IStack<Mail> allMail;
    private final ISinglyLinkedList<Mail> unread;
    private int mailCounter;

    public MailServicesImpl() {
        allMail = new StackImpl<>();
        unread = new SinglyLinkedListImpl<>();
        mailCounter = 0;
    }

    @Override
    public void addMail(Mail mail) {
        mail.setId(++mailCounter);
        allMail.push(mail);
        unread.addLast(mail);
    }

    @Override
    public void showAllMail() {
        for (Mail mail : allMail) {
            System.out.println(mail);
        }
    }

    @Override
    public void setUnread(int id) {
        for (Mail mail : allMail) {
            if (mail.getId() == id) {
                if (!mail.isRead()) return;

                mail.unread();
                unread.addLast(mail);
            }
        }
    }

    @Override
    public void setRead(int id) {
        for (Mail mail : unread) {
            if (mail.getId() == id) {
                if (mail.isRead()) return;

                mail.read();
                unread.removeObject(mail);
            }
        }
    }

    @Override
    public void showLastUnread() {
        if (unread.isEmpty()) {
            System.out.println("Ya has leido todo!");
            return;
        }

        Mail mail = unread.last();
        unread.removeObject(mail);
        mail.read();
        System.out.println("Mensaje sin leer: " + mail);
    }

    @Override
    public int getUnreadSize() {
        return unread.size();
    }
}

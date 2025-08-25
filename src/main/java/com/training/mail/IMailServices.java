package com.training.mail;

public interface IMailServices {
    void showAllMail();
    void addMail(Mail mail);
    void setUnread(int id);
    void setRead(int id);
    void showLastUnread();
    int getUnreadSize();
}

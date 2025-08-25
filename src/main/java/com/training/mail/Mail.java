package com.training.mail;

import java.time.LocalDate;
import java.util.Date;

public class Mail {
    private int id;
    private final String from;
    private final String to;
    private final String subject;
    private final String body;
    private boolean read;
    private final LocalDate sentDate;

    public Mail(String from, String to, String subject, String body, LocalDate sentDate) {
        this.from = from;
        this.to = to;
        this.subject = subject;
        this.body = body;
        read = false;
        this.sentDate = sentDate;
    }

    public String getFrom() { return from; }
    public String getTo() { return to; }
    public String getSubject() { return subject; }
    public String getBody() { return body; }
    public int getId() { return id; }
    public boolean isRead() { return read; }

    public void setId(int id) { this.id = id; }
    public void read() { read = true; }
    public void unread() { read = false; }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Mail mail = (Mail) o;
        return id == mail.id;
    }

    @Override
    public int hashCode() {
        return id;
    }

    @Override
    public String toString() {
        return "Mail{" +
                "id=" + id +
                ", from='" + from + '\'' +
                ", to='" + to + '\'' +
                ", subject='" + subject + '\'' +
                ", body='" + body + '\'' +
                ", read=" + read +
                ", sentDate=" + sentDate +
                '}';
    }
}

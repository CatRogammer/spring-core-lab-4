package org.uca.springcorelab4.messaging;

public interface MessageSender {
    void send(String to, String message);
}
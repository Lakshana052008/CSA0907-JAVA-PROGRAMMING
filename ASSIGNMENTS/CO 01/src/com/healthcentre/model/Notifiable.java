package com.healthcentre.model;
public interface Notifiable {
    String getName();
    default String notification(String message) {
        return "To " + getName() + ": " + message;
    }
}

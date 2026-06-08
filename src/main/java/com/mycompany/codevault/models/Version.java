/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.codevault.models;

/**
 *
 * @author Apex
 */
public class Version {

    private int    id;
    private String message;
    private String code;
    private String timestamp;

    // Constructor — called when creating a new Version object
    public Version(int id, String message, String code, String timestamp) {
        this.id        = id;
        this.message   = message;
        this.code      = code;
        this.timestamp = timestamp;
    }

    // Getters — standard way to read private fields from outside the class
    public int    getId()        { return id; }
    public String getMessage()   { return message; }
    public String getCode()      { return code; }
    public String getTimestamp() { return timestamp; }

    /**
     * toString() is called automatically when Java needs to display this object
     * as text — for example inside a JList. We return the commit message.
     */
    @Override
    public String toString() {
        return message;
    }
}


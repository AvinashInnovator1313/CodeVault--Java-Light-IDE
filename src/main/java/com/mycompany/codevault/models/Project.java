/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.codevault.models;


/**
 *
 * @author Apex
 */
public class Project {

    private int    id;
    private String name;
    private String createdAt;

    public Project(int id, String name, String createdAt) {
        this.id        = id;
        this.name      = name;
        this.createdAt = createdAt;
    }

    public int    getId()        { return id; }
    public String getName()      { return name; }
    public String getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return name;
    }
}

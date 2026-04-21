package org.example;

import java.util.ArrayList;
import java.util.List;

public class User {

    //attributes
    private String name;
    private String email;
    private List<Child> children; // <class>

    //constructor
    public User(String nameData, String emailData) {
        this.name = nameData;
        this.email = emailData;
        this.children = new ArrayList<Child>();
    }

    //customs
    // method to add child to list
    public void addChild(Child child) {
        this.children.add(child);
    }

    //check
    //child object passed in to compare
    public boolean isResponsibleFor(Child child) {
        return this.children.contains(child);
    }


    // getter and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Child> getChildren() {
        return children;
    }


}

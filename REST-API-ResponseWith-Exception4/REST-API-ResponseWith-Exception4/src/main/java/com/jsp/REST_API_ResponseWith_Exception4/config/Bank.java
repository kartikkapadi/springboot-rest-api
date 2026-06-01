package com.jsp.REST_API_ResponseWith_Exception4.config;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Bank {

    @Id
    private int id;
    private String name;
    private String branch;

    public Bank() {
    }

    public Bank(int id, String name, String branch) {
        this.id = id;
        this.name = name;
        this.branch = branch;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }
}

package com.example.employee_api.model;


import java.util.Objects;

public class Employee {


    private  int id;
    private String name;
    private String  rank;

    public Employee(int id, String name, String rank) {
        this.id = id;
        this.name = name;
        this.rank = rank;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id && Objects.equals(name, employee.name) && Objects.equals(rank, employee.rank);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, rank);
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

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }
}

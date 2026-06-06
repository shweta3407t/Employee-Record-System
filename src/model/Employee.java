package model;

import java.util.Objects;

public class Employee {
    private String name;
    private String department;
    private String position;
    private Integer salary;

    public Employee(String name, String department, String position, Integer salary) {
        this.name = name;
        this.department = department;
        this.position = position;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public  String setName(String name) {
        return this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public  String setDepartment(String department) {
        return  this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public  String setPosition(String position) {
        return  this.position = position;
    }

    public Integer getSalary() {
        return salary;
    }

    public   Integer setSalary(Integer salary) {
        return  this.salary = salary;
    }


}

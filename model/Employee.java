package model;

public class Employee {
    private String name;
    private String department;
    private String position;
    private Integer salary;

    public Employee(String n, String d, String p, Integer s) {
        this.name = n;
        this.department = d;
        this.position = p;
        this.salary = s;
    }

    public String empName() {
        return this.name;
    }

    public String empDepartment() {
        return this.department;
    }

    public String empPosition() {
        return this.position;
    }

    public Integer empSalary() {
        return this.salary;
    }

}

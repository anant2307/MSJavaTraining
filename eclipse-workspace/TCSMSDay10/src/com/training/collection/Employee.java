package com.training.collection;

class Employee {
    private int empNo;
    private String name;
    private double salary;

    public Employee(int empNo, String name, double salary) {
        this.empNo = empNo;
        this.name = name;
        this.salary = salary;
    }

    public int getEmpNo() {
        return empNo;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "ID: " + empNo + ", Name: " + name + ", Salary: " + salary;
    }
}

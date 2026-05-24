package com.bootcamp.onlineschool.model;

public class Teacher extends Person {

    private String subject;
    private double salary;

    public Teacher(
            String id,
            String name,
            String email,
            int age,
            String subject,
            double salary
    ) {

        super(id, name, email, age);

        this.subject = subject;
        this.salary = salary;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {

        if (salary < 0) {
            throw new IllegalArgumentException(
                    "Salary cannot be negative"
            );
        }

        this.salary = salary;
    }

    @Override
    public String toString() {

        return String.format(
                "Teacher{id='%s', name='%s', subject='%s', salary=%.2f}",
                id,
                name,
                subject,
                salary
        );
    }
}
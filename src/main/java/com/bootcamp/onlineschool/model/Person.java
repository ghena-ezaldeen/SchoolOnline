package com.bootcamp.onlineschool.model;

public class Person {

    protected String id;
    protected String name;
    protected String email;
    protected int age;

    public Person(
            String id,
            String name,
            String email,
            int age
    ) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {

        if (age < 16 || age > 100) {
            throw new IllegalArgumentException(
                    "Age must be between 16 and 100"
            );
        }

        this.age = age;
    }

    public boolean isValidEmail() {

        return email != null
                && email.endsWith("@school.edu");
    }
}
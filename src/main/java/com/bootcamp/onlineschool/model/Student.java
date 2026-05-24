package com.bootcamp.onlineschool.model;

import java.util.Objects;
import java.util.ArrayList;
import java.util.List;

/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student extends Person {
    
    private double gpa;
    private List<Course> enrolledCourses; 

    // Constructor with required fields
    public Student(String studentId, String name, String email,int age) {
       
        super(studentId, name, email, age); 
        this.gpa = 0.0;
        this.enrolledCourses= new ArrayList<>();
    }
    
    // Constructor with all fields
    public Student(String studentId, String name, String email, double gpa,int age ) {
        super(studentId, name, email, age);
        this.gpa = gpa;
        setAge(age);
        this.enrolledCourses= new ArrayList<>();
    }
    
    // Getters and Setters
    public String getStudentId() {
        return id;
    }
    
    public void setStudentId(String studentId) {
        this.id = studentId;
    }
    
    public String getName() {
        return name;
    }
    public int getAge(){
        return age ;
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
    
    public double getGpa() {
        return gpa;
    }
    
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
    }
    public void setAge(int age){
        if (age >= 16 && age <= 100) {
        this.age = age;
    } else {
        throw new IllegalArgumentException("Age must be between 16 and 100");
    }

    }
    
    // Validate email format
    public boolean isValidEmail() {
        return email != null && email.contains("@") && email.contains(".") && email.endsWith("@school.edu");
    }
    
    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', gpa=%.2f,age=%d}", 
                id, name, email, gpa,age);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(id, student.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public void enrollCourse(Course course) {
    if (course != null && !enrolledCourses.contains(course)) {
        enrolledCourses.add(course);
    }
}

public void dropCourse(Course course) {
    enrolledCourses.remove(course);
}

public List<Course> getEnrolledCourses() {
    return enrolledCourses;
}

public int getTotalCredits() {
    int total = 0;

    for (Course course : enrolledCourses) {
        total += course.getCredits();
    }

    return total;
}

public double calculateGpa() {

    if (enrolledCourses.isEmpty()) {
        return 0.0;
    }

    double totalPoints = 0;
    int totalCredits = 0;

    for (Course course : enrolledCourses) {
        totalPoints += course.getGrade() * course.getCredits();
        totalCredits += course.getCredits();
    }

    return totalPoints / totalCredits;
}
}

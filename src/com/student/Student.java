package com.student;

public class Student {

    int id;
    String name;
    int age;
    String email;
    String course;

    public Student(String name, int age,
                   String email, String course) {

        this.name = name;
        this.age = age;
        this.email = email;
        this.course = course;
    }
}
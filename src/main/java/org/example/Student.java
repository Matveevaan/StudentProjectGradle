package org.example;

public class Student {
    private String name;
    private String group;
    private int grade;

    public Student(String name, String group, int grade) {
        this.name = name;
        this.group = group;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public String getGroup() {
        return group;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return name + ";" + group + ";" + grade;
    }
}
package com.amor.esperanza;

import java.util.Objects;

public class KnustStudent {
    private String name;
    private Integer id;
    private String Course;

    public KnustStudent() {
    }

    public KnustStudent(String name, Integer id, String course) {
        this.name = name;
        this.id = id;
        Course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCourse() {
        return Course;
    }

    public void setCourse(String course) {
        Course = course;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        KnustStudent that = (KnustStudent) o;
        return Objects.equals(name, that.name) && Objects.equals(id, that.id) && Objects.equals(Course, that.Course);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id, Course);
    }
}




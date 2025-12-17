package com.amor.esperanza;

import java.util.Locale;
import java.util.Objects;

public class KnustStudent {
    private String name;
    private Integer id;
    private String course;

    public KnustStudent() {
    }

    public KnustStudent(String name, Integer id, String course) {
        this.name = name;
        this.id = id;
        this.course = course;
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
        return course;
    }

    public void setCourse(String course) {
        course = course;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof KnustStudent)) return false;
        KnustStudent that = (KnustStudent) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash( id);
    }
}




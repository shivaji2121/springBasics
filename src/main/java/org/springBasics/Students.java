package org.springBasics;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Students {


    public Students(List<Courses> coursesList) {
        this.coursesList = coursesList;
    }

    private String name;
    private Long id;

    private List<Courses> coursesList;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Courses> getCoursesList() {
        return coursesList;
    }

//    @Autowired
//    public void setCoursesList(List<Courses> coursesList) {
//        this.coursesList = coursesList;
//    }

    @Override
    public String toString() {
        return "Students{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", coursesList=" + coursesList +
                '}';
    }
}

package org.springBasics;

import org.springframework.stereotype.Component;

@Component
public class Courses {
    private String courseName;

    public String getCourseName(){
        return "hello this is  : "+courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    @Override
    public String toString() {
        return "Courses{" +
                "courseName='" + courseName + '\'' +
                '}';
    }
}

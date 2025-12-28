package com.abhishek.learntrack.service;

import com.abhishek.learntrack.entity.Course;
import com.abhishek.learntrack.entity.Student;

import java.util.ArrayList;

public class CourseManagement {


    ArrayList<Course> courseList = new ArrayList<>();

    public boolean addNewCourse(int id,String courseName,String description,int durationInWeeks,Boolean active) {
        Course C = new Course(id, courseName, description, durationInWeeks,active);

        boolean result = courseList.add(C);
        return result;
    }

    public void viewAllCourse() {

        for (Course course : courseList) {
            System.out.println(course.getId());
            System.out.println(course.getCourseName());
            System.out.println(course.getDescription());
            System.out.println(course.getDurationInWeeks());
            System.out.println(course.getActive());
            System.out.println("-----------------------------");


        }

    }

    public void updateCourseStatus(int id,boolean status) {
        boolean isUpdated= false;
        for (Course course : courseList) {
            if(id == course.getId()){
                course.setActive(status);
                System.out.println("Student Id"+ id +"updated succesfully");
                isUpdated = true;
                break;
            }
        }
        if(isUpdated == false){
            System.out.println("No Student available with Student Id"+ id);
        }
    }

}

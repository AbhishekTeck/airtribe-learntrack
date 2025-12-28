package com.abhishek.learntrack.service;

import com.abhishek.learntrack.entity.Student;

import java.util.ArrayList;

public class StudentManagement {

    ArrayList<Student> studentList = new ArrayList<>();

    public boolean addNewStudent(int id, String firstName, String lastName, String email, String batch, boolean active) {
        Student S = new Student(id, firstName, lastName, email, batch, active);

        boolean result = studentList.add(S);
        return result;
    }

    public void viewAllStudent() {

        for (Student student : studentList) {
            System.out.println(student.getID());
            System.out.println(student.getFirstName());
            System.out.println(student.getLastName());
            System.out.println(student.getEmail());
            System.out.println(student.getBatch());
            System.out.println(student.isActive());
            System.out.println("-----------------------------");


        }

    }

    public boolean searchStudentById(int id) {
        boolean isAvailable= false;
        for (Student student : studentList) {
            if(id == student.getID()){
            isAvailable= true;
            break;
            }
            else{
                continue;
            }
        }
        return isAvailable;
    }

    public void updateStudentStatus(int id,boolean status) {
        boolean isUpdated= false;
        for (Student student : studentList) {
            if(id == student.getID()){
                student.setActive(status);
                System.out.println("Student Id"+id+"updated succesfully");
                isUpdated = true;
                break;
            }
            }
        if(isUpdated == false){
            System.out.println("No Student available with Student Id"+id);
        }
        }

    }



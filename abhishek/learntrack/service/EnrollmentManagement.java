package com.abhishek.learntrack.service;
import com.abhishek.learntrack.entity.Enrollment;

import java.util.ArrayList;

public class EnrollmentManagement {

    ArrayList<Enrollment> enrollmentList = new ArrayList<>();

    public boolean addNewEnrollment(int id,int studentId,int courseId,String enrollmentDate,String status) {
        Enrollment E = new Enrollment(id, studentId, courseId, enrollmentDate,status);

        boolean result = enrollmentList.add(E);
        return result;
    }

    public void viewEnrollmentOFStudent(int studentId) {
        boolean enrolled = false;

        for (Enrollment enrollment : enrollmentList) {
             if(studentId == enrollment.getStudentId()){
                 System.out.println("Enrollment ID="+ enrollment.getId());
                System.out.println("EnrollmentId="+ enrollment.getId());
                System.out.println("StudentId="+ enrollment.getStudentId());
                System.out.println("EnrollmentDate="+ enrollment.getEnrollmentDate());
                System.out.println("Enrollment Status="+ enrollment.getStatus());
                enrolled = true;


                }
            }
            if(enrolled == false){
                System.out.println("Student with student Id" +studentId+ "not enrolled yet");
            }


        }



    public void updateEnollmentStatus(int id,String status) {
        boolean isUpdated= false;
        for (Enrollment enrollment : enrollmentList) {
            if(id == enrollment.getId()){
                enrollment.setStatus(status);
                System.out.println("Enrollment Id"+ id +"Enrollment status updated succesfully");
                isUpdated = true;
                break;
            }
        }
        if(isUpdated == false){
            System.out.println("No Enrollment available with Enrollment Id"+ id);
        }
    }
}

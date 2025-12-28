package com.abhishek.learntrack.ui;

import com.abhishek.learntrack.entity.Enrollment;
import com.abhishek.learntrack.service.CourseManagement;
import com.abhishek.learntrack.service.EnrollmentManagement;
import com.abhishek.learntrack.service.StudentManagement;

import java.util.*;

public class Main {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String choice = "";
        StudentManagement Student = new StudentManagement();
        CourseManagement course = new CourseManagement();
        EnrollmentManagement Enrollment = new EnrollmentManagement();



        do {
            System.out.println("Welcome to AirTribe\n" +
                               "choose one of the option below and press corresponding no\n" +
                               "1 Student Management\n" +
                               "2 Course Management\n" +
                               "3 Enrollment Management\n" +
                               "4 Exit\n");
            int option = sc.nextInt();

            switch (option) {

                case 1: {

                    int input;
                    do {
                        System.out.println("Welcome to AirTribe Student Management\n" +
                                "choose one of the option below and press corresponding no\n" +
                                "1 Add new student\n" +
                                "2 View all Students\n" +
                                "3 Search Student by ID\n" +
                                "4 Deactive/Activate a student\n" +
                                "5 Back to main menu");
                        input = sc.nextInt();
                        switch (input) {
                            case 1: {
                                System.out.println("Add Student Info" +
                                        "Insert Id");
                                int id = sc.nextInt();
                                System.out.println("firstname");
                                String firstName = sc.next();
                                System.out.println("lastName");
                                String lastName = sc.next();
                                System.out.println("email");
                                String email = sc.next();
                                System.out.println("batch");
                                String batch = sc.next();
                                System.out.println("active");
                                Boolean active = sc.nextBoolean();
                                System.out.println(Student.addNewStudent(id, firstName, lastName, email, batch, active));
                                break;
                            }


                            case 2: {
                                Student.viewAllStudent();
                                break;

                            }
                            case 3: {
                                System.out.println("Enter id to search student");
                                int id = sc.nextInt();
                                System.out.println("Student available"+Student.searchStudentById(id));
                                break;
                            }
                            case 4: {
                                System.out.println("Enter id and status to update student status\n"+"enter id");
                                int id = sc.nextInt();
                                System.out.println("enter status");
                                boolean status = sc.nextBoolean();
                                Student.updateStudentStatus(id,status);
                                break;
                            }

                        }
                        System.out.println("want to go back to student menu?Enter Yes or No");
                        choice = sc.next();
                    } while (choice.equalsIgnoreCase("Yes"));


                }
                case 2: {
                    do{
                    System.out.println("Welcome to AirTribe Course Management\n" +
                                       "choose one of the option below and press corresponding no\n" +
                                       "1 Add new Course\n" +
                                       "2 View all Courses\n" +
                                       "3 Deactive/Activate a Course\n" +
                                       "4 Back to Main Menu");


                        int input = sc.nextInt();
                    switch (input) {
                        case 1: {
                            System.out.println("Add Course Info" +
                                    "Course Id");
                            int id = sc.nextInt();
                            System.out.println("Course Name");
                            String courseName = sc.next();
                            System.out.println("description");
                            sc.nextLine();
                            String description = sc.nextLine();
                            System.out.println("Duration in Weeks");
                            int durationInWeeks = sc.nextInt();
                            System.out.println("active");
                            Boolean active = sc.nextBoolean();
                            System.out.println(course.addNewCourse(id, courseName, description,durationInWeeks,active));
                            break;
                        }


                        case 2: {
                            course.viewAllCourse();
                            break;

                        }
                        case 3: {
                            System.out.println("Enter Course id and status to update Course status\n"+"enter id");
                            int id = sc.nextInt();
                            System.out.println("enter status");
                            boolean status = sc.nextBoolean();
                            course.updateCourseStatus(id,status);
                            break;
                        }

                    }
                    System.out.println("want to go back to course menu?Enter Yes or No");
                    choice = sc.next();
                } while(choice.equalsIgnoreCase("Yes"));
            }
                case 3:{
                    System.out.println("Welcome to Enrollment Management");
                    do{
                        System.out.println("choose one of the option below and press corresponding no\n" +
                                "1 Enroll a new student\n" +
                                "2 View enrollments for a student\n" +
                                "3 Update enrollment status\n" +
                                "4 Back to Main Menu");


                        int input = sc.nextInt();
                        switch (input) {
                            case 1: {
                                System.out.println("Add Enrollment Info" + "Enrollment Id");
                                int id = sc.nextInt();
                                System.out.println("Student Id");
                                int studentId = sc.nextInt();
                                System.out.println("Course Id");
                                int courseId = sc.nextInt();
                                System.out.println("Duration in Weeks");
                                String enrollmentDate = sc.next();
                                System.out.println("status");
                                String status = sc.next();
                                System.out.println(Enrollment.addNewEnrollment(id,studentId,courseId,enrollmentDate,status));
                                break;
                            }


                            case 2: {
                                System.out.println("Enter student id for which enrollment info is needed" + "Student Id=");
                                int studentId = sc.nextInt();
                                Enrollment.viewEnrollmentOFStudent(studentId);
                                break;

                            }
                            case 3: {
                                System.out.println("Enter enrollment id and status to update enrollment status\n"+"enter id");
                                int id = sc.nextInt();
                                System.out.println("enter status");
                                String status = sc.next();
                                Enrollment.updateEnollmentStatus(id,status);
                                break;
                            }

                        }
                        System.out.println("want to go back to course menu?Enter Yes or No");
                        choice = sc.next();
                    } while(choice.equalsIgnoreCase("Yes"));
                }
           }
            System.out.println("Want to exit program? Entry Yes or No");

            choice = sc.next();
        } while (choice.equalsIgnoreCase("No"));
    }
}


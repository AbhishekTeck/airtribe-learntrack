package com.abhishek.learntrack.entity;

public class Course {

    private final int id;
    private String courseName;
    private String description;
    private int durationInWeeks;
    private Boolean active;

    public Course(int id,String courseName,String description,int durationInWeeks,Boolean active){

        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = active;


    }
    public void setCourseName(String courseName){
        this.courseName = courseName;  /* Course Name*/
    }
    public void setDescription(String description){
        this.description = description;
    }
    public void setDurationInWeeks(int durationInWeeks){
        this.durationInWeeks = durationInWeeks;
    }
    public void setActive(Boolean active){
        this.active = active;
    }

    public String getCourseName(){
        return courseName;
    }
    public String getDescription(){
        return description;
    }
    public int getId(){
        return id;
    }

    public int getDurationInWeeks(){
        return durationInWeeks;
    }
    public boolean getActive(){
        return active;
    }

}

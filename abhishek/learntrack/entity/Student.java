package com.abhishek.learntrack.entity;

public class Student extends Person{
    private final int id;
    private String batch;
    private boolean active;

    public Student(int id, String firstName, String lastName, String email, String batch, boolean active){
        super(firstName,lastName,email);
        this.id = id;
        this.batch = batch;
        this.active = active;
    }
    public void setBatch(String batch){
        this.batch = batch;

    }
    public void setActive(boolean active){
        this.active = active;

    }
    public int getID(){
        return id;
    }
    public String getBatch(){
        return batch;
    }
    public boolean isActive(){
        return active;
    }

}

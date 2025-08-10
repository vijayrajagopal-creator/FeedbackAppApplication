package com.example.FeedbackAppApplication.model;

public class Feedback {
    
    private String name;
    private String bookName;
    private String feedback;  

    public Feedback() {
    }

    public Feedback(String name, String bookName, String feedback) {
        this.name = name;
        this.bookName = bookName;
        this.feedback = feedback;
    }
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getBookName() {
        return bookName;
    }
    
    public void setBookName(String bookName) {
        this.bookName = bookName;
    }
    public String getFeedback() {
        return feedback;
    }
    
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
    
    @Override
    public String toString() {
        return "Feedback{" +
                "name='" + name + '\'' +
                ", bookName='" + bookName + '\'' +
                ", feedback='" + feedback + '\'' +
                '}';
    }
}
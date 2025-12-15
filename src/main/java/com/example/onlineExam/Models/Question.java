package com.example.onlineExam.Models;

public class Question {
    private final String question;
    private final String[] options;
    private final int correctOptionNumber;

    public Question(String question, String[] options, int correctOptionNumber){
        this.question= question;
        this.options= options;
        this.correctOptionNumber= correctOptionNumber;
    }

    public String getQuestion() {return question;}
    public String[] getOptions() {return options;}
    public int getCorrectOptionNumber() {return correctOptionNumber;}
}
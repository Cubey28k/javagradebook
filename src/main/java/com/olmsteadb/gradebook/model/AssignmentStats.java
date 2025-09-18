package com.olmsteadb.gradebook.model;

public class AssignmentStats  {
    private double averageScore;
    private int highestScore;
    private int lowestScore;
    private int submissions;
    private String assignmentName;

    //Constructor
    public AssignmentStats(double averageScore, int highestScore, int lowestScore, int submissions,
                           String assignmentName) {
        this.averageScore = averageScore;
        this.highestScore = highestScore;
        this.lowestScore = lowestScore;
        this.submissions = submissions;
        this.assignmentName = assignmentName;
    }

    //Getters
    public double getAverageScore() {
        return averageScore;
    }
    public int getHighestScore() {
        return highestScore;
    }
    public int getLowestScore() {
        return lowestScore;
    }
    public int getSubmissions() {
        return submissions;
    }
    public String getAssignmentName() {
        return assignmentName;
    }

}


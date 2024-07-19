package com.weber.cs3230.adminapp;

public class Intent {
    private String name;
    private final String dateAdded;
    private String answer;

    public Intent(String name, String answer, String dateAdded) {
        this.name = name;
        this.dateAdded = dateAdded;
        this.answer = answer;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDateAdded() {
        return dateAdded;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }
}

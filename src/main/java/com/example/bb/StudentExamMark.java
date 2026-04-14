package com.example.bb;

public class StudentExamMark {
    private String examName;
    private int mark;
    private String note;

    public StudentExamMark(String examName, int mark, String note) {
        this.examName = examName;
        this.mark = mark;
        this.note = note;
    }

    public String getExamName() {
        return examName;
    }

    public int getMark() {
        return mark;
    }

    public String getNote() {
        return note;
    }
}

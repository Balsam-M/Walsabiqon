package com.example.bb;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Exam {

    private final SimpleIntegerProperty studentId;
    private final SimpleStringProperty studentName;
    private final SimpleIntegerProperty examId;
    private final SimpleStringProperty partName ;
    private final SimpleDoubleProperty mark;

    public Exam(int studentId, String studentName, int examId,String partName, double mark) {
        this.studentId = new SimpleIntegerProperty(studentId);
        this.studentName = new SimpleStringProperty(studentName);
        this.examId = new SimpleIntegerProperty(examId);
        this.partName = new SimpleStringProperty(partName);
        this.mark = new SimpleDoubleProperty(mark);
    }

    public void setMark(double mark) {
        this.mark.set(mark);
    }

    public int getStudentId() {
        return studentId.get();
    }

    public SimpleIntegerProperty studentIdProperty() {
        return studentId;
    }

    public String getStudentName() {
        return studentName.get();
    }

    public SimpleStringProperty studentNameProperty() {
        return studentName;
    }

    public int getExamId() {
        return examId.get();
    }

    public SimpleIntegerProperty examIdProperty() {
        return examId;
    }

    public String getPartName() {
        return partName.get();
    }

    public SimpleStringProperty partNameProperty() {
        return partName;
    }

    public double getMark() {
        return mark.get();
    }

    public SimpleDoubleProperty markProperty() {
        return mark;
    }
}

package com.example.bb;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Student {
    private final SimpleIntegerProperty studentId;
    private final SimpleStringProperty studentName;
    private final SimpleStringProperty email;
    private final SimpleStringProperty birthDate;
    private final SimpleStringProperty teacherName;
    private final SimpleStringProperty address;
    private final SimpleStringProperty circleName;

    public Student(int studentId, String studentName, String email,String birthDate ,String address, String teacherName, String circleName) {
        this.studentId = new SimpleIntegerProperty(studentId);
        this.studentName = new SimpleStringProperty(studentName);
        this.email = new SimpleStringProperty(email);
        this.birthDate = new SimpleStringProperty(birthDate);
        this.address = new SimpleStringProperty(address);
        this.teacherName = new SimpleStringProperty(teacherName);
        this.circleName = new SimpleStringProperty(circleName);
    }


    public int getStudentId() { return studentId.get(); }
    public SimpleIntegerProperty studentIdProperty() { return studentId; }

    public String getStudentName() { return studentName.get(); }
    public SimpleStringProperty studentNameProperty() { return studentName; }

    public String getEmail() { return email.get(); }
    public SimpleStringProperty emailProperty() { return email; }
    public String getBirthDate() { return birthDate.get(); }
    public SimpleStringProperty birthDateProperty() { return birthDate; }

    public String getAddress() { return address.get(); }
    public SimpleStringProperty addressProperty() { return address; }

    public String getTeacherName() { return teacherName.get(); }
    public SimpleStringProperty teacherNameProperty() { return teacherName; }

    public String getCircleName() { return circleName.get(); }
    public SimpleStringProperty circleNameProperty() { return circleName; }




}

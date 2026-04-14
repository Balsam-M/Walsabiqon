package com.example.bb;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Teacher {

    private final SimpleIntegerProperty teacherId;
    private final SimpleStringProperty teacherName;
    private final SimpleStringProperty email;
    private final SimpleStringProperty birthDate;
    private final SimpleStringProperty address;
    private final SimpleStringProperty circleName;

    public Teacher(int teacherId, String teacherName, String email,String birthDate ,String address, String circleName) {
        this.teacherId = new SimpleIntegerProperty(teacherId);
        this.teacherName = new SimpleStringProperty(teacherName);
        this.email = new SimpleStringProperty(email);
        this.birthDate = new SimpleStringProperty(birthDate);
        this.address = new SimpleStringProperty(address);
        this.circleName = new SimpleStringProperty(circleName);
    }

    public int getTeacherId() { return teacherId.get(); }
    public SimpleIntegerProperty teacherIdProperty() { return teacherId; }

    public String getTeacherName() { return teacherName.get(); }
    public SimpleStringProperty TeacherNameProperty() { return teacherName; }

    public String getEmail() { return email.get(); }
    public SimpleStringProperty emailProperty() { return email; }

    public String getBirthDate() { return birthDate.get(); }
    public SimpleStringProperty birthDateProperty() { return birthDate; }

    public String getAddress() { return address.get(); }
    public SimpleStringProperty addressProperty() { return address; }

    public String getCircleName() { return circleName.get(); }
    public SimpleStringProperty circleNameProperty() { return circleName; }

}

package com.example.bb;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Circle {
    private final SimpleIntegerProperty circleId;
    private final SimpleStringProperty circleName;
    private final SimpleStringProperty teacherName;
    private final SimpleStringProperty circleTime;
    private final SimpleIntegerProperty countStudents;

    public Circle(int circleId, String circleName, String teacherName,String circleTime,  int countStudent) {
        this.circleId = new SimpleIntegerProperty(circleId);
        this.circleName = new SimpleStringProperty(circleName);
        this.teacherName = new SimpleStringProperty(teacherName);
        this.circleTime = new SimpleStringProperty(circleTime);
        this.countStudents = new SimpleIntegerProperty(countStudent);
    }

    public int getCircleId() { return circleId.get(); }
    public SimpleIntegerProperty circleIdProperty() { return circleId; }

    public String getCircleName() { return circleName.get(); }
    public SimpleStringProperty circleNameProperty() { return circleName; }


    public String getTeacherName() { return teacherName.get(); }
    public SimpleStringProperty teacherNameProperty() { return teacherName; }

    public String getCircleTime() { return circleTime.get(); }
    public SimpleStringProperty circleTimeProperty() { return circleTime; }

    public int getCountStudents() { return countStudents.get(); }
    public SimpleIntegerProperty countStudentsProperty() { return countStudents; }




}

package com.example.bb;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;

public class MarkModel {
    private final SimpleIntegerProperty studentId;
    private final SimpleStringProperty studentName;
    private final SimpleStringProperty partName;
    private final SimpleIntegerProperty mark;

    public MarkModel(int studentId, String studentName, String partName, int mark) {
        this.studentId = new SimpleIntegerProperty(studentId);
        this.studentName = new SimpleStringProperty(studentName);
        this.partName = new SimpleStringProperty(partName);
        this.mark = new SimpleIntegerProperty(mark);
    }

    public SimpleIntegerProperty getStudentId() {
        return studentId;
    }

    public SimpleStringProperty getStudentName() {
        return studentName;
    }

    public SimpleStringProperty getPartName() {
        return partName;
    }

    public SimpleIntegerProperty getMark() {
        return mark;
    }

}

package com.example.bb;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class StudentModel {

        private final SimpleIntegerProperty studentId;
        private final SimpleStringProperty fullName;
        private final SimpleStringProperty email;
        private final SimpleStringProperty address;
        private final SimpleStringProperty bdate ;


        public StudentModel(int studentId, String fullName, String email, String address, String bdate) {
            this.studentId = new SimpleIntegerProperty(studentId);
            this.fullName = new SimpleStringProperty(fullName);
            this.email = new SimpleStringProperty(email);
            this.address = new SimpleStringProperty(address);
            this.bdate = new SimpleStringProperty(bdate);
        }

        // Getters
        public int getStudentId() {
            return studentId.get();
        }
       public String getFullName(){
            return fullName.get();
       }

        public String getEmail() {
            return email.get();
        }
        public String getAddress() {
            return address.get();
        }
       public String getBdate() {
            return bdate.get();
        }
    }


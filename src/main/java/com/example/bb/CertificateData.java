package com.example.bb;
public class CertificateData {
    private String studentName;
    private String part;
    private double mark;

    public CertificateData(String studentName, String part, double mark) {
        this.studentName = studentName;
        this.part = part;
        this.mark = mark;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getPart() {
        return part;
    }

    public double getMark() {
        return mark;
    }
}

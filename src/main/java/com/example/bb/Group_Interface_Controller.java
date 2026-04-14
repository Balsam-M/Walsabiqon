package com.example.bb;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import javax.swing.*;

public class Group_Interface_Controller implements Initializable {


    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextArea CircleMembers;

    @FXML
    private Text circle_name;

    @FXML
    private Button groups;

    @FXML
    private Button home;

    @FXML
    private Button more;

    @FXML
    private Text welcome;

    public void GroupsBtn(ActionEvent actionEvent) {
    }

    private void loadGroupStudents() {
        try {
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");

            // أولاً: الحصول على circleid الخاص بالطالب الحالي
            PreparedStatement pstmt = con.prepareStatement("SELECT circleid FROM students WHERE student_id = ?");
            pstmt.setInt(1, Session.currentUserId);
            ResultSet rs = pstmt.executeQuery();

            int circleId = -1;
            if (rs.next()) {
                circleId = rs.getInt("circleid");
            }

            rs.close();
            pstmt.close();

            if (circleId != -1) {
                // ثانياً: جلب أسماء الطلاب في نفس الحلقة
                PreparedStatement pstmt2 = con.prepareStatement("SELECT fname, lname FROM students WHERE circleid = ?");
                pstmt2.setInt(1, circleId);
                ResultSet rs2 = pstmt2.executeQuery();

                StringBuilder namesList = new StringBuilder();
                int counter = 1;
                while (rs2.next()) {
                    String fname = rs2.getString("fname");
                    String lname = rs2.getString("lname");
                    String fullName =fname+"  "+lname;
                    namesList.append(counter).append(". ").append(fullName).append("\n");
                    counter++;
                }

                rs2.close();
                pstmt2.close();
                con.close();

                CircleMembers.setText(namesList.toString());
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "خطأ أثناء تحميل بيانات المجموعة: " + e.getMessage());
        }
    }

    @FXML
    void HomeBtn(ActionEvent event) {
        String type = Session.userType;
        int id = Session.currentUserId;
        Stage currentStage=(Stage)home.getScene().getWindow();
        currentStage.close();

        try {
            if (type.equals("student")) {
                Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
                PreparedStatement pstmt = con.prepareStatement("SELECT memorizationid FROM students WHERE student_id = ?");
                pstmt.setInt(1, id);
                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    int memId = rs.getInt("memorizationid");
                    if(memId==1){
                        // تحميل الواجهة الجديدة
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/interface1.fxml"));
                        Parent root = loader.load();

                        // الحصول على الكونترولر الصحيح
                        Interface1 controller = loader.getController();

                        // تعيين البيانات
                        controller.setTeacherName(  Session.teacherName);
                        controller.setCircleName(  Session.circleName);
                        controller.setMemoName(  Session.planName);
                        controller.setWelcome( Session.studentName);

                        // عرض النافذة الجديدة
                        Stage newStage = new Stage();
                        newStage.setScene(new Scene(root));
                        newStage.show();
                    } else if (memId==2) {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/interface2.fxml"));
                        Parent root = loader.load();

                        // استخدام الكونترولر الخاص بالواجهة 2
                        Interface2 controller = loader.getController(); // <-- التصحيح هنا

                        controller.setTeacherName(  Session.teacherName);
                        controller.setCircleName(  Session.circleName);
                        controller.setMemoName(  Session.planName);
                        controller.setWelcome( Session.studentName);

                        Stage newStage = new Stage();
                        newStage.setScene(new Scene(root));
                        newStage.show();
                    } else if (memId==3) {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/interface3.fxml"));
                        Parent root = loader.load();

                        // استخدام الكونترولر الخاص بالواجهة 3
                        Interface3 controller = loader.getController(); // <-- التصحيح هنا

                        controller.setTeacherName(Session.teacherName);
                        controller.setCircleName(Session.circleName);
                        controller.setMemoName(Session.planName);
                        controller.setWelcome( Session.studentName);

                        Stage newStage = new Stage();
                        newStage.setScene(new Scene(root));
                        newStage.show();

                    } else {
                        JOptionPane.showMessageDialog(null, "لم يتم العثور على واجهة مناسبة لهذا الطالب.");
                        return;
                    }

                }

                rs.close();
                pstmt.close();
                con.close();
            }


        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "خطأ أثناء فتح الشاشة الرئيسية: " + e.getMessage());
        }

    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        loadGroupStudents();
    }



}
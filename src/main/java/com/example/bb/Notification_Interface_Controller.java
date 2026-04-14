package com.example.bb;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import javax.swing.*;


public class Notification_Interface_Controller implements Initializable {
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextArea duaa_txt;


    @FXML
    private Button home;



    @FXML
    private TextArea notification_txt;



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
                        Interface2 controller = loader.getController();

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
                        Interface3 controller = loader.getController();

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

    public void loadGeneralNotifications() {
        String sql = "SELECT message, created_at FROM general_notifications ORDER BY created_at DESC";

        try (Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/postgres",
                "postgres",
                "123456");
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            StringBuilder allMessages = new StringBuilder();

            while (rs.next()) {
                String msg = rs.getString("message");
                Timestamp createdAt = rs.getTimestamp("created_at");
                allMessages.append("📅 ")
                        .append(createdAt.toLocalDateTime().toLocalDate())
                        .append(": ")
                        .append(msg)
                        .append("\n\n");
            }

            if (notification_txt != null) {
                notification_txt.setText(allMessages.toString());
            }

        } catch (SQLException e) {
            showError("خطأ في تحميل الإشعارات العامة: " + e.getMessage());
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                null,
                message,
                "خطأ",
                JOptionPane.ERROR_MESSAGE
        );
    }


   public static void showNotificationById(int notificationId) {
       try {
           Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
           String sql = "SELECT message FROM general_notifications WHERE id = ?";
           PreparedStatement pstmt = con.prepareStatement(sql);
           pstmt.setInt(1, notificationId);
           ResultSet rs = pstmt.executeQuery();

           if (rs.next()) {
               String message = rs.getString("message");
               JOptionPane.showMessageDialog(null, message, "إشعار", JOptionPane.INFORMATION_MESSAGE);
           }

           rs.close();
           pstmt.close();
           con.close();
       } catch (Exception e) {
           e.printStackTrace();
       }

   }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadGeneralNotifications();

    }
}
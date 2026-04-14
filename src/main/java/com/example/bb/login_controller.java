package com.example.bb;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import javax.swing.*;


public class login_controller implements Initializable {


    public TextField textField;
    @FXML
        private ResourceBundle resources;

        @FXML
        private URL location;

        @FXML
        private Button Login;

       @FXML
      private PasswordField PasswordText;

        @FXML
        private TextField visiblePassword;

        @FXML
        private TextField ssdText;

        @FXML
        private Button arrow;

        @FXML
        private Button forgotpass;

        @FXML
        private Button see;


        private boolean isVisible=false;


       private static final int adminId=420137481 ;
       private static final String adminPassword= "123456";



    @FXML
    void seePassword(ActionEvent event) {
        isVisible = !isVisible;

        visiblePassword.setVisible(isVisible);
        visiblePassword.setManaged(isVisible);

        PasswordText.setVisible(!isVisible);
        PasswordText.setManaged(!isVisible);
    }
    public void togglePasswordVisibility(MouseEvent mouseEvent) {

        if (isVisible) {
            // إخفاء النص - عرض PasswordField
            PasswordText.setText(textField.getText());
            PasswordText.setVisible(true);
            PasswordText.setManaged(true);

            textField.setVisible(false);
            textField.setManaged(false);
        } else {
            // إظهار النص - عرض TextField
            textField.setText(   PasswordText.getText());
            textField.setVisible(true);
            textField.setManaged(true);

            PasswordText.setVisible(false);
            PasswordText.setManaged(false);
        }
        isVisible = !isVisible;
    }

        @FXML
        void BackArrow(ActionEvent event) {
            Stage currentStage=(Stage)arrow.getScene().getWindow();
            currentStage.close();
            try {
                // تحميل الشاشة السابقة (مثلاً login.fxml)
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/beginnings.fxml"));
                Parent Root = loader.load();
                Stage mainStage= new Stage();
                Scene scene = new Scene(Root);
                mainStage.setScene(scene);
                mainStage.show();
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "حدث خطأ أثناء العودة إلى الشاشة السابقة.");
            }
        }

        @FXML
        void ForgotPassBtn(ActionEvent event) {
            Session.currentUserId =  Integer.parseInt(ssdText.getText());
            Stage currentStage=(Stage)forgotpass.getScene().getWindow();
            currentStage.close();
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/forgot.fxml"));
                Parent Root = loader.load();
                Stage mainStage= new Stage();
                Scene scene = new Scene(Root);
                mainStage.setScene(scene);
                mainStage.show();
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "حدث خطأ أثناء الانتقال.");
            }
        }

    @FXML
          void Login(ActionEvent event) {
        int id = Integer.parseInt(ssdText.getText());
        String password = PasswordText.getText();
        if (id==adminId && password.equals(adminPassword)) {
            openAdminInterface();
            return;
        }
        try (Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {

            // 1. التحقق من المعلمة
            String teacherSql = "SELECT t.fname AS teacher_name, c.c_name AS circle_name, c.chour AS circle_time " +
                    "FROM teacher t " +
                    "JOIN circle c ON t.circleid = c.circleid " +
                    "WHERE t.teacher_id = ? AND t.password = ?";
            try (PreparedStatement teacherStmt = con.prepareStatement(teacherSql)) {
                teacherStmt.setInt(1, id);
                teacherStmt.setString(2, password);
                ResultSet rs = teacherStmt.executeQuery();

                if (rs.next()) {
                    // تسجيل الدخول كـ معلمة
                    Session.currentUserId = id;
                    Session.userType = "teacher";
                    Session.teacherName = rs.getString("teacher_name");
                    Session.circleName = rs.getString("circle_name");
                    Session.circleTime = rs.getString("circle_time");
                    openInterface("/com/example/bb/teacher_interface1.fxml");
                    return;
                }
            }

            // 2. التحقق من الطالب
            String studentSql = "SELECT s.fname, s.memorizationid, " +
                    "t.fname AS teacher_name, c.c_name AS circle_name, m.m_name AS memorization_name " +
                    "FROM students s " +
                    "JOIN circle c ON s.circleid = c.circleid " +
                    "JOIN teacher t ON t.teacher_id = s.teacher_id " +
                    "JOIN memorization_system m ON s.memorizationid = m.memorizationid " +
                    "WHERE s.student_id = ? AND s.password = ?";
            try (PreparedStatement studentStmt = con.prepareStatement(studentSql)) {
                studentStmt.setInt(1, id);
                studentStmt.setString(2, password);
                ResultSet rs = studentStmt.executeQuery();

                if (rs.next()) {
                    // تسجيل الدخول كـ طالب
                    Session.currentUserId = id;
                    Session.userType = "student";
                    Session.studentName = rs.getString("fname");
                    Session.teacherName = rs.getString("teacher_name");
                    Session.circleName = rs.getString("circle_name");
                    Session.planName = rs.getString("memorization_name");
                    int memoId = rs.getInt("memorizationid");

                    // تحديد الواجهة حسب خطة الحفظ
                    String fxmlPath = "";
                    if (memoId == 1) fxmlPath = "/com/example/bb/interface1.fxml";
                    else if (memoId == 2) fxmlPath = "/com/example/bb/interface2.fxml";
                    else if (memoId == 3) fxmlPath = "/com/example/bb/interface3.fxml";

                    openInterface(fxmlPath);
                    return;
                }
            }

            // لا يوجد مستخدم مطابق
            JOptionPane.showMessageDialog(null, "رقم الهوية أو كلمة السر غير صحيحة", "خطأ", JOptionPane.ERROR_MESSAGE);

        } catch (SQLException | IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "حدث خطأ: " + e.getMessage(), "خطأ", JOptionPane.ERROR_MESSAGE);
        }
    }


    // 🔄 دالة مساعدة لتحميل الواجهة
    private void openInterface(String fxmlPath) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
        Parent root = loader.load();

        // تمرير الاسم إذا طالب
        if (Session.userType.equals("student")) {
            if (fxmlPath.contains("interface1")) {
                Interface1 controller = loader.getController();
                controller.setWelcome(Session.studentName);
                controller.setTeacherName(Session.teacherName);
                controller.setCircleName(Session.circleName);
                controller.setMemoName(Session.planName);

            } else if (fxmlPath.contains("interface2")) {
                Interface2 controller = loader.getController();
                controller.setWelcome(Session.studentName);
                controller.setTeacherName(Session.teacherName);
                controller.setCircleName(Session.circleName);
                controller.setMemoName(Session.planName);

            } else if (fxmlPath.contains("interface3")) {
                Interface3 controller = loader.getController();
                controller.setWelcome(Session.studentName);
                controller.setTeacherName(Session.teacherName);
                controller.setCircleName(Session.circleName);
                controller.setMemoName(Session.planName);
            }
        } else if (Session.userType.equals("teacher")) {
            Teacher_Interface1_Controller controller = loader.getController();
            controller.setTeacherName(Session.teacherName);
            controller.setCircleName(Session.circleName);
            controller.setCircleTime(Session.circleTime);

        }

        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.show();

        // إغلاق نافذة تسجيل الدخول
        Stage loginStage = (Stage) ssdText.getScene().getWindow();
        loginStage.close();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
          visiblePassword.textProperty().bindBidirectional(PasswordText.textProperty());
    }



    private void openAdminInterface() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/maneger_interface.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("واجهة المدير");
            stage.setScene(new Scene(root));
            stage.show();

            // إغلاق نافذة تسجيل الدخول
            ((Stage) Login.getScene().getWindow()).close();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}

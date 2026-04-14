package com.example.bb;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;
import java.util.Random;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.fxml.Initializable;
import javafx.stage.Stage;
import javax.mail.PasswordAuthentication;
import javax.mail.Message;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.swing.*;

public class forgot_controller implements Initializable {
                @FXML
                private ResourceBundle resources;

                @FXML
                private URL location;

                @FXML
                private Button arrow;

                @FXML
                private TextField emailText;

                @FXML
                private Button send_email;


        @FXML
        void BackArrow(ActionEvent event) {
                Stage currentStage=(Stage)arrow.getScene().getWindow();
                currentStage.close();
                try {
                        // تحميل الشاشة السابقة (مثلاً login.fxml)
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/login.fxml"));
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
    void  SendEmail(ActionEvent event) {
        String email = emailText.getText().trim();

        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(null, "الرجاء إدخال البريد الإلكتروني.");
            return;
        }

        try (Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {
            String role = null;
            String sqlTeacher = "SELECT * FROM teacher WHERE email = ?";
            PreparedStatement stmtTeacher = con.prepareStatement(sqlTeacher);
            stmtTeacher.setString(1, email);
            ResultSet rsTeacher = stmtTeacher.executeQuery();

            if (rsTeacher.next()) {
                role = "teacher";
            } else {
                // إذا لم يوجد في المعلمات نبحث في الطلاب
                String sqlStudent = "SELECT * FROM students WHERE email = ?";
                PreparedStatement stmtStudent = con.prepareStatement(sqlStudent);
                stmtStudent.setString(1, email);
                ResultSet rsStudent = stmtStudent.executeQuery();
                if (rsStudent.next()) {
                    role = "student";
                }
            }

            if (role != null) {
                // توليد كود التحقق
                Random random = new Random();
                String code = String.valueOf(1000 + random.nextInt(9000));

                final String username = "walsabiqon@gmail.com";
                final String password = "gmxyntcxqcnkyser";

                Properties props = new Properties();
                props.put("mail.smtp.auth", "true");
                props.put("mail.smtp.starttls.enable", "true");
                props.put("mail.smtp.host", "smtp.gmail.com");
                props.put("mail.smtp.port", "587");

                javax.mail.Session mailSession = javax.mail.Session.getInstance(props, new javax.mail.Authenticator() {
                    @Override
                    protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(username, password);
                    }
                });

                Message message = new MimeMessage(mailSession);
                message.setFrom(new InternetAddress(username));
                message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email));
                message.setSubject("رمز التحقق لإعادة تعيين كلمة المرور");
                message.setText("رمز التحقق الخاص بك هو: " + code);

                Transport.send(message);

                // تخزين البيانات في Session
                Session.verificationCode = code;
                Session.verificationEmail = email;
                Session.userType = role; // teacher أو student

                // فتح شاشة التحقق
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/verifyE.fxml"));
                Parent root = loader.load();
                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.show();

                // إغلاق النافذة الحالية
                Stage currentStage = (Stage) emailText.getScene().getWindow();
                currentStage.close();

            } else {
                JOptionPane.showMessageDialog(null, "البريد غير موجود في قاعدة البيانات.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "فشل إرسال البريد: " + e.getMessage());
        }
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
    }

}


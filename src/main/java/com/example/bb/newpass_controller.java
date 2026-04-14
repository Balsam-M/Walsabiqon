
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
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;


public class newpass_controller implements Initializable {
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button arrow;

    @FXML
    private TextField confirmpass_Text;

    @FXML
    private TextField newpass_text;

    @FXML
    private Button save_pass;

    private String email;

    @FXML
    void BackArrow(ActionEvent event) {
        Stage currentStage=(Stage)arrow.getScene().getWindow();
        currentStage.close();
        try {
            // تحميل الشاشة السابقة (مثلاً login.fxml)
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/verifyE.fxml"));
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

public void setEmail(String email){
        this.email=email;
}
    @FXML
    void savenewpass(ActionEvent event) {
        String newPassword = newpass_text.getText();
        String confirmPassword = confirmpass_Text.getText();

        if (!newPassword.equals(confirmPassword)) {
            showAlert(Alert.AlertType.ERROR, "كلمة المرور غير متطابقة");
            return;
        }

        if (newPassword.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "يرجى إدخال كلمة مرور جديدة");
            return;
        }

        updatePasswordInDatabase(Session.currentUserId, newPassword);

        Stage currentStage=(Stage)save_pass.getScene().getWindow();
        currentStage.close();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/login.fxml"));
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

    private void updatePasswordInDatabase(int id, String newPassword) {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String dbUser = "postgres";
        String dbPassword = "123456";

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword)) {


            // أولاً: معرفة إذا كان الرقم لطالبة أو مشرفة
            PreparedStatement stmtCheckStudent = conn.prepareStatement("SELECT * FROM students WHERE student_id = ?");
            stmtCheckStudent.setInt(1, id);
            ResultSet rsStudent = stmtCheckStudent.executeQuery();

            if (rsStudent.next()) {
                Session.userType = "student";
            } else {
                PreparedStatement stmtCheckSupervisor = conn.prepareStatement("SELECT * FROM teacher WHERE teacher_id = ?");
                stmtCheckSupervisor.setInt(1, id);
                ResultSet rsSupervisor = stmtCheckSupervisor.executeQuery();

                if (rsSupervisor.next()) {
                    Session.userType = "teacher";
                }
            }

            if (Session.userType.equals("student")) {
                PreparedStatement stmtUpdate = conn.prepareStatement("UPDATE students SET password = ? WHERE student_id = ?");
                stmtUpdate.setString(1, newPassword);
                stmtUpdate.setInt(2, id);
                stmtUpdate.executeUpdate();
                showAlert(Alert.AlertType.INFORMATION, "تم تحديث كلمة المرور بنجاح للطالبة");
            } else if (Session.userType.equals("teacher")) {
                PreparedStatement stmtUpdate = conn.prepareStatement("UPDATE teacher SET password = ? WHERE teacher_id = ?");
                stmtUpdate.setString(1, newPassword);
                stmtUpdate.setInt(2, id);
                stmtUpdate.executeUpdate();
                showAlert(Alert.AlertType.INFORMATION, "تم تحديث كلمة المرور بنجاح للمشرفة");
            } else {
                showAlert(Alert.AlertType.ERROR, "لم يتم العثور على المستخدم");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "خطأ في الاتصال بقاعدة البيانات");
        }
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setContentText(message);
        alert.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}





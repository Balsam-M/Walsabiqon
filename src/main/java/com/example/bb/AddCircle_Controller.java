package com.example.bb;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;

public class AddCircle_Controller implements Initializable {
        @FXML
        private ResourceBundle resources;

        @FXML
        private URL location;

        @FXML
        private TextField CircleId_Text;

        @FXML
        private TextField CircleTime_Text;

        @FXML
        private Button add;

        @FXML
        private Button arrow;

        @FXML
        private TextField circleName_Text;

        @FXML
        void BackArrow(ActionEvent event) {
            Stage currentStage=(Stage)arrow.getScene().getWindow();
            currentStage.close();
            try {
                // تحميل الشاشة السابقة (مثلاً login.fxml)
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/maneger_interface.fxml"));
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
        void addCircle(ActionEvent event) {
            String idText = CircleId_Text.getText().trim();
            String name = circleName_Text.getText().trim();
            String t = CircleTime_Text.getText().trim();
            Time time= Time.valueOf(t);

            if (idText.isEmpty() || name.isEmpty() || t.isEmpty()) {
                JOptionPane.showMessageDialog(null, "يرجى تعبئة جميع الحقول.");
                return;
            }

            int circleId;
            try {
                circleId = Integer.parseInt(idText);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "رقم الحلقة يجب أن يكون رقمًا.");
                return;
            }

            try (Connection conn = DBConnection.getConnection()) {
                String sql = "INSERT INTO circle (circleid, c_name, chour, numberof_student) VALUES (?, ?, ?, 0)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, circleId);
                stmt.setString(2, name);
                stmt.setTime(3, time);

                int rows = stmt.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(null, "تمت إضافة الحلقة بنجاح.");

                    // إغلاق النافذة والعودة
                    ((Stage)((Node) event.getSource()).getScene().getWindow()).close();
                } else {
                    JOptionPane.showMessageDialog(null, "فشل في إضافة الحلقة.");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "خطأ في قاعدة البيانات: " + e.getMessage());
            }
            Stage currentStage = (Stage) add.getScene().getWindow();
            currentStage.close();
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("maneger_interface.fxml"));
                Parent root = fxmlLoader.load();
                Stage stage = new Stage();
                stage.setTitle("ادارة والسابقون");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}

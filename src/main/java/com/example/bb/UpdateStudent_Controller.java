package com.example.bb;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;


public class UpdateStudent_Controller implements Initializable {
        @FXML
        private ResourceBundle resources;

        @FXML
        private URL location;

        @FXML
        private TextField addressText;

        @FXML
        private Button arrow;

        @FXML
        private TextField dateText;

        @FXML
        private TextField emailText;

        @FXML
        private TextField fnameText;

        @FXML
        private TextField idText;

        @FXML
        private TextField lnameText;

        @FXML
        private PasswordField passwordText;

        @FXML
        private Button stu_update;

          private Student student;

    @FXML
        void backArrow(ActionEvent event) {
            Stage currentStage = (Stage) arrow.getScene().getWindow();
            currentStage.close();
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/maneger_interface.fxml"));
                Parent Root = loader.load();
                Stage mainStage = new Stage();
                Scene scene = new Scene(Root);
                mainStage.setScene(scene);
                mainStage.show();
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "حدث خطأ أثناء العودة إلى الشاشة السابقة.");
            }
        }




@FXML
void saveUpdate(ActionEvent event) {
    int studentId = Integer.parseInt(idText.getText());
    String firstName = fnameText.getText();
    String lastName = lnameText.getText();
    String email = emailText.getText();
    String address = addressText.getText();
    LocalDate birthDate = LocalDate.parse(dateText.getText());
    String password = passwordText.getText();

    try (Connection conn = DBConnection.getConnection()) {
        String sql = "UPDATE students SET student_id = ?, fname = ?, lname = ?, email = ?, address = ?, b_date = ?, password = ? WHERE student_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, studentId);
        ps.setString(2, firstName);
        ps.setString(3, lastName);
        ps.setString(4, email);
        ps.setString(5, address);
        ps.setDate(6, Date.valueOf(birthDate));
        ps.setString(7, password);
        ps.setInt(8, studentId);

        ps.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }

    // إغلاق النافذة
    Stage stage = (Stage) stu_update.getScene().getWindow();
    stage.close();

    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/maneger_interface.fxml"));
        Parent Root = loader.load();
        Stage mainStage = new Stage();
        Scene scene = new Scene(Root);
        mainStage.setScene(scene);
        mainStage.show();
    } catch (IOException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "حدث خطأ أثناء الانتقال.");
    }
}



    private int studentId;
    public void setStudentId(int studentId) {
        this.studentId = studentId;
        loadStudentData();
    }

    private void loadStudentData() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT student_id,fname,lname,address,email,b_date,password FROM students WHERE student_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                idText.setText(rs.getString("student_id"));
                fnameText.setText(rs.getString("fname"));
                lnameText.setText(rs.getString("lname"));
                emailText.setText(rs.getString("email"));
                addressText.setText(rs.getString("address"));
                dateText.setText(String.valueOf(rs.getDate("b_date").toLocalDate()));
                passwordText.setText(rs.getString("password"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }




    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}

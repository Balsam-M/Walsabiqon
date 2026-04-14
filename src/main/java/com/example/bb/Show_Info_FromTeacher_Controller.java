package com.example.bb;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javax.swing.*;

public class Show_Info_FromTeacher_Controller implements Initializable {
        @FXML
        private ResourceBundle resources;

        @FXML
        private URL location;

        @FXML
        private Button arrow;

    @FXML
    private TableView<StudentModel> showTable;

        @FXML
        private TableColumn<StudentModel, String> student_addr;

        @FXML
        private TableColumn<StudentModel, String> student_bdate;

        @FXML
        private TableColumn<StudentModel, String> student_email;

        @FXML
        private TableColumn<StudentModel, Integer> student_id;

        @FXML
        private TableColumn<StudentModel, String> student_name;

        @FXML
        void backArrow(ActionEvent event) {
            Stage currentStage=(Stage)arrow.getScene().getWindow();
            currentStage.close();
            try {
                // تحميل الشاشة السابقة (مثلاً login.fxml)
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/teacher_interface1.fxml"));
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



    private int getCircleIdFromSession() {
        int circleId = -1;
        String sql = "SELECT circleid FROM circle WHERE c_name = ?";

        try (Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, Session.circleName);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                circleId = rs.getInt("circleid");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return circleId;
    }

    private void loadStudentsByCircle() {
        int circleId = getCircleIdFromSession();
        if (circleId == -1) {
            System.out.println("لم يتم العثور على رقم الحلقة.");
            return;
        }

        String sql = "SELECT student_id, fname, lname, email, address,b_date FROM students WHERE circleid = ?";

        try (Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, circleId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("student_id");
                String fname = rs.getString("fname") != null ? rs.getString("fname") : "";
                String lname = rs.getString("lname") != null ? rs.getString("lname") : "";
                String fullName = fname + " " + lname;
                String email = rs.getString("email");
                String address = rs.getString("address");
                Date date = rs.getDate("b_date");
                String birthdate = date != null ?
                        date.toLocalDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")):"غير معرف";

                showTable.getItems().add(new StudentModel(id, fullName,email, address, birthdate));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }




    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        student_id.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        student_name.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        student_email.setCellValueFactory(new PropertyValueFactory<>("email"));
        student_addr.setCellValueFactory(new PropertyValueFactory<>("address"));
       student_bdate.setCellValueFactory(new PropertyValueFactory<>("bdate"));
        loadStudentsByCircle();

    }
}

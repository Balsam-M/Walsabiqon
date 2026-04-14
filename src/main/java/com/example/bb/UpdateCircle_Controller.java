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
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;

public class UpdateCircle_Controller implements Initializable {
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
        void addCircle(ActionEvent event) {
            int circleId = Integer.parseInt(CircleId_Text.getText());
            String circleName = circleName_Text.getText();
            String t = CircleTime_Text.getText().trim();
            Time time= Time.valueOf(t);


            try (Connection conn = DBConnection.getConnection()) {
                String sql = "UPDATE circle SET circleid = ?, c_name = ?, chour = ?, numberof_student = ? WHERE circleid = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, circleId);
                ps.setString(2, circleName);
                ps.setTime(3,time);
                ps.setInt(4, 0);
                ps.setInt(5, circleId);


                ps.executeUpdate();

            } catch (SQLException e) {
                e.printStackTrace();
            }

            // إغلاق النافذة
            Stage stage = (Stage) add.getScene().getWindow();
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



    private int circleId;
    public void setCircleId(int circleId) {
        this.circleId = circleId;
        loadCircleData();
    }

    private void loadCircleData() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT circleid,c_name,chour FROM circle WHERE circleid = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, circleId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                CircleId_Text.setText(rs.getString("circleid"));
                circleName_Text.setText(rs.getString("c_name"));
                CircleTime_Text.setText(rs.getString("chour"));

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}

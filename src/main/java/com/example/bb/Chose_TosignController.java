package com.example.bb;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import javax.swing.*;

public class Chose_TosignController implements Initializable {

        @FXML
        private ResourceBundle resources;

        @FXML
        private URL location;

        @FXML
        private Button arrow;

        @FXML
        private Button stu;

        @FXML
        private Button teach;

        @FXML
        void BackArrow(javafx.event.ActionEvent event) {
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
        void StudentBtn(ActionEvent event) {
            Stage currentStage=(Stage)arrow.getScene().getWindow();
            currentStage.close();
            try {
                // تحميل الشاشة السابقة (مثلاً login.fxml)
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/memo_chose.fxml"));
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
        void TeaherBtn(ActionEvent event) {
            Stage currentStage=(Stage)arrow.getScene().getWindow();
            currentStage.close();
            try {
                // تحميل الشاشة السابقة (مثلاً login.fxml)
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/tech_signup.fxml"));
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


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}


package com.example.bb;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import javax.swing.*;


public class memo_chose_controller implements Initializable {

        @FXML
        private ResourceBundle resources;

        @FXML
        private URL location;

        @FXML
        private Button arrow;

        @FXML
        private Button firstMemo;

        @FXML
        private Button secondMemo;

        @FXML
        private Button thirdMemo;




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
       public void FirstSystem(ActionEvent event) {
            openStudentSignup(1); // 1 هو memorizationid للنظام الأول
                Stage currentStage=(Stage)arrow.getScene().getWindow();
                currentStage.close();
                try {
                        // تحميل الشاشة السابقة (مثلاً login.fxml)
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/stu_signup.fxml"));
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
       public void SecondSystem(ActionEvent event) {
            openStudentSignup(2);
                Stage currentStage=(Stage)arrow.getScene().getWindow();
                currentStage.close();
                try {
                        // تحميل الشاشة السابقة (مثلاً login.fxml)
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/stu_signup.fxml"));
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
       public void ThirdSystem(ActionEvent event) {
            openStudentSignup(3);
                Stage currentStage=(Stage)arrow.getScene().getWindow();
                currentStage.close();
                try {
                        // تحميل الشاشة السابقة (مثلاً login.fxml)
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/stu_signup.fxml"));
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



    private void openStudentSignup(int memorizationId) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/stu_signup.fxml"));
            Parent root = loader.load();

            // نقل memorizationid إلى شاشة التسجيل
            stu_signup_controller controller = loader.getController();
            controller.setMemorizationId(memorizationId);  // تعيين القيمة هنا

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

            ((Stage) firstMemo.getScene().getWindow()).close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

        @Override
        public void initialize(URL url, ResourceBundle resourceBundle) {

        }
}

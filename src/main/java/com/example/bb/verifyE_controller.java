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
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javax.swing.*;

public class verifyE_controller implements Initializable {
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField First_Number;

    @FXML
    private TextField Forth_Number;

    @FXML
    private TextField Second_Number;

    @FXML
    private TextField Third_Number;

    @FXML
    private Button arrow;

    @FXML
    private Button verify;

    @FXML
    void BackArrow(ActionEvent event) {
        Stage currentStage = (Stage) arrow.getScene().getWindow();
        currentStage.close();
        try {
            // تحميل الشاشة السابقة (مثلاً login.fxml)
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/forgot.fxml"));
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
    void VerifyEmail_Btn(ActionEvent event) {

        // جمع الأرقام الأربعة
        String enteredCode = First_Number.getText().trim()
                + Second_Number.getText().trim()
                + Third_Number.getText().trim()
                + Forth_Number.getText().trim();

        // التحقق من الكود الفارغ
        if (enteredCode.length() < 4) {
            JOptionPane.showMessageDialog(null, "الرجاء إدخال رمز التحقق الكامل.");
            return;
        }

        // مقارنة الكود مع الكود المرسل
        if (enteredCode.equals(Session.verificationCode)) {
            try {
                // فتح شاشة إعادة تعيين كلمة المرور
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/newpass.fxml"));
                Parent root = loader.load();

                // تمرير البريد الإلكتروني إلى شاشة إعادة التعيين إذا لزم
                newpass_controller controller = loader.getController();
                controller.setEmail(Session.verificationEmail);

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.show();

                // إغلاق شاشة التحقق
                Stage currentStage = (Stage) verify.getScene().getWindow();
                currentStage.close();
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "حدث خطأ أثناء فتح واجهة إعادة تعيين كلمة المرور.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "رمز التحقق غير صحيح. حاول مرة أخرى.");
        }
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }


}

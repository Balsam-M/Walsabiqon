package com.example.bb;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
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

import javax.swing.*;

public class teach_signup_controller implements Initializable {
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
    private TextField numberPartText;

    @FXML
    private TextField passwordText;

    @FXML
    private Button teach_sign;



        @FXML
        void backArrow(ActionEvent event) {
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
        void teacherSign(ActionEvent event) throws SQLException, IOException {
            Session.currentUserId =  Integer.parseInt(idText.getText());       // رقم المستخدم بعد نجاح تسجيل الدخول
            Session.userType = "teacher";     // أو "student
            Session. teacherName= fnameText.getText();
            String pass = passwordText.getText();
            Session.circleName = "";   // تخزين اسم الحلقة
            Session. circleTime = "";  // تخزين وقت الحلقة
            if (pass.length() <6 || pass.length() >8){
                JOptionPane.showMessageDialog(null, "كلمة السر يجب أن تكون من 6-8", "خطأ", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String findCircleSql = "SELECT circleid FROM circle WHERE circleid NOT IN (SELECT circleid FROM teacher WHERE circleid IS NOT NULL) LIMIT 1";
            String sql = "INSERT INTO teacher(teacher_id,fname,lname,email,address,b_date,password,circleid) VALUES (?, ?, ?, ?, ?, ?,?,?)";


            try {
                DriverManager.registerDriver(new org.postgresql.Driver());
                String connInfo = "jdbc:postgresql://localhost:5432/postgres";
                Connection con = DriverManager.getConnection(connInfo, "postgres", "123456");
                con.setAutoCommit(false);

                // إيجاد حلقة غير مستخدمة
                PreparedStatement findCircleStmt = con.prepareStatement(findCircleSql);
                ResultSet circleResult = findCircleStmt.executeQuery();

                Integer availableCircleId = null;
                if (circleResult.next()) {
                    availableCircleId = circleResult.getInt("circleid");
                } else {
                    JOptionPane.showMessageDialog(null, "لا توجد حلقات متاحة حالياً.", "خطأ", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String getCircleDetailsSql = "SELECT c_name, chour FROM circle WHERE circleid = ?";
                PreparedStatement getCircleDetailsStmt = con.prepareStatement(getCircleDetailsSql);
                getCircleDetailsStmt.setInt(1, availableCircleId);  // تمرير الـ circle_id
                ResultSet circleDetailsResult = getCircleDetailsStmt.executeQuery();


                if (circleDetailsResult.next()) {
                    Session.circleName = circleDetailsResult.getString("c_name");
                    Session.circleTime = circleDetailsResult.getString("chour");
                } else {
                    Session. circleName = "لم يتم العثور على اسم الحلقة";
                    Session.circleTime = "لم يتم العثور على وقت الحلقة";
                }
                circleDetailsResult.close();
                // تجهيز الإدخال
                PreparedStatement pstmt = con.prepareStatement(sql);
                pstmt.setInt(1, Integer.parseInt(idText.getText()));
                pstmt.setString(2, fnameText.getText());
                pstmt.setString(3, lnameText.getText());
                pstmt.setString(4, emailText.getText());
                pstmt.setString(5, addressText.getText());
                DateTimeFormatter formatterT = DateTimeFormatter.ofPattern("HH:mm:ss");
                LocalTime time = LocalTime.parse(  Session.circleTime, formatterT);
                String formattedtime = time.format(formatterT);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate birthdate = LocalDate.parse(dateText.getText(), formatter);
                pstmt.setDate(6, java.sql.Date.valueOf(birthdate));
                pstmt.setString(7, passwordText.getText());
                pstmt.setInt(8, availableCircleId);  // ربط الحلقة بالمعلمة


                int rowsAffected = pstmt.executeUpdate();
                con.commit();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(null, "تمت إضافتك وربطك بحلقة بنجاح", "نجاح", JOptionPane.INFORMATION_MESSAGE);
                }

                pstmt.close();
                con.close();

            /*    // الانتقال لواجهة المعلمة
                Stage currentStage = (Stage) teach_sign.getScene().getWindow();
                currentStage.close();
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/teacher_interface1.fxml"));
                Parent root = loader.load();
                Stage mainStage = new Stage();
                Scene scene = new Scene(root);
                mainStage.setScene(scene);
                mainStage.show();*/

                Stage currentStage=(Stage)teach_sign.getScene().getWindow();
                currentStage.close();
                    // تحميل الشاشة السابقة (مثلاً login.fxml)
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/maneger_interface.fxml"));
                    Parent Root = loader.load();
                    Stage mainStage= new Stage();
                    Scene scene = new Scene(Root);
                    mainStage.setScene(scene);
                    mainStage.show();

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "خطأ في الاتصال بقاعدة البيانات: " + ex.getMessage(), "خطأ", JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "رقم غير صحيح في الحقول الرقمية", "خطأ", JOptionPane.ERROR_MESSAGE);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(null, "تنسيق تاريخ غير صحيح (يجب أن يكون yyyy-MM-dd)", "خطأ", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "حدث خطأ غير متوقع: " + ex.getMessage(), "خطأ", JOptionPane.ERROR_MESSAGE);
            }

            Stage currentStage=(Stage)teach_sign.getScene().getWindow();
            currentStage.close();
            // تحميل الشاشة السابقة (مثلاً login.fxml)
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/maneger_interface.fxml"));
            Parent Root = loader.load();
            Stage mainStage= new Stage();
            Scene scene = new Scene(Root);
            mainStage.setScene(scene);
            mainStage.show();

           /* Stage currentStage = (Stage) teach_sign.getScene().getWindow();
            currentStage.close();
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/teacher_interface1.fxml"));
                Parent root = loader.load();

                // استلام الـ Controller للشاشة الثانية
                Teacher_Interface1_Controller controller = loader.getController();

                // إرسال الاسم إلى الشاشة الثانية
                controller.setTeacherName(  Session.teacherName);
                controller.setCircleName(  Session.circleName);
                controller.setCircleTime(  Session.circleTime);


                Stage mainStage = new Stage();
                Scene scene = new Scene(root);
                mainStage.setScene(scene);
                mainStage.show();
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "حدث خطأ أثناء الانتقال إلى الشاشة التالية.");
            }*/



        }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}



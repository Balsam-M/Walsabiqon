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
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javax.swing.*;

public class More_Interface_Controller implements Initializable{
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField AddressText;

    @FXML
    private TextField EmailText;

    @FXML
    private TextField FNameText;

    @FXML
    private TextField LNameText1;

    @FXML
    private TextField PassText;

    @FXML
    private Button Save;

    @FXML
    private Button exit;

    @FXML
    private Button home;

    @FXML
    private Button logout;
    @FXML


    private void loadStudentData(int id) {
        String query = "SELECT fname, lname, email, address , password FROM students WHERE student_id = ?";
        try (Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
             PreparedStatement stmt = con.prepareStatement(query)) {
             stmt.setInt(1, id);
             ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                FNameText.setText(rs.getString("fname"));
                LNameText1.setText(rs.getString("lname"));
                EmailText.setText(rs.getString("email"));
                AddressText.setText(rs.getString("address"));
                PassText.setText(rs.getString("password"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadTeacherData(int id) {
        String query = "SELECT fname, lname, email, address, password FROM teacher WHERE teacher_id = ?";
        try (Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
             PreparedStatement stmt = con.prepareStatement(query)) {
             stmt.setInt(1, id);
             ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                FNameText.setText(rs.getString("fname"));
                LNameText1.setText(rs.getString("lname"));
                EmailText.setText(rs.getString("email"));
                AddressText.setText(rs.getString("address"));
                PassText.setText(rs.getString("password"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void ExitBtn(ActionEvent event) {
        int id = Session.currentUserId;
        String type = Session.userType;

        try (Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {
            con.setAutoCommit(false);

            if (type.equals("teacher")) {
                // فك الربط من جدول الحلقات
                try (PreparedStatement clearCircle = con.prepareStatement("UPDATE teacher SET circleid = NULL WHERE teacher_id = ?")) {
                    clearCircle.setInt(1, id);
                    clearCircle.executeUpdate();
                }

                // حذف المعلمة
                try (PreparedStatement deleteTeacher = con.prepareStatement("DELETE FROM teacher WHERE teacher_id = ?")) {
                    deleteTeacher.setInt(1, id);
                    deleteTeacher.executeUpdate();
                }

                JOptionPane.showMessageDialog(null, "تم حذف حساب المعلمة بنجاح.");

            } else if (type.equals("student")) {
                int circleId = -1;

                // جلب رقم الحلقة من جدول الطلاب
                try (PreparedStatement getCircleId = con.prepareStatement("SELECT circleid FROM students WHERE student_id = ?")) {
                    getCircleId.setInt(1, id);
                    ResultSet rs = getCircleId.executeQuery();
                    if (rs.next()) {
                        circleId = rs.getInt("circleid");
                    }
                    rs.close();
                }

                // حذف الطالب
                try (PreparedStatement deleteStudent = con.prepareStatement("DELETE FROM students WHERE student_id = ?")) {
                    deleteStudent.setInt(1, id);
                    deleteStudent.executeUpdate();
                }

                // تقليل عدد الطلاب في الحلقة إذا كان مرتبط بحلقة
                if (circleId != -1) {
                    try (PreparedStatement updateCount = con.prepareStatement(
                            "UPDATE circle SET numberof_student = numberof_student - 1 WHERE circleid = ?")) {
                        updateCount.setInt(1, circleId);
                        updateCount.executeUpdate();
                    }
                }

                JOptionPane.showMessageDialog(null, "تم حذف حساب الطالب بنجاح.");
            }

            con.commit();

            // إغلاق الشاشة
            Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            stage.close();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "حدث خطأ أثناء حذف الحساب: " + e.getMessage());
        }

    }



    @FXML
    void HomeBtn(ActionEvent event) {
        String type = Session.userType;
        int id = Session.currentUserId;
            Stage currentStage=(Stage)home.getScene().getWindow();
            currentStage.close();

        try {
            if (type.equals("teacher")) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/teacher_interface1.fxml"));
                Parent root = loader.load();

                // استلام الـ Controller للشاشة الثانية
                Teacher_Interface1_Controller controller = loader.getController();

                // إرسال الاسم إلى الشاشة الثانية
                controller.setTeacherName(  Session.teacherName);
                controller.setCircleName(  Session.circleName);
                controller.setCircleTime(  Session.circleTime);
                // عرض النافذة الجديدة
                Stage newStage = new Stage();
                newStage.setScene(new Scene(root));
                newStage.show();
            } else if (type.equals("student")) {
                Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
                PreparedStatement pstmt = con.prepareStatement("SELECT memorizationid FROM students WHERE student_id = ?");
                pstmt.setInt(1, id);
                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    int memId = rs.getInt("memorizationid");
                    if(memId==1){
                        // تحميل الواجهة الجديدة
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/interface1.fxml"));
                        Parent root = loader.load();

                        // الحصول على الكونترولر الصحيح
                        Interface1 controller = loader.getController();

                        // تعيين البيانات
                        controller.setTeacherName(  Session.teacherName);
                        controller.setCircleName(  Session.circleName);
                        controller.setMemoName(  Session.planName);
                        controller.setWelcome( Session.studentName);

                        // عرض النافذة الجديدة
                        Stage newStage = new Stage();
                        newStage.setScene(new Scene(root));
                        newStage.show();
                    } else if (memId==2) {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/interface2.fxml"));
                        Parent root = loader.load();

                        // استخدام الكونترولر الخاص بالواجهة 2
                        Interface2 controller = loader.getController(); // <-- التصحيح هنا

                        controller.setTeacherName(  Session.teacherName);
                        controller.setCircleName(  Session.circleName);
                        controller.setMemoName(  Session.planName);
                        controller.setWelcome( Session.studentName);

                        Stage newStage = new Stage();
                        newStage.setScene(new Scene(root));
                        newStage.show();
                    } else if (memId==3) {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/interface3.fxml"));
                        Parent root = loader.load();

                        // استخدام الكونترولر الخاص بالواجهة 3
                        Interface3 controller = loader.getController(); // <-- التصحيح هنا

                        controller.setTeacherName(Session.teacherName);
                        controller.setCircleName(Session.circleName);
                        controller.setMemoName(Session.planName);
                        controller.setWelcome( Session.studentName);

                        Stage newStage = new Stage();
                        newStage.setScene(new Scene(root));
                        newStage.show();

                    } else {
                        JOptionPane.showMessageDialog(null, "لم يتم العثور على واجهة مناسبة لهذا الطالب.");
                        return;
                    }

                }

                rs.close();
                pstmt.close();
                con.close();
            }


        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "خطأ أثناء فتح الشاشة الرئيسية: " + e.getMessage());
        }

    }

    @FXML
    void Logout(ActionEvent event) {
        Stage currentStage=(Stage)logout.getScene().getWindow();
        currentStage.close();
        try {
            // تحميل الشاشة السابقة (مثلاً login.fxml)
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/Beginnings.fxml"));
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
    void SaveUpdates(ActionEvent event) {
        String updateQuery;
        if (Session.userType.equals("student")) {
            updateQuery = "UPDATE students SET fname = ?, lname = ?, email = ?, address = ? , password =? WHERE student_id = ?";
        } else {
            updateQuery = "UPDATE teacher SET fname = ?, lname = ?, email = ?, address = ? , password=?  WHERE teacher_id = ?";
        }

        try (Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
             PreparedStatement stmt = con.prepareStatement(updateQuery)) {

            stmt.setString(1, FNameText.getText());
            stmt.setString(2, LNameText1.getText());
            stmt.setString(3, EmailText.getText());
            stmt.setString(4, AddressText.getText());
            stmt.setString(5, PassText.getText());
            stmt.setInt(6, Session.currentUserId);


            int rows = stmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "تم حفظ التعديلات بنجاح");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "خطأ أثناء حفظ التعديلات: " + e.getMessage());
        }
    }

@Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
    if (Session.userType.equals("student")) {
        loadStudentData(Session.currentUserId);
    } else if (Session.userType.equals("teacher")) {
        loadTeacherData(Session.currentUserId);
    }

    }
}


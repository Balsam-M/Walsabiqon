package com.example.bb;
import java.io.IOException;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.imageio.IIOParam;
import javax.swing.JOptionPane;
import java.net.URL;
import java.time.format.DateTimeParseException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class stu_signup_controller implements Initializable {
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
        private Button stu_sign;


        @FXML
        void backArrow(ActionEvent event) {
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

        private static int memorizationId;

        // دالة لتعيين memorizationid
        public static void setMemorizationId(int memorizationId) {
                stu_signup_controller.memorizationId = memorizationId;
        }


        @FXML
        public void studentsign(ActionEvent event) throws IOException {
                Session.currentUserId =  Integer.parseInt(idText.getText());       // رقم المستخدم بعد نجاح تسجيل الدخول
                Session.userType = "student";
                Session. circleName = "";
                Session. teacherName = "";
                Session. planName = "";
                Session.studentName =  fnameText.getText();
                String pass = passwordText.getText();
                if (pass.length() <6 || pass.length() >8){
                        JOptionPane.showMessageDialog(null, "كلمة السر يجب أن تكون من 6-8", "خطأ", JOptionPane.ERROR_MESSAGE);
                        return;
                }


                String sql = "INSERT INTO students(student_id, fname, lname, email, address, b_date, number_parts, memorizationid, password, circleid, teacher_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?)";

                try {
                        DriverManager.registerDriver(new org.postgresql.Driver());
                        String connInfo = "jdbc:postgresql://localhost:5432/postgres";
                        Connection con = DriverManager.getConnection(connInfo, "postgres", "123456");
                        con.setAutoCommit(false);
                        PreparedStatement pstmt = con.prepareStatement(sql);

                        // تعيين القيم للمعلمات
                        pstmt.setInt(1, Integer.parseInt(idText.getText()));
                        pstmt.setString(2, fnameText.getText());
                        pstmt.setString(3, lnameText.getText());
                        pstmt.setString(4, emailText.getText());
                        pstmt.setString(5, addressText.getText());

                        // تصحيح تنسيق التاريخ
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                        LocalDate birthdate = LocalDate.parse(dateText.getText(), formatter);
                        pstmt.setDate(6, java.sql.Date.valueOf(birthdate));

                        pstmt.setInt(7, Integer.parseInt(numberPartText.getText()));
                        pstmt.setInt(8, memorizationId);
                        pstmt.setString(9, passwordText.getText());

                        // 1. استعلام لاختيار حلقة تحتوي على أقل من 5 طلاب
                        String selectCircleSql = "SELECT circleid FROM circle WHERE (SELECT COUNT(*) FROM students WHERE circleid = circle.circleid) < 5 LIMIT 1";
                        PreparedStatement selectStmt = con.prepareStatement(selectCircleSql);
                        ResultSet rs = selectStmt.executeQuery();
                        int circleId = -1;

                        if (rs.next()) {
                                circleId = rs.getInt("circleid");  // حلقة متاحة للربط
                        }

                        if (circleId == -1) {
                                JOptionPane.showMessageDialog(null, "لا توجد حلقات متاحة للانضمام إليها.", "خطأ", JOptionPane.ERROR_MESSAGE);
                                return;
                        }

                        String selectTeacherSql = "SELECT teacher_id FROM teacher WHERE circleid = ?";
                        PreparedStatement selectTeacherStmt = con.prepareStatement(selectTeacherSql);
                        selectTeacherStmt.setInt(1, circleId);
                        ResultSet teacherRs = selectTeacherStmt.executeQuery();
                        int teacherId = -1;

                        if (teacherRs.next()) {
                                teacherId = teacherRs.getInt("teacher_id");
                        }

                        if (teacherId == -1) {
                                JOptionPane.showMessageDialog(null, "لم يتم العثور على معلمة مرتبطة بهذه الحلقة.", "خطأ", JOptionPane.ERROR_MESSAGE);
                                return;
                        }

                        // 3. إضافة الطالب مع رقم الحلقة ورقم المعلمة
                        pstmt.setInt(10, circleId);  // ربط الطالب بحلقة معينة
                        pstmt.setInt(11, teacherId);  // ربط الطالب بالمعلمة المرتبطة بهذه الحلقة



                        int rowsAffected = pstmt.executeUpdate();



                        if (rowsAffected > 0) {
                                String updateCircleSql = "UPDATE circle SET numberof_student = COALESCE(numberof_student, 0) + 1 WHERE circleid = ?";
                                PreparedStatement updateStmt = con.prepareStatement(updateCircleSql);
                                updateStmt.setInt(1, circleId);
                                updateStmt.executeUpdate();
                                updateStmt.close();
                                con.commit(); // تأكيد الإجراءات
                                JOptionPane.showMessageDialog(null, "تمت اضافتك بنجاح", "نجاح", JOptionPane.INFORMATION_MESSAGE);
                                // جلب اسم الحلقة واسم المعلمة
                               String getCircleDetailsSql = "SELECT c.c_name AS circle_name, t.fname AS teacher_name "
                                       + "FROM teacher t "
                                       + "JOIN circle c ON t.circleid = c.circleid " // الربط عبر circleid في teacher
                                       + "WHERE c.circleid = ?";
                                PreparedStatement getCircleDetailsStmt = con.prepareStatement(getCircleDetailsSql);
                                getCircleDetailsStmt.setInt(1, circleId);
                                ResultSet circleDetailsRs = getCircleDetailsStmt.executeQuery();


                                if (circleDetailsRs.next()) {

                                    Session.circleName = circleDetailsRs.getString("circle_name");
                                    Session.teacherName = circleDetailsRs.getString("teacher_name");

                                }
                               String getPlanNameSql= "Select m_name from memorization_system where memorizationid=? ";
                                PreparedStatement getPlanStmt = con.prepareStatement(getPlanNameSql);
                                getPlanStmt.setInt(1, memorizationId);
                                ResultSet planResult = getPlanStmt.executeQuery();


                                if (planResult.next()) {
                                    Session.planName = planResult.getString("m_name");
                                }


                                // إغلاق الاستعلامات
                                getCircleDetailsStmt.close();
                                circleDetailsRs.close();

                        }
                        // إغلاق الموارد
                        pstmt.close();
                        selectStmt.close();
                        con.close();


                } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(null, "خطأ في الاتصال بقاعدة البيانات: " + ex.getMessage(), "خطأ", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "رقم غير صحيح في الحقول الرقمية", "خطأ", JOptionPane.ERROR_MESSAGE);
                } catch (DateTimeParseException ex) {
                        JOptionPane.showMessageDialog(null, "تنسيق تاريخ غير صحيح (يجب أن يكون yyyy-MM-dd)", "خطأ", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "حدث خطأ غير متوقع: " + ex.getMessage(), "خطأ", JOptionPane.ERROR_MESSAGE);
                }


                    Stage currentStage=(Stage)stu_sign.getScene().getWindow();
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
                        JOptionPane.showMessageDialog(null, "حدث خطأ أثناء الانتقال.");
                    }
                }

              /*  if (memorizationId == 1) {
                    Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                    currentStage.close();
                                // تحميل الواجهة الجديدة
                                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/interface1.fxml"));
                                Parent root = loader.load();

                                // الحصول على الكونترولر الصحيح
                               Interface1 controller = loader.getController();

                                // تعيين البيانات
                                controller.setTeacherName(Session.teacherName);
                                controller.setCircleName(Session.circleName);
                                controller.setMemoName(Session.planName);
                                controller.setWelcome(Session.studentName);

                                // عرض النافذة الجديدة
                                Stage newStage = new Stage();
                                newStage.setScene(new Scene(root));
                                newStage.show();


                }
                else if (memorizationId == 2) {
                    Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                    currentStage.close();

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

                }
                else if (memorizationId == 3) {
                    Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                    currentStage.close();

                                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/interface3.fxml"));
                                Parent root = loader.load();

                                // استخدام الكونترولر الخاص بالواجهة 3
                                Interface3 controller = loader.getController();

                                controller.setTeacherName(Session.teacherName);
                                controller.setCircleName(Session.circleName);
                                controller.setMemoName(Session.planName);
                                controller.setWelcome( Session.studentName);
                                Stage newStage = new Stage();
                                newStage.setScene(new Scene(root));
                                newStage.show();


                }
                } catch (IOException e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(null, "خطأ في تحميل الواجهة 1: " + e.getMessage());
                }

       */

        @Override
        public void initialize(URL url, ResourceBundle resourceBundle) {

        }
}





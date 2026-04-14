package com.example.bb;

import java.io.*;
import java.net.URL;
import java.sql.*;
import java.util.*;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;
import org.postgresql.Driver;

import javax.swing.*;


public class Teacher_Interface1_Controller implements Initializable {
        @FXML
        private ResourceBundle resources;

        @FXML
        private URL location;

        @FXML
        private TextField circle_name;

        @FXML
        private TextField date_of_circle;

        @FXML
        private Button show_info;

        @FXML
        private Button marks;

        @FXML
        private TextField fifth_stu;

        @FXML
        private TextField first_stu;

        @FXML
        private TextField forth_stu;

        @FXML
        private Button more;

        @FXML
        private TextField sec_stu;

        @FXML
        private TextField teacher_name;

        @FXML
        private TextField third_stu;



        private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
        private static final String USER = "postgres";
        private static final String PASSWORD = "123456";

        public static Connection connectDB() {
                try {
                        return DriverManager.getConnection(URL, USER, PASSWORD);
                } catch (SQLException e) {
                        e.printStackTrace();
                        return null;
                }
        }

        public void setTeacherName(String name) {
                teacher_name.setText("اسم المشرفة: "+name);
        }

        public void setCircleName(String cname) {
                circle_name.setText("اسم الحلقة: "+cname);
        }
        public void setCircleTime(String tcircle) {
                date_of_circle.setText("وقت الحلقة: "+tcircle);
        }

        @FXML
        void show(ActionEvent event) {
                Stage currentStage=(Stage)show_info.getScene().getWindow();
                currentStage.close();
                try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/show_info_fromTeacher.fxml"));
                        Parent Root = loader.load();
                        Show_Info_FromTeacher_Controller controller = loader.getController();
                        Stage mainStage= new Stage();
                        Scene scene = new Scene(Root);
                        scene.getStylesheets().add(getClass().getResource("/com/example/bb/Style.css").toExternalForm());
                        mainStage.setScene(scene);
                        mainStage.show();
                } catch (IOException e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(null, "حدث خطأ أثناء الانتقال.");
                }
        }

        @FXML
        void view_Marks(ActionEvent event) {
                Stage currentStage=(Stage)marks.getScene().getWindow();
                currentStage.close();
                try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/view_mark_fromTeacher.fxml"));
                        Parent Root = loader.load();
                        View_Marks_FromTeacher_Controller controller = loader.getController();

                        Stage mainStage= new Stage();
                        Scene scene = new Scene(Root);
                        mainStage.setScene(scene);
                        mainStage.show();
                } catch (IOException e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(null, "حدث خطأ أثناء الانتقال.");
                }
        }

        @FXML
        void MoreBtn(ActionEvent event) {
                Stage currentStage=(Stage)more.getScene().getWindow();
                currentStage.close();
                try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/more_interface.fxml"));
                        Parent Root = loader.load();
                        More_Interface_Controller controller = loader.getController();

                        Stage mainStage= new Stage();
                        Scene scene = new Scene(Root);
                        mainStage.setScene(scene);
                        mainStage.show();
                } catch (IOException e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(null, "حدث خطأ أثناء الانتقال.");
                }
        }

        @FXML
        void Report(ActionEvent event) {
                try {
                        // تحميل ملف التصميم
                        InputStream reportStream = getClass().getResourceAsStream("/reports/stuMarks.jrxml");

                        if (reportStream == null) {
                                System.out.println("لم يتم العثور على ملف stuMarks.jrxml في مجلد resources/reports.");
                                return;
                        }

                        // تحويل jrxml إلى JasperReport
                        JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

                        // الاتصال بقاعدة البيانات
                        Connection conn = connectDB();

                        // إرسال ID المعلمة كـ parameter للتقرير
                        Map<String, Object> parameters = new HashMap<>();
                        parameters.put("teacher_id",Session.currentUserId);

                        // تعبئة التقرير بالبيانات
                        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport,parameters, conn);

                        // عرض التقرير
                        JasperViewer viewer = new JasperViewer(jasperPrint, false);
                        viewer.setVisible(true);

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }
        private void loadStudentsForTeacher(int teacherId) {
                String sql = "SELECT fname, lname FROM students WHERE teacher_id = ?";

                try (Connection con = DriverManager.getConnection(
                        "jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {
                        PreparedStatement stmt = con.prepareStatement(sql);
                        stmt.setInt(1, teacherId);
                        ResultSet rs = stmt.executeQuery();

                        int index = 0;
                        while (rs.next() && index < studentFields.size()) {
                                String studentName = rs.getString("fname") + " " + rs.getString("lname");
                                studentFields.get(index).setText(studentName);
                                index++;
                        }
                } catch (SQLException e) {
                        e.printStackTrace();
                }
        }
        List<TextField> studentFields;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

            setTeacherName(Session.teacherName);
            setCircleName(Session.circleName);
            setCircleTime(Session.circleTime);
                    studentFields = Arrays.asList(
                            first_stu,
                            sec_stu,
                           third_stu,
                           forth_stu,
                           fifth_stu
                    );

                    int teacherId = Session.currentUserId; // احصلي على ID المعلمة الحالية حسب تسجيل الدخول
                    loadStudentsForTeacher(teacherId);
            }

}

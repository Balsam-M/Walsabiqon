package com.example.bb;
import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.sql.*;
import java.util.*;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;

import javax.swing.*;

public class ManegerController implements Initializable {
        @FXML
        private ResourceBundle resources;
        @FXML
        private URL location;

        @FXML private Button avg;

        @FXML
        private Pane SearchStudent_pane;
        @FXML
        private TextField addressText_S;
        @FXML
        private TextField emailText_S;
        @FXML
        private TextField idText_S;
        @FXML
        private TextField fnameText_S;
        @FXML
        private TextField lnameText_S;

        @FXML
        private Pane SearchTeacher_pane;
        @FXML
        private TextField addressText_T;
        @FXML
        private TextField emailText_T;
        @FXML
        private TextField idText_T;
        @FXML
        private TextField fnameText_T;
        @FXML
        private TextField lnameText_T;

        @FXML
        private Pane searchCirclePane;
        @FXML
        private TextField CircleId_Text;
        @FXML
        private TextField circleName_Text;
        @FXML
        private TextField CircleTime_Text;
        @FXML private Button searchCircle_pane;

        @FXML
        private Pane AddNewMark_Pane;
        @FXML
        private ComboBox<Integer> stuCombo;
        @FXML
        private ComboBox<String> partCombo;
        @FXML
        private TextField markTextField;

        @FXML
        private Pane SearchMarkPane;
        @FXML
        private ComboBox<Integer> stuCombo_S;
        @FXML
        private ComboBox<String> partCombo_S;
        @FXML
        private TextField markTextField_S;

        @FXML
        private Pane ReportPane;
        @FXML
        private Button studentReportBtn;
        @FXML
        private Button circleReportBtn;

        @FXML
        private Button add_circle;
        @FXML
        private Button add_mark;
        @FXML
        private Button add_student;
        @FXML
        private Button add_teacher;
        @FXML
        private TableColumn<Student, String> addressStu;
        @FXML
        private TableColumn<Teacher, String> addressTeach;
        @FXML
        private Button arrow;
        @FXML
        private TableColumn<Student, String> bdateStu;
        @FXML
        private TableColumn<Teacher, String> bdateTeach;
        @FXML
        private Button certificate;
        @FXML
        private TableColumn<Circle, String> circle_hourCircle;
        @FXML
        private TableColumn<Circle, Integer> circle_idCircle;
        @FXML
        private Button circle_info;
        @FXML
        private TableColumn<Circle, String> circle_nameCircle;
        @FXML
        private TableColumn<Student, String> circle_nameStu;
        @FXML
        private TableColumn<Teacher, String> circle_nameTeach;
        @FXML
        private TableView<Circle> circletable;
        @FXML
        private Button delete_circle;
        @FXML
        private Button delete_mark;
        @FXML
        private Button delete_student;
        @FXML
        private Button delete_teacher;
        @FXML
        private TableColumn<Student, String> emailStu;
        @FXML
        private TableColumn<Teacher, String> emailTeach;
        @FXML
        private TableColumn<Exam, Integer> exam_idMark;
        @FXML
        private Button exam_info;
        @FXML
        private TableColumn<Exam, String> exam_nameMark;
        @FXML
        private TableView<Exam> examtable;
        @FXML
        private Button report;
        @FXML
        private TableColumn<Exam, Integer> markMark;
        @FXML
        private TableColumn<Circle, Integer> numberof_stuCircle;
        @FXML
        private Button search_circle;
        @FXML
        private Button search_mark;
        @FXML
        private Button search_stu;
        @FXML
        private Button search_teach;
        @FXML
        private TableColumn<Exam, String> stu_fullnameMark;
        @FXML
        private TableColumn<Exam, Integer> student_idMark;
        @FXML
        private TableColumn<Student, Integer> student_idStu;
        @FXML
        private Button student_info;
        @FXML
        private TableColumn<Student, String> student_nameStu;
        @FXML
        private TableView<Student> studentable;
        @FXML
        private TableColumn<Teacher, Integer> teacher_idTeac;
        @FXML
        private Button teacher_info;
        @FXML
        private TableColumn<Circle, String> teacher_nameCircle;
        @FXML
        private TableColumn<Student, String> teacher_nameStu;
        @FXML
        private TableColumn<Teacher, String> teacher_nameTeach;
        @FXML
        private TableView<Teacher> teachertable;
        @FXML
        private Button update_circle;
        @FXML
        private Button update_mark;
        @FXML
        private Button update_student;
        @FXML
        private Button update_teacher;

        private ObservableList<Student> fullStudentList = FXCollections.observableArrayList();
        private ObservableList<Teacher> fullTeacherList = FXCollections.observableArrayList();
        private ObservableList<Circle> fullCircleList = FXCollections.observableArrayList();
        private ObservableList<Exam> fullExamList = FXCollections.observableArrayList();




        @FXML
        void BackArrow(ActionEvent event) {
                Stage currentStage = (Stage) arrow.getScene().getWindow();
                currentStage.close();
                try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/login.fxml"));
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
        void addcircle(ActionEvent event) {
                Stage currentStage = (Stage) add_circle.getScene().getWindow();
                currentStage.close();
                try {
                        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("add_circle.fxml"));
                        Parent root = fxmlLoader.load();
                        Stage stage = new Stage();
                        stage.setTitle("تسجيل حلقة جديدة");
                        stage.setScene(new Scene(root));
                        stage.show();
                } catch (IOException e) {
                        e.printStackTrace();
                }
        }

        @FXML
        void addmark(ActionEvent event) {
                AddNewMark_Pane.setVisible(true);
                populateComboboxes ();
                markTextField.clear();
                stuCombo.getSelectionModel().clearSelection();
                partCombo.getSelectionModel().clearSelection();

        }
        private void populateComboboxes () {
                try (Connection conn = DBConnection.getConnection()) {
                        // تعبئة ComboBox رقم الطالب
                        ResultSet rs1 = conn.createStatement().executeQuery("SELECT student_id FROM students");
                        while (rs1.next()) {
                                stuCombo.getItems().add(rs1.getInt("student_id"));
                        }

                        // تعبئة ComboBox اسم الجزء
                        ResultSet rs2 = conn.createStatement().executeQuery("SELECT exam_name FROM exam");
                        while (rs2.next()) {
                                partCombo.getItems().add(rs2.getString("exam_name"));
                        }

                } catch (SQLException e) {
                        e.printStackTrace();
                }
        }

        private void populateComboboxes_S () {
                try (Connection conn = DBConnection.getConnection()) {
                        // تعبئة ComboBox رقم الطالب
                        ResultSet rs1 = conn.createStatement().executeQuery("SELECT student_id FROM students");
                        while (rs1.next()) {
                                stuCombo_S.getItems().add(rs1.getInt("student_id"));
                        }

                        // تعبئة ComboBox اسم الجزء
                        ResultSet rs2 = conn.createStatement().executeQuery("SELECT exam_name FROM exam");
                        while (rs2.next()) {
                                partCombo_S.getItems().add(rs2.getString("exam_name"));
                        }

                } catch (SQLException e) {
                        e.printStackTrace();
                }
        }

        @FXML
        void addstudent(ActionEvent event) {
                Stage currentStage = (Stage) add_student.getScene().getWindow();
                currentStage.close();
                try {
                        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("memo_chose.fxml"));
                        Parent root = fxmlLoader.load();
                        Stage stage = new Stage();
                        stage.setTitle("تسجيل طالبة جديدة");
                        stage.setScene(new Scene(root));
                        stage.show();
                } catch (IOException e) {
                        e.printStackTrace();
                }
        }

        @FXML
        void addteasher(ActionEvent event) {
                Stage currentStage = (Stage) add_teacher.getScene().getWindow();
                currentStage.close();
                try {
                        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("tech_signup.fxml"));
                        Parent root = fxmlLoader.load();
                        Stage stage = new Stage();
                        stage.setTitle("تسجيل مشرفة جديدة");
                        stage.setScene(new Scene(root));
                        stage.show();
                } catch (IOException e) {
                        e.printStackTrace();
                }
        }

        @FXML
        void deletecircle(ActionEvent event) {
                Circle selectedCircle = circletable.getSelectionModel().getSelectedItem();

                // تحقق إنو في طالب محدد
                if (selectedCircle == null) {
                        JOptionPane.showMessageDialog(null, "يرجى تحديد حلقة من الجدول أولاً.");
                        return;
                }

                int confirm = JOptionPane.showConfirmDialog(null, "هل أنت متأكد من حذف الحلقة؟", "تأكيد الحذف", JOptionPane.YES_NO_OPTION);
                if (confirm != JOptionPane.YES_OPTION) {
                        return;
                }

                int circleId = selectedCircle.getCircleId();

                try (Connection conn = DBConnection.getConnection();
                     Statement stmt = conn.createStatement()) {

                        String sql = "DELETE FROM circle WHERE circleid = " + circleId;
                        int rowsAffected = stmt.executeUpdate(sql);

                        if (rowsAffected > 0) {
                                fullCircleList.remove(selectedCircle); // حذف من الجدول مباشرة
                                JOptionPane.showMessageDialog(null, "تم حذف الحلقة بنجاح.");
                        } else {
                                JOptionPane.showMessageDialog(null, "لم يتم العثور على الحلقة في قاعدة البيانات.");
                        }

                } catch (SQLException e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(null, "حدث خطأ أثناء الحذف: " + e.getMessage());
                }
                loadTeachersFromDB();
        }

        @FXML
        void deletemark(ActionEvent event) {
                // الحصول على الطالب المحدد
                Exam selectedExam = examtable.getSelectionModel().getSelectedItem();

                // تحقق إنو في طالب محدد
                if (selectedExam == null) {
                        JOptionPane.showMessageDialog(null, "يرجى التحديد من الجدول أولاً.");
                        return;
                }

                int confirm = JOptionPane.showConfirmDialog(null, "هل أنت متأكد من الحذف؟", "تأكيد الحذف", JOptionPane.YES_NO_OPTION);
                if (confirm != JOptionPane.YES_OPTION) {
                        return;
                }

                int ExamId = selectedExam.getExamId();
                int studentId = selectedExam.getStudentId();

                try (Connection conn = DBConnection.getConnection();
                     Statement stmt = conn.createStatement()) {

                        String sql = "DELETE FROM stu_exam WHERE student_id = " + studentId + " AND examid = " + ExamId;
                        int rowsAffected = stmt.executeUpdate(sql);

                        if (rowsAffected > 0) {
                                fullExamList.remove(selectedExam); // حذف من الجدول مباشرة
                                JOptionPane.showMessageDialog(null, "تم الحذف بنجاح.");
                        } else {
                                JOptionPane.showMessageDialog(null, "لم يتم العثور عليه في قاعدة البيانات.");
                        }

                } catch (SQLException e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(null, "حدث خطأ أثناء الحذف: " + e.getMessage());
                }
                loadExamFromDB();
        }

        @FXML
        void deletestudent(ActionEvent event) {
                Student selectedStudent = studentable.getSelectionModel().getSelectedItem();

                // تحقق إنو في طالب محدد
                if (selectedStudent == null) {
                        JOptionPane.showMessageDialog(null, "يرجى تحديد طالبة من الجدول أولاً.");
                        return;
                }

                int confirm = JOptionPane.showConfirmDialog(null, "هل أنت متأكد من حذف الطالبة؟", "تأكيد الحذف", JOptionPane.YES_NO_OPTION);
                if (confirm != JOptionPane.YES_OPTION) {
                        return;
                }

                int studentId = selectedStudent.getStudentId();

                try (Connection conn = DBConnection.getConnection()) {
                        conn.setAutoCommit(false); // تشغيل المعاملة حتى يتم rollback إذا فشل شيء

                        // 1. الحصول على رقم الحلقة المرتبطة بالطالبة
                        int circleId = -1;
                        String getCircleSql = "SELECT circleid FROM students WHERE student_id = ?";
                        try (PreparedStatement getCircleStmt = conn.prepareStatement(getCircleSql)) {
                                getCircleStmt.setInt(1, studentId);
                                ResultSet rs = getCircleStmt.executeQuery();
                                if (rs.next()) {
                                        circleId = rs.getInt("circleid");
                                } else {
                                        JOptionPane.showMessageDialog(null, "لم يتم العثور على بيانات الطالبة.");
                                        return;
                                }
                        }

                        // 2. حذف الطالبة
                        String deleteSql = "DELETE FROM students WHERE student_id = ?";
                        try (PreparedStatement deleteStmt = conn.prepareStatement(deleteSql)) {
                                deleteStmt.setInt(1, studentId);
                                int rowsAffected = deleteStmt.executeUpdate();

                                if (rowsAffected > 0) {
                                        // 3. تقليل عدد الطالبات في الحلقة
                                        String updateCircleSql = "UPDATE circle SET numberof_student =  numberof_student - 1 WHERE circleid = ?";
                                        try (PreparedStatement updateStmt = conn.prepareStatement(updateCircleSql)) {
                                                updateStmt.setInt(1, circleId);
                                                updateStmt.executeUpdate();
                                        }

                                        conn.commit(); // حفظ التغييرات

                                        fullStudentList.remove(selectedStudent); // حذف من الجدول
                                        JOptionPane.showMessageDialog(null, "تم حذف الطالبة بنجاح.");
                                } else {
                                        conn.rollback(); // إلغاء التغييرات إذا فشل الحذف
                                        JOptionPane.showMessageDialog(null, "لم يتم العثور على الطالبة في قاعدة البيانات.");
                                }
                        }
                } catch (SQLException e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(null, "حدث خطأ أثناء الحذف: " + e.getMessage());

                }
        }

        @FXML
        void deleteteacher(ActionEvent event) {
                // الحصول على الطالب المحدد
                Teacher selectedTeacher = teachertable.getSelectionModel().getSelectedItem();

                // تحقق إنو في طالب محدد
                if (selectedTeacher == null) {
                        JOptionPane.showMessageDialog(null, "يرجى تحديد مشرفة من الجدول أولاً.");
                        return;
                }

                int confirm = JOptionPane.showConfirmDialog(null, "هل أنت متأكد من حذف المشرفة؟", "تأكيد الحذف", JOptionPane.YES_NO_OPTION);
                if (confirm != JOptionPane.YES_OPTION) {
                        return;
                }

                int teacherId = selectedTeacher.getTeacherId();

                try (Connection conn = DBConnection.getConnection();
                     Statement stmt = conn.createStatement()) {

                        String sql = "DELETE FROM teacher WHERE teacher_id = " + teacherId;
                        int rowsAffected = stmt.executeUpdate(sql);

                        if (rowsAffected > 0) {
                                fullTeacherList.remove(selectedTeacher); // حذف من الجدول مباشرة
                                JOptionPane.showMessageDialog(null, "تم حذف المشرفة بنجاح.");
                        } else {
                                JOptionPane.showMessageDialog(null, "لم يتم العثور على المشرفة في قاعدة البيانات.");
                        }

                } catch (SQLException e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(null, "حدث خطأ أثناء الحذف: " + e.getMessage());
                }
        }

        @FXML
        void finalreport(ActionEvent event) {
                hideAllTablesAndButtons();
                ReportPane.setVisible(true);
        }

        @FXML
        void searchcircle(ActionEvent event) {
                searchCirclePane.setVisible(true);
                CircleId_Text.clear();
                circleName_Text.clear();
                CircleTime_Text.clear();
        }

        @FXML
        void searchmark(ActionEvent event) {
                SearchMarkPane.setVisible(true);
                populateComboboxes_S();
                markTextField_S.clear();
                stuCombo_S.getSelectionModel().clearSelection();
                partCombo_S.getSelectionModel().clearSelection();
        }

        @FXML
        void searchstudent(ActionEvent event) {
                SearchStudent_pane.setVisible(true);
                idText_S.clear();
                emailText_S.clear();
                addressText_S.clear();
                fnameText_S.clear();
                lnameText_S.clear();
        }

        @FXML
        void searchteacher(ActionEvent event) {
                SearchTeacher_pane.setVisible(true);
                idText_T.clear();
                emailText_T.clear();
                addressText_T.clear();
                fnameText_T.clear();
                lnameText_T.clear();
        }

        @FXML
        void shoecircle_table(ActionEvent event) {
                // إخفاء الكل أولاً
                hideAllTablesAndButtons();
                // إظهار جدول الحلقات وأزرارها
                circletable.setVisible(true);
                add_circle.setVisible(true);
                search_circle.setVisible(true);
                update_circle.setVisible(true);
                delete_circle.setVisible(true);
                loadCircleFromDB();
        }

        @FXML
        void showexam_table(ActionEvent event) {
                // إخفاء الكل أولاً
                hideAllTablesAndButtons();
                // إظهار جدول التقييمات وأزراره
                examtable.setVisible(true);
                add_mark.setVisible(true);
                search_mark.setVisible(true);
                update_mark.setVisible(true);
                delete_mark.setVisible(true);
                certificate.setVisible(true);
                loadExamFromDB();
        }

        @FXML
        void showstu_table(ActionEvent event) {
                hideAllTablesAndButtons();
                loadStudentsFromDB();
                studentable.setVisible(true);
                add_student.setVisible(true);
                search_stu.setVisible(true);
                update_student.setVisible(true);
                delete_student.setVisible(true);
        }

        @FXML
        void showteach_table(ActionEvent event) {
                // إخفاء الكل أولاً
                hideAllTablesAndButtons();
                // إظهار جدول المشرفة وأزرارها
                teachertable.setVisible(true);
                add_teacher.setVisible(true);
                search_teach.setVisible(true);
                update_teacher.setVisible(true);
                delete_teacher.setVisible(true);
                loadTeachersFromDB();
        }

        @FXML
        void updatecircle(ActionEvent event) {
                Circle selectedCircle = circletable.getSelectionModel().getSelectedItem();
                if (selectedCircle != null) {
                        try {
                                Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                                currentStage.close();

                                FXMLLoader loader = new FXMLLoader(getClass().getResource("updateCircle.fxml"));
                                Parent root = loader.load();

                                UpdateCircle_Controller controller = loader.getController();
                                controller.setCircleId(selectedCircle.getCircleId());

                                Stage stage = new Stage();
                                stage.setTitle("تعديل بيانات الحلقة");
                                stage.setScene(new Scene(root));
                                stage.show();

                        } catch (IOException e) {
                                e.printStackTrace();
                        }
                } else {
                        JOptionPane.showMessageDialog(null, "يرجى تحديد الحلقة أولاً.");
                }
                loadCircleFromDB();
        }

        @FXML
        void updatemark(ActionEvent event) {
                // الحصول على العنصر المحدد من الجدول
                Exam selectedExam = examtable.getSelectionModel().getSelectedItem();

                if (selectedExam == null) {
                        JOptionPane.showMessageDialog(null, "يرجى تحديد صف لتعديل العلامة.");
                        return;
                }

                // طلب العلامة الجديدة من المستخدم
                String newMarkStr = JOptionPane.showInputDialog(null, "أدخل العلامة الجديدة:", selectedExam.getMark());

                // التحقق من الإلغاء أو الإدخال الفارغ
                if (newMarkStr == null || newMarkStr.trim().isEmpty()) {
                        return;
                }

                try {
                        double newMark = Double.parseDouble(newMarkStr);

                        // تحديث قاعدة البيانات
                        try (Connection conn = DBConnection.getConnection();
                             PreparedStatement pstmt = conn.prepareStatement(
                                     "UPDATE stu_exam SET mark = ? WHERE student_id = ? AND examid = ?")) {

                                pstmt.setDouble(1, newMark);
                                pstmt.setInt(2, selectedExam.getStudentId());
                                pstmt.setInt(3, selectedExam.getExamId());

                                int rowsAffected = pstmt.executeUpdate();

                                if (rowsAffected > 0) {
                                        // تحديث العنصر داخل ObservableList
                                        selectedExam.setMark(newMark);
                                        examtable.refresh(); // إعادة رسم الجدول لعرض التحديث

                                        JOptionPane.showMessageDialog(null, "تم تحديث العلامة بنجاح.");
                                } else {
                                        JOptionPane.showMessageDialog(null, "لم يتم العثور على السجل المطلوب.");
                                }

                        } catch (SQLException e) {
                                e.printStackTrace();
                                JOptionPane.showMessageDialog(null, "حدث خطأ أثناء التحديث: " + e.getMessage());
                        }

                } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "الرجاء إدخال رقم صحيح للعلامة.");
                }
                loadExamFromDB();
        }

        @FXML
        void updatestudent(ActionEvent event) {
                Student selectedStudent = studentable.getSelectionModel().getSelectedItem();
                if (selectedStudent != null) {
                        try {
                                Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                                currentStage.close();

                                FXMLLoader loader = new FXMLLoader(getClass().getResource("updateStudent.fxml"));
                                Parent root = loader.load();

                                UpdateStudent_Controller controller = loader.getController();
                                controller.setStudentId(selectedStudent.getStudentId());

                                Stage stage = new Stage();
                                stage.setTitle("تعديل بيانات الطالبة");
                                stage.setScene(new Scene(root));
                                stage.show();

                        } catch (IOException e) {
                                e.printStackTrace();
                        }
                } else {
                        JOptionPane.showMessageDialog(null, "يرجى تحديد طالبة أولاً.");
                }
                loadStudentsFromDB();
        }

        @FXML
        void updateteacher(ActionEvent event) {
                Teacher selectedTeacher = teachertable.getSelectionModel().getSelectedItem();
                if (selectedTeacher != null) {
                        try {
                                Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                                currentStage.close();

                                FXMLLoader loader = new FXMLLoader(getClass().getResource("updateTeacher.fxml"));
                                Parent root = loader.load();

                                UpdateTeacher_Controller controller = loader.getController();
                                controller.setTeacherId(selectedTeacher.getTeacherId());

                                Stage stage = new Stage();
                                stage.setTitle("تعديل بيانات المشرفة");
                                stage.setScene(new Scene(root));
                                stage.show();

                        } catch (IOException e) {
                                e.printStackTrace();
                        }
                } else {
                        JOptionPane.showMessageDialog(null, "يرجى تحديد مشرفة أولاً.");
                }
                loadTeachersFromDB();
        }

        @FXML
        void searchStudent_pane(ActionEvent event) {
                String email = emailText_S.getText().trim();
                String id = idText_S.getText().trim();
                String firstName = fnameText_S.getText().trim();
                String lastName = lnameText_S.getText().trim();
                String address = addressText_S.getText().trim();

                List<String> conditions = new ArrayList<>();
                List<Object> params = new ArrayList<>();

                if (!email.isEmpty()) {
                        conditions.add("s.email ILIKE ?");
                        params.add("%" + email + "%");
                }
                if (!id.isEmpty()) {
                        conditions.add("student_id = ?");
                        params.add(id);
                }
                if (!firstName.isEmpty()) {
                        conditions.add("s.fname ILIKE ?");
                        params.add("%" + firstName + "%");
                }
                if (!lastName.isEmpty()) {
                        conditions.add("s.lname ILIKE ?");
                        params.add("%" + lastName + "%");
                }
                if (!address.isEmpty()) {
                        conditions.add("s.address ILIKE ?");
                        params.add("%" + address + "%");
                }

                String sql = "SELECT s.student_id, s.fname || ' ' || s.lname AS student_name, s.email, s.b_date, s.address,  t.fname || ' ' || t.lname AS teacher_name,c.c_name " +
                        "FROM students s " +
                        "JOIN circle c ON s.circleid = c.circleid " +
                        "JOIN teacher t ON s.teacher_id = t.teacher_id WHERE 1=1";
                if (!conditions.isEmpty()) {
                        sql += " AND " + String.join(" AND ", conditions);
                }
                Connection connection = DBConnection.getConnection();
                try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                        for (int i = 0; i < params.size(); i++) {
                                stmt.setObject(i + 1, params.get(i));
                        }
                        ResultSet rs = stmt.executeQuery();

                        // فضي الجدول
                        studentable.getItems().clear();

                        // عبّي الجدول من جديد
                        while (rs.next()) {
                                Student s = new Student(
                                        rs.getInt("student_id"),
                                        rs.getString("student_name"),
                                        rs.getString("email"),
                                        rs.getString("b_date"),
                                        rs.getString("address"),
                                        rs.getString("teacher_name"),
                                        rs.getString("c_name")
                                );
                                studentable.getItems().add(s);
                        }

                } catch (SQLException e) {
                        e.printStackTrace();
                }
                SearchStudent_pane.setVisible(false);
        }

        @FXML
        void searchTeacher_pane(ActionEvent event) {
                String email = emailText_T.getText().trim();
                String id = idText_T.getText().trim();
                String firstName = fnameText_T.getText().trim();
                String lastName = lnameText_T.getText().trim();
                String address = addressText_T.getText().trim();

                List<String> conditions = new ArrayList<>();
                List<Object> params = new ArrayList<>();

                if (!email.isEmpty()) {
                        conditions.add("t.email ILIKE ?");
                        params.add("%" + email + "%");
                }
                if (!id.isEmpty()) {
                        conditions.add("teacher_id = ?");
                        params.add(id);
                }
                if (!firstName.isEmpty()) {
                        conditions.add("t.fname ILIKE ?");
                        params.add("%" + firstName + "%");
                }
                if (!lastName.isEmpty()) {
                        conditions.add("t.lname ILIKE ?");
                        params.add("%" + lastName + "%");
                }
                if (!address.isEmpty()) {
                        conditions.add("t.address ILIKE ?");
                        params.add("%" + address + "%");
                }

                String sql = "SELECT t.teacher_id, t.fname || ' ' || t.lname AS teacher_name, t.email, t.b_date, t.address ,c.c_name " +
                             " FROM teacher t " +
                             "JOIN circle c ON t.circleid = c.circleid  WHERE 1=1";
                if (!conditions.isEmpty()) {
                        sql += " AND " + String.join(" AND ", conditions);
                }
                Connection connection = DBConnection.getConnection();
                try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                        for (int i = 0; i < params.size(); i++) {
                                stmt.setObject(i + 1, params.get(i));
                        }
                        ResultSet rs = stmt.executeQuery();

                        // فضي الجدول
                        teachertable.getItems().clear();

                        // عبّي الجدول من جديد
                        while (rs.next()) {
                                Teacher t = new Teacher(
                                        rs.getInt("teacher_id"),
                                        rs.getString("teacher_name"),
                                        rs.getString("email"),
                                        rs.getString("b_date"),
                                        rs.getString("address"),
                                        rs.getString("c_name")
                                );
                                teachertable.getItems().add(t);
                        }

                } catch (SQLException e) {
                        e.printStackTrace();
                }
                SearchTeacher_pane.setVisible(false);
        }
        @FXML
        void searchCircle_pane(ActionEvent event) {
                String idText = CircleId_Text.getText().trim();
                String nameText = circleName_Text.getText().trim();
                String timeText = CircleTime_Text.getText().trim();

                StringBuilder sql = new StringBuilder(
                        "SELECT c.circleid, c.c_name, c.chour, c.numberof_student, " +
                                "COALESCE(t.fname || ' ' || t.lname) AS teacher_name " +
                                "FROM circle c LEFT JOIN teacher t ON c.circleid = t.circleid WHERE 1=1 ");

                if (!idText.isEmpty()) {
                        sql.append("AND c.circleid = ").append(idText).append(" ");
                }
                if (!nameText.isEmpty()) {
                        sql.append("AND c.c_name ILIKE '%").append(nameText).append("%' ");
                }
                if (!timeText.isEmpty()) {
                        sql.append("AND CAST(c.chour AS TEXT) ILIKE '%").append(timeText).append("%' ");
                }

                fullCircleList.clear();

                try (Connection conn = DBConnection.getConnection();
                     Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery(sql.toString())) {

                        while (rs.next()) {
                                Circle circle = new Circle(
                                        rs.getInt("circleid"),
                                        rs.getString("c_name"),
                                        rs.getString("teacher_name"),
                                        rs.getString("chour"),
                                        rs.getInt("numberof_student")
                                );
                                fullCircleList.add(circle);
                        }

                        circletable.setItems(fullCircleList);


                } catch (SQLException e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(null, "خطأ أثناء البحث: " + e.getMessage());
                }
                searchCirclePane.setVisible(false);

        }

        @FXML
        void searchMark_btnPane(ActionEvent event){
                Integer studentId = stuCombo_S.getValue();
                String part = partCombo_S.getValue();
                String markText = markTextField_S.getText().trim();

                String sql = "SELECT s.student_id,  s.fname || ' ' || s.lname AS student_name, e.examid, e.exam_name, ex.mark " +
                        "FROM stu_exam ex " +
                        "JOIN students s ON ex.student_id = s.student_id " +
                        "JOIN exam e ON ex.examid = e.examid WHERE 1=1";

                List<Object> params = new ArrayList<>();

                if (studentId != null) {
                        sql += " AND s.student_id = ?";
                        params.add(studentId);
                }

                if (part != null) {
                        sql += " AND e.exam_name = ?";
                        params.add(part);
                }

                if (!markText.isEmpty()) {
                        try {
                                params.add(Double.parseDouble(markText));
                                sql += " AND ex.mark = ?";
                        } catch (NumberFormatException e) {
                                JOptionPane.showMessageDialog(null, "العلامة يجب أن تكون رقمًا.");
                                return;
                        }
                }

                try (Connection conn = DBConnection.getConnection();
                     PreparedStatement pstmt = conn.prepareStatement(sql)) {

                        for (int i = 0; i < params.size(); i++) {
                                pstmt.setObject(i + 1, params.get(i));
                        }

                        ResultSet rs = pstmt.executeQuery();
                        fullExamList.clear();
                        while (rs.next()) {
                                Exam exam =new Exam(
                                 rs.getInt("student_id"),
                                 rs.getString("student_name"),
                                 rs.getInt("examid"),
                                 rs.getString("exam_name"),
                                 rs.getDouble("mark")
                              );
                                fullExamList.add(exam);
                        }

                        examtable.setItems(fullExamList);

                } catch (SQLException e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(null, "حدث خطأ أثناء البحث.");
                }
                SearchMarkPane.setVisible(false);
        }


        @FXML
        void addMark_Pane(ActionEvent event){
                Integer studentId = stuCombo.getValue();
                String partName = partCombo.getValue();
                String markText = markTextField.getText().trim();

                if (studentId == null || partName == null || markText.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "يرجى تعبئة جميع الحقول");
                        return;
                }

                try {
                        double mark =Double.parseDouble(markText);

                        // الحصول على exam_id من اسم الجزء
                        int examId = -1;
                        try (Connection conn = DBConnection.getConnection()) {
                                PreparedStatement getExamId = conn.prepareStatement("SELECT examid FROM exam WHERE exam_name = ?");
                                getExamId.setString(1, partName);
                                ResultSet rs = getExamId.executeQuery();
                                if (rs.next()) {
                                        examId = rs.getInt("examid");
                                } else {
                                        JOptionPane.showMessageDialog(null, "لم يتم العثور على الجزء");
                                        return;
                                }

                                // إدراج العلامة في قاعدة البيانات
                                PreparedStatement insert = conn.prepareStatement(
                                        "INSERT INTO stu_exam (student_id, examid, mark) VALUES (?, ?, ?)"
                                );
                                insert.setInt(1, studentId);
                                insert.setInt(2, examId);
                                insert.setDouble(3, mark);
                                insert.executeUpdate();

                                JOptionPane.showMessageDialog(null, "تم حفظ العلامة");

                        }

                } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "يرجى إدخال رقم صحيح في العلامة");
                } catch (SQLException e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(null, "خطأ أثناء حفظ العلامة: " + e.getMessage());
                }
                AddNewMark_Pane.setVisible(false);
                loadExamFromDB();
        }

        @FXML
        void studentReport_Btn(ActionEvent event){
                try {
                        // تحميل ملف التصميم
                        InputStream reportStream = getClass().getResourceAsStream("/reports/studentTeacherReport.jrxml");
                        if (reportStream == null) {
                                System.out.println("لم يتم العثور على ملف studuntTeacherReport.jrxml في مجلد resources/reports.");
                                return;
                        }
                        // تحويل jrxml إلى JasperReport
                        JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);
                        // الاتصال بقاعدة البيانات
                        Connection conn = DBConnection.getConnection();
                        // تعبئة التقرير بالبيانات
                        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport,null, conn);
                        // عرض التقرير
                        JasperViewer viewer = new JasperViewer(jasperPrint, false);
                        viewer.setVisible(true);

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        @FXML
        void circleReport_Btn(ActionEvent event){
                try {
                        // تحميل ملف التصميم
                        InputStream reportStream = getClass().getResourceAsStream("/reports/circleReport.jrxml");

                        if (reportStream == null) {
                                System.out.println("لم يتم العثور على ملف circleReport.jrxml في مجلد resources/reports.");
                                return;
                        }

                        // تحويل jrxml إلى JasperReport
                        JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

                        // الاتصال بقاعدة البيانات
                        Connection conn = DBConnection.getConnection();

                        // تعبئة التقرير بالبيانات
                        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport,null, conn);

                        // عرض التقرير
                        JasperViewer viewer = new JasperViewer(jasperPrint, false);
                        viewer.setVisible(true);

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        @FXML
        void send_certificate(ActionEvent event) {
                Exam selectedExam = examtable.getSelectionModel().getSelectedItem();
                if (selectedExam == null) {
                        Alert alert = new Alert(Alert.AlertType.WARNING, "الرجاء تحديد صف من جدول العلامات");
                        alert.show();
                        return;
                }

                String studentName = selectedExam.getStudentName();
                String part = selectedExam.getPartName();
                double mark = selectedExam.getMark();
                int studentId = selectedExam.getStudentId();
                String studentEmail = "";

                if(mark<90){
                        Alert alert = new Alert(Alert.AlertType.WARNING, "لا يمكن ارسال شهادة لعلامة اقل من 90");
                        alert.show();
                        return;
                }


                // جلب الإيميل من جدول الطلاب
                try (Connection conn = DBConnection.getConnection()) {
                        String sql = "SELECT email FROM students WHERE student_id = ?";
                        PreparedStatement ps = conn.prepareStatement(sql);
                        ps.setInt(1, studentId);
                        ResultSet rs = ps.executeQuery();
                        if (rs.next()) {
                                studentEmail = rs.getString("email");
                        } else {
                                Alert alert = new Alert(Alert.AlertType.ERROR, "لم يتم العثور على بريد الطالب.");
                                alert.show();
                                return;
                        }
                } catch (Exception e) {
                        e.printStackTrace();
                        return;
                }

                try {
                        // تحميل واجهة الشهادة
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("certification_view.fxml"));
                        Parent root = loader.load();

                        // تمرير البيانات إلى واجهة الشهادة
                        CertificationView_Contorller controller = loader.getController();
                        controller.setCertificateData(studentName, part, mark);

                        // إنشاء مشهد جديد
                        Stage stage = new Stage();
                        stage.setTitle("شهادة الطالب");
                        stage.setScene(new Scene(root));
                        stage.show();

                        // بعد التأكد من عرض الشهادة، بإمكانك تحويلها إلى PDF أو صورة ثم إرسالها بالإيميل
                        controller.sendCertificateAsPDFAndEmail(studentEmail);

                } catch (IOException e) {
                        e.printStackTrace();
                }
        }
        @FXML
        void AvgBtn(ActionEvent event) {

                try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("chart.fxml"));
                        Parent root = loader.load();
                        // إنشاء مشهد جديد
                        Stage stage = new Stage();
                        stage.setTitle("مخطط بيانات");
                        stage.setScene(new Scene(root));
                        stage.show();
                } catch (IOException e) {
                        e.printStackTrace();
                }
        }
        @Override
        public void initialize(URL url, ResourceBundle resourceBundle) {
                // أولاً: نخفي كل الجداول والأزرار الخاصة بها
                hideAllTablesAndButtons();

                student_idStu.setCellValueFactory(new PropertyValueFactory<>("studentId"));
                student_nameStu.setCellValueFactory(new PropertyValueFactory<>("studentName"));
                emailStu.setCellValueFactory(new PropertyValueFactory<>("email"));
                bdateStu.setCellValueFactory(new PropertyValueFactory<>("birthDate"));
                addressStu.setCellValueFactory(new PropertyValueFactory<>("address"));
                teacher_nameStu.setCellValueFactory(new PropertyValueFactory<>("teacherName"));
                circle_nameStu.setCellValueFactory(new PropertyValueFactory<>("circleName"));
                loadStudentsFromDB();

                teacher_idTeac.setCellValueFactory(new PropertyValueFactory<>("teacherId"));
                teacher_nameTeach.setCellValueFactory(new PropertyValueFactory<>("teacherName"));
                emailTeach.setCellValueFactory(new PropertyValueFactory<>("email"));
                bdateTeach.setCellValueFactory(new PropertyValueFactory<>("birthDate"));
                addressTeach.setCellValueFactory(new PropertyValueFactory<>("address"));
                circle_nameTeach.setCellValueFactory(new PropertyValueFactory<>("circleName"));
                loadTeachersFromDB();

                circle_idCircle.setCellValueFactory(new PropertyValueFactory<>("circleId"));
                circle_nameCircle.setCellValueFactory(new PropertyValueFactory<>("circleName"));
                teacher_nameCircle.setCellValueFactory(new PropertyValueFactory<>("teacherName"));
                circle_hourCircle.setCellValueFactory(new PropertyValueFactory<>("circleTime"));
                numberof_stuCircle.setCellValueFactory(new PropertyValueFactory<>("countStudents"));
                loadCircleFromDB();


                student_idMark.setCellValueFactory(new PropertyValueFactory<>("studentId"));
                stu_fullnameMark.setCellValueFactory(new PropertyValueFactory<>("studentName"));
                exam_idMark.setCellValueFactory(new PropertyValueFactory<>("examId"));
                exam_nameMark.setCellValueFactory(new PropertyValueFactory<>("partName"));
                markMark.setCellValueFactory(new PropertyValueFactory<>("mark"));
                loadExamFromDB();

        }


        private void loadStudentsFromDB() {
                fullStudentList.clear();
                try (Connection conn = DBConnection.getConnection();
                     Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery(
                             "SELECT s.student_id, s.fname || ' ' || s.lname AS student_name, s.email, s.b_date, s.address,  t.fname || ' ' || t.lname AS teacher_name,c.c_name " +
                                     "FROM students s " +
                                     "JOIN circle c ON s.circleid = c.circleid " +
                                     "JOIN teacher t ON s.teacher_id = t.teacher_id") ) {

                        while (rs.next()) {
                                Student student = new Student(
                                        rs.getInt("student_id"),
                                        rs.getString("student_name"),
                                        rs.getString("email"),
                                        rs.getString("b_date"),
                                        rs.getString("address"),
                                        rs.getString("teacher_name"),
                                        rs.getString("c_name")
                                );
                                fullStudentList.add(student);
                        }

                        studentable.setItems(fullStudentList);

                } catch (SQLException e) {
                        e.printStackTrace();
                }
        }

        private void loadCircleFromDB() {
                fullCircleList.clear();
                try (Connection conn = DBConnection.getConnection();
                     Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery(
                             "SELECT c.circleid, c.c_name, c.chour, c.numberof_student, t.fname || ' ' || t.lname AS teacher_name " +
                                     "FROM circle c " +
                                     "LEFT JOIN teacher t ON c.circleid = t.circleid " )) {

                        while (rs.next()) {
                                        String teacherName = rs.getString("teacher_name");
                                        if (teacherName == null) {
                                                teacherName = " "; // أو "غير مرتبطة"
                                        }
                                Circle circle = new Circle(
                                        rs.getInt("circleid"),
                                        rs.getString("c_name"),
                                        teacherName,
                                        rs.getString("chour"),
                                        rs.getInt("numberof_student")
                                );
                                fullCircleList.add(circle);
                        }

                       circletable.setItems(fullCircleList);

                } catch (SQLException e) {
                        e.printStackTrace();
                }
        }

        private void loadTeachersFromDB() {
                fullTeacherList.clear();
                try (Connection conn = DBConnection.getConnection();
                     Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery(
                             "SELECT t.teacher_id, t.fname || ' ' || t.lname AS teacher_name, t.email, t.b_date, t.address ,c.c_name " +
                                     "FROM teacher t " +
                                     "JOIN circle c ON t.circleid = c.circleid " ) ) {

                        while (rs.next()) {
                                Teacher teacher = new Teacher(
                                        rs.getInt("teacher_id"),
                                        rs.getString("teacher_name"),
                                        rs.getString("email"),
                                        rs.getString("b_date"),
                                        rs.getString("address"),
                                        rs.getString("c_name")
                                );
                                fullTeacherList.add(teacher);
                        }

                        teachertable.setItems(fullTeacherList);

                } catch (SQLException e) {
                        e.printStackTrace();
                }
        }

        private void loadExamFromDB() {
                fullExamList.clear();
                try (Connection conn = DBConnection.getConnection();
                     Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery(
                             "SELECT s.student_id,  s.fname || ' ' || s.lname AS student_name, e.examid, e.exam_name, ex.mark " +
                                     "FROM stu_exam ex " +
                                     "JOIN students s ON ex.student_id = s.student_id " +
                                     "JOIN exam e ON ex.examid = e.examid")) {

                        while (rs.next()) {
                                Exam exam = new Exam(
                                        rs.getInt("student_id"),
                                        rs.getString("student_name"),
                                        rs.getInt("examid"),
                                        rs.getString("exam_name"),
                                        rs.getDouble("mark")
                                );
                                fullExamList.add(exam);
                        }

                        examtable.setItems(fullExamList);

                } catch (SQLException e) {
                        e.printStackTrace();
                }
        }


        // دالة لمساعدتك على إخفاء كل الجداول والأزرار الخاصة بها
        private void hideAllTablesAndButtons() {
                // الجداول
                SearchStudent_pane.setVisible(false);
                SearchTeacher_pane.setVisible(false);
                searchCirclePane.setVisible(false);
                AddNewMark_Pane.setVisible(false);
                SearchMarkPane.setVisible(false);
                ReportPane.setVisible(false);

                studentable.setVisible(false);
                circletable.setVisible(false);
                teachertable.setVisible(false);
                examtable.setVisible(false);
                // أزرار الطالبات
                add_student.setVisible(false);
                search_stu.setVisible(false);
                update_student.setVisible(false);
                delete_student.setVisible(false);

                // أزرار الحلقات
                add_circle.setVisible(false);
                search_circle.setVisible(false);
                update_circle.setVisible(false);
                delete_circle.setVisible(false);

                // أزرار المشرفات
                add_teacher.setVisible(false);
                search_teach.setVisible(false);
                update_teacher.setVisible(false);
                delete_teacher.setVisible(false);

                // أزرار التقييمات
                add_mark.setVisible(false);
                search_mark.setVisible(false);
                update_mark.setVisible(false);
                delete_mark.setVisible(false);
                certificate.setVisible(false);
        }
}

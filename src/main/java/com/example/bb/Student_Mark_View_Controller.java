package com.example.bb;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import javax.swing.*;

public class Student_Mark_View_Controller implements Initializable {
        @FXML
        private ResourceBundle resources;

        @FXML
        private URL location;

        @FXML
        private Button home;

       @FXML
        private TableView<StudentExamMark> MarksTable;

        @FXML
        private TableColumn<StudentExamMark, Integer> mark_col;

        @FXML
        private TextField memoName_Text;

        @FXML
        private TableColumn<StudentExamMark, String> note_col;

        @FXML
        private TableColumn<StudentExamMark, String> partName_col;

        @FXML
        private Text stuName_text;

        @FXML
        private Text stuid_text;

    private final String url = "jdbc:postgresql://localhost:5432/postgres";
    private final String user = "postgres";
    private final String password = "123456";


    @FXML
        void HomeBtn(ActionEvent event) {
            String type = Session.userType;
            int id = Session.currentUserId;
            Stage currentStage=(Stage)home.getScene().getWindow();
            currentStage.close();

            try {
                if (type.equals("student")) {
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
                            Interface2 controller = loader.getController();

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
                            Interface3 controller = loader.getController();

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


    private void loadStudentMarks(int studentId) {
        String sql = """
                SELECT s.student_id,  s.fname|| ' '|| s.lname AS name, p.m_name, e.mark, ex.exam_name
                FROM students s
                JOIN stu_exam e ON s.student_id = e.student_id
                JOIN exam ex ON e.examid = ex.examid
                JOIN memorization_system p ON s.memorizationid = p.memorizationid
                WHERE s.student_id = ?
                """;

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();

            List<StudentExamMark> markList = new ArrayList<>();
            boolean firstRow = true;

            while (rs.next()) {
                if (firstRow) {
                    // عرض البيانات الأساسية مرة واحدة
                    String n= (rs.getString("name"));
                    stuName_text.setText("اسم الطالبة: "+n);

                  int i= (rs.getInt("student_id"));
                    stuid_text.setText("رقم الطالبة: "+String.valueOf(i));
                    memoName_Text.setText(rs.getString("m_name"));
                    firstRow = false;
                }

                int mark = rs.getInt("mark");
                String examName = rs.getString("exam_name");
                String note = getNote(mark);

                markList.add(new StudentExamMark(examName, mark, note));
            }

            MarksTable.getItems().setAll(markList);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private String getNote(int mark) {
        if (mark >= 90) return "ممتاز جدًا";
        else if (mark >= 80) return "ممتاز";
        else if (mark >= 70) return "جيد جدًا";
        else if (mark >= 60) return "جيد";
        else if (mark >= 50) return "مقبول";
        else return "راسب";
    }


@Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    // ربط الأعمدة
    partName_col.setCellValueFactory(new PropertyValueFactory<>("examName"));
    mark_col.setCellValueFactory(new PropertyValueFactory<>("mark"));
    note_col.setCellValueFactory(new PropertyValueFactory<>("note"));

    loadStudentMarks(Session.currentUserId);

    }
}

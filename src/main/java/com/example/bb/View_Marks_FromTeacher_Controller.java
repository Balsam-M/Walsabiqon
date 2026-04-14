package com.example.bb;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class View_Marks_FromTeacher_Controller implements Initializable {
        @FXML private TableView<MarkModel> marks_table;
        @FXML private TableColumn<MarkModel, Integer> student_id;
        @FXML private TableColumn<MarkModel, String> student_name;
        @FXML private TableColumn<MarkModel, String> part_name;
        @FXML private TableColumn<MarkModel, Integer> marks;
        @FXML private ComboBox<Integer> stu_id;
        @FXML private ComboBox<String> parts;
        @FXML private TextField mark;
        @FXML private Button insert;
        @FXML private Button save;
        @FXML private Button arrow;
        @FXML private Button update;
        @FXML private Button delete;
        @FXML private Pane select_toInsert;
        private String currentOperation = "add"; // "add", "update", "delete"
        private final String url = "jdbc:postgresql://localhost:5432/postgres";
        private final String user = "postgres";
        private final String password = "123456";
        private final ObservableList<MarkModel> marksData = FXCollections.observableArrayList();




        @FXML
        void backArrow(ActionEvent event) {
                Stage currentStage = (Stage) arrow.getScene().getWindow();
                currentStage.close();
                try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/teacher_interface1.fxml"));
                        Parent root = loader.load();
                        Stage mainStage = new Stage();
                        mainStage.setScene(new Scene(root));
                        mainStage.show();
                } catch (IOException e) {
                        e.printStackTrace();
                        showAlert("خطأ", "حدث خطأ أثناء العودة إلى الشاشة السابقة.");
                }
        }


        @FXML
        void insert_mark(ActionEvent event) {
                currentOperation = "add";
                clearForm();
                // إظهار الواجهة أو إعدادها لوضع الإضافة
                select_toInsert.setVisible(true);
                select_toInsert.setManaged(true);
                loadStudentAndParts();
        }

        @FXML
        void update_mark(ActionEvent event) {
                currentOperation = "update";
                // إعداد الواجهة لوضع التحديث (مثلاً تعبئة الحقول من السجل المحدد)
                select_toInsert.setVisible(true);
                select_toInsert.setManaged(true);
                loadStudentAndParts();
        }


        @FXML
        void delete_mark(ActionEvent event) {
                currentOperation = "delete";
                // إعداد الواجهة لوضع الحذف (مثلاً تحديد سجل للحذف)
                select_toInsert.setVisible(true);
                select_toInsert.setManaged(true);
                loadStudentAndParts();
        }

        @FXML
        void save_mark(ActionEvent event) {
                if (stu_id.getValue() == null || parts.getValue() == null || mark.getText().isEmpty()) {
                        showAlert("بيانات ناقصة", "الرجاء تعبئة جميع الحقول المطلوبة");
                        return;
                }

                int studentId = stu_id.getValue();
                String partName = parts.getValue();

                switch(currentOperation) {
                        case "add":
                                addMark(studentId, partName);
                                break;
                        case "update":
                                updateMark(studentId, partName);
                                break;
                        case "delete":
                                deleteMark(studentId, partName);
                                break;
                        default:
                                showAlert("خطأ", "عملية غير معروفة");
                }
                select_toInsert.setVisible(false);
        }

        private void addMark(int studentId, String partName) {
                int markValue;
                try {
                        markValue = Integer.parseInt(mark.getText());
                        if (markValue < 0 || markValue > 100) {
                                showAlert("خطأ", "العلامة يجب أن تكون بين 0 و 100");
                                return;
                        }
                } catch (NumberFormatException e) {
                        showAlert("خطأ", "الرجاء إدخال رقم صحيح في حقل العلامة");
                        return;
                }

                String sql = "INSERT INTO stu_exam (student_id, examid, mark) " +
                        "VALUES (?, (SELECT examid FROM exam WHERE exam_name = ?), ?) " +
                        "ON CONFLICT (student_id, examid) DO UPDATE SET mark = EXCLUDED.mark";

                try (Connection conn = DriverManager.getConnection(url, user, password);
                     PreparedStatement pstmt = conn.prepareStatement(sql)) {

                        pstmt.setInt(1, studentId);
                        pstmt.setString(2, partName);
                        pstmt.setInt(3, markValue);

                        int rows = pstmt.executeUpdate();
                        if (rows > 0) {
                                showAlert("تم", "تمت إضافة العلامة بنجاح");
                                refreshTable();
                                clearForm();
                        } else {
                                showAlert("تنبيه", "هذا السجل موجود بالفعل. يمكنك التحديث بدلاً من الإضافة.");
                        }

                } catch (SQLException e) {
                        showAlert("خطأ", "فشل في الإضافة: " + e.getMessage());
                }
        }

        private void updateMark(int studentId, String partName) {
                int markValue;
                try {
                        markValue = Integer.parseInt(mark.getText());
                        if (markValue < 0 || markValue > 100) {
                                showAlert("خطأ", "العلامة يجب أن تكون بين 0 و 100");
                                return;
                        }
                } catch (NumberFormatException e) {
                        showAlert("خطأ", "الرجاء إدخال رقم صحيح في حقل العلامة");
                        return;
                }

                String sql = "UPDATE stu_exam SET mark = ? " +
                        "WHERE student_id = ? AND examid = (SELECT examid FROM exam WHERE exam_name = ?)";

                try (Connection conn = DriverManager.getConnection(url, user, password);
                     PreparedStatement pstmt = conn.prepareStatement(sql)) {

                        pstmt.setInt(1, markValue);
                        pstmt.setInt(2, studentId);
                        pstmt.setString(3, partName);

                        int rows = pstmt.executeUpdate();
                        if (rows > 0) {
                                showAlert("تم", "تم تحديث العلامة بنجاح");
                                refreshTable();
                                clearForm();
                        } else {
                                showAlert("تنبيه", "هذا السجل غير موجود. يمكنك الإضافة بدلاً من التحديث.");
                        }

                } catch (SQLException e) {
                        showAlert("خطأ", "فشل في التحديث: " + e.getMessage());
                }
        }

        private void deleteMark(int studentId, String partName) {
                String sql = "DELETE FROM stu_exam WHERE student_id = ? AND examid = (SELECT examid FROM exam WHERE exam_name = ?)";

                try (Connection conn = DriverManager.getConnection(url, user, password);
                     PreparedStatement pstmt = conn.prepareStatement(sql)) {

                        pstmt.setInt(1, studentId);
                        pstmt.setString(2, partName);

                        int rows = pstmt.executeUpdate();
                        if (rows > 0) {
                                showAlert("تم", "تم حذف العلامة بنجاح");
                                refreshTable();
                                clearForm();
                        } else {
                                showAlert("تنبيه", "هذا السجل غير موجود للحذف.");
                        }

                } catch (SQLException e) {
                        showAlert("خطأ", "فشل في الحذف: " + e.getMessage());
                }
        }

        private void refreshTable() {
                ObservableList<MarkModel> data = FXCollections.observableArrayList();
                String sql = "SELECT s.student_id, s.fname|| ' '|| s.lname AS name, e.exam_name, se.mark " +
                        "FROM stu_exam se " +
                        "JOIN students s ON se.student_id = s.student_id " +
                        "JOIN exam e ON se.examid = e.examid";

                try (Connection conn = DriverManager.getConnection(url, user, password);
                     Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery(sql)) {

                        while (rs.next()) {
                                int sid = rs.getInt("student_id");
                                String fullName = rs.getString("name");
                                String examName = rs.getString("exam_name");
                                int markVal = rs.getInt("mark");

                                data.add(new MarkModel(sid, fullName, examName, markVal));
                        }

                        marks_table.setItems(data);

                } catch (SQLException e) {
                        showAlert("خطأ", "فشل في تحميل البيانات: " + e.getMessage());
                }
        }

        private void loadMarksFromDB() {
                refreshTable();
        }

        private void clearForm() {
                stu_id.getSelectionModel().clearSelection();
                parts.getSelectionModel().clearSelection();
                mark.clear();
        }

        private void showAlert(String title, String message) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle(title);
                alert.setHeaderText(null);
                alert.setContentText(message);
                alert.showAndWait();
        }




        private void loadStudentAndParts() {
                stu_id.getItems().clear();
                String url = "jdbc:postgresql://localhost:5432/postgres";
                String user = "postgres";
                String password = "123456";

                try (Connection conn = DriverManager.getConnection(url, user, password)) {
                        int circleid = getCircleIdFromSession();

                        PreparedStatement sStmt = conn.prepareStatement("SELECT student_id, fname,lname FROM students WHERE circleid = ?");
                        sStmt.setInt(1, circleid);
                        ResultSet sRs = sStmt.executeQuery();
                        while (sRs.next()) {
                                int id = sRs.getInt("student_id");
                                stu_id.getItems().add(id);
                        }

                        PreparedStatement partStmt = conn.prepareStatement("SELECT exam_name FROM exam ORDER BY examid ASC");
                        ResultSet partRs = partStmt.executeQuery();
                        while (partRs.next()) {
                                parts.getItems().add(partRs.getString("exam_name"));
                        }

                } catch (SQLException e) {
                        e.printStackTrace();
                }
        }


        private int getCircleIdFromSession() {
                int id = -1;
                try (Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
                     PreparedStatement pstmt = con.prepareStatement("SELECT circleid FROM circle WHERE c_name = ?")) {
                        pstmt.setString(1, Session.circleName);
                        ResultSet rs = pstmt.executeQuery();
                        if (rs.next()) {
                                id = rs.getInt("circleid");
                        }
                } catch (SQLException e) {
                        e.printStackTrace();
                }
                return id;
        }


        @Override
        public void initialize(URL url, ResourceBundle resourceBundle) {
                student_id.setCellValueFactory(cellData -> cellData.getValue().getStudentId().asObject());
                student_name.setCellValueFactory(cellData -> cellData.getValue().getStudentName());
                part_name.setCellValueFactory(cellData -> cellData.getValue().getPartName());
                marks.setCellValueFactory(cellData -> cellData.getValue().getMark().asObject());

                marks_table.setItems(marksData);
                loadMarksFromDB();
                // ممكن تهيئ ComboBoxes هنا

    }

    }


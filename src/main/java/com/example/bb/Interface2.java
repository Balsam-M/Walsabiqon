package com.example.bb;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.util.Duration;

import javax.swing.*;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

public class Interface2 implements Initializable {
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField circleName;

    @FXML
    private Button groups;

    @FXML
    private Button home;

    @FXML private Button exam;

    @FXML
    private TextField memoName;

    @FXML
    private Button more;

    @FXML
    private Button notification;

    @FXML
    private TextField teacherName;

    @FXML
    private Text welcome;
    @FXML
    private CheckBox friday_done;

    @FXML
    private CheckBox monday_done;


    @FXML
    private CheckBox saturday_done;


    @FXML
    private CheckBox sunday_done;

    @FXML
    private CheckBox thursday_done;


    @FXML
    private CheckBox tuesday_done;


    @FXML
    private CheckBox wednesday_done;

    @FXML
    void F_done(ActionEvent event) {
        updateProgressInDatabase(Session.currentUserId);
    }

    @FXML
    void m_done(ActionEvent event) {
        updateCount(monday_done);
        updateProgressInDatabase(Session.currentUserId);
    }

    @FXML
    void sat_done(ActionEvent event) {
        updateCount(saturday_done);
        updateProgressInDatabase(Session.currentUserId);
    }

    @FXML
    void sun_done(ActionEvent event) {
        updateCount(sunday_done);
        updateProgressInDatabase(Session.currentUserId);
    }


    @FXML
    void th_done(ActionEvent event) {
        updateProgressInDatabase(Session.currentUserId);
    }

    @FXML
    void tu_done(ActionEvent event) {
        updateCount(tuesday_done);
        updateProgressInDatabase(Session.currentUserId);
    }

    @FXML
    void w_done(ActionEvent event) {
        updateCount(wednesday_done);
        updateProgressInDatabase(Session.currentUserId);
    }

    private void updateCount(CheckBox checkBox) {
        if (checkBox.isSelected()) {
            Session.totalPages += 4;
        } else {
            Session.totalPages -= 4;
        }
        System.out.println("عدد الصفحات التي أنجزها الطالب: " + Session.totalPages);

        if (Session.totalPages >= 16){
            Notification_Interface_Controller.showNotificationById(2);
        }
    }


    private void updateProgressInDatabase(int studentId) {
        try {
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
            PreparedStatement pstmt = con.prepareStatement(
                    "INSERT INTO progress (student_id, sunday, monday, tuesday, wednesday, thursday, friday, saturday) " +
                            "VALUES (?, ?, ?, ?, ?, ?, ?, ?) " +
                            "ON CONFLICT (student_id) DO UPDATE SET " +
                            "sunday = EXCLUDED.sunday, monday = EXCLUDED.monday, tuesday = EXCLUDED.tuesday, " +
                            "wednesday = EXCLUDED.wednesday, thursday = EXCLUDED.thursday, friday = EXCLUDED.friday, saturday = EXCLUDED.saturday"
            );

            pstmt.setInt(1, studentId);
            pstmt.setBoolean(2, sunday_done.isSelected());
            pstmt.setBoolean(3, monday_done.isSelected());
            pstmt.setBoolean(4, tuesday_done.isSelected());
            pstmt.setBoolean(5, wednesday_done.isSelected());
            pstmt.setBoolean(6, thursday_done.isSelected());
            pstmt.setBoolean(7, friday_done.isSelected());
            pstmt.setBoolean(8, saturday_done.isSelected());

            pstmt.executeUpdate();

            pstmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "خطأ أثناء تحديث بيانات التقدم: " + e.getMessage());
        }
    }

    @FXML
    void ExamBtn(ActionEvent event) {
        Stage currentStage=(Stage)exam.getScene().getWindow();
        currentStage.close();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/student_mark_view.fxml"));
            Parent Root = loader.load();
            Stage mainStage= new Stage();
            Scene scene = new Scene(Root);
            mainStage.setScene(scene);
            mainStage.show();
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "حدث خطأ أثناءالانتقال.");
        }
    }


    @FXML
    void GroupsBtn(ActionEvent event) {
        Stage currentStage=(Stage)groups.getScene().getWindow();
        currentStage.close();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/groups_interface.fxml"));
            Parent Root = loader.load();
            Stage mainStage= new Stage();
            Scene scene = new Scene(Root);
            mainStage.setScene(scene);
            mainStage.show();
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "حدث خطأ أثناءالانتقال.");
        }

    }

    @FXML
    void HomeBtn(ActionEvent event) {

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
    void NotificationBtn(ActionEvent event) {
        Stage currentStage=(Stage)notification.getScene().getWindow();
        currentStage.close();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bb/notifacation_interface.fxml"));
            Parent Root = loader.load();
            Stage mainStage= new Stage();
            Scene scene = new Scene(Root);
            mainStage.setScene(scene);
            mainStage.show();
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "حدث خطأ أثناءالانتقال.");
        }

    }


    public void setTeacherName(String name) {
        teacherName.setText("اسم المشرفة: "+name);
    }

    public void setCircleName(String name) {
        circleName.setText("اسم الحلقة: "+name);
    }
    public void setMemoName(String name) {
        memoName.setText("اسم الخطة: "+name);
    }
    public void setWelcome(String name){
        welcome.setText("أهلًا بك  ِ"+name);
    }

    private void loadProgressData(int studentId) {
        try {
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
            PreparedStatement pstmt = con.prepareStatement("SELECT * FROM progress WHERE student_id = ?");
            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                sunday_done.setSelected(rs.getBoolean("sunday"));
                monday_done.setSelected(rs.getBoolean("monday"));
                tuesday_done.setSelected(rs.getBoolean("tuesday"));
                wednesday_done.setSelected(rs.getBoolean("wednesday"));
                thursday_done.setSelected(rs.getBoolean("thursday"));
                friday_done.setSelected(rs.getBoolean("friday"));
                saturday_done.setSelected(rs.getBoolean("saturday"));

                // حسب طريقة حسابك، اعيد حساب total_Pages بناءً على عدد الأيام اللي عليها checkBox مختار
                Session.totalPages = 0;
                if (sunday_done.isSelected()) Session.totalPages += 4;
                if (monday_done.isSelected()) Session.totalPages += 4;
                if (tuesday_done.isSelected()) Session.totalPages += 4;
                if (wednesday_done.isSelected()) Session.totalPages += 4;
                if (saturday_done.isSelected()) Session.totalPages += 4;
                System.out.println("عدد الصفحات التي أنجزها الطالب: " + Session.totalPages);
            }

            rs.close();
            pstmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "خطأ أثناء تحميل بيانات التقدم: " + e.getMessage());
        }
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        Platform.runLater(() -> {
            // سكر كل الستيجات المفتوحة باستثناء الحالي
            for (Window window : Window.getWindows()) {
                if (window instanceof Stage && window != welcome.getScene().getWindow()) {
                    ((Stage) window).close();
                }
            }
        });

        loadProgressData(Session.currentUserId);
        // تأخير لمدة 5 ثواني قبل عرض الإشعار
        PauseTransition delay = new PauseTransition(Duration.seconds(5));
        delay.setOnFinished(event -> {
            if(Session.totalPages<=8){
                Notification_Interface_Controller.showNotificationById(1);
            }
        });
        delay.play();

    }
}

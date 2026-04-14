package com.example.bb;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.application.Platform;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class Chart_Controller implements Initializable {
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private BarChart<String, Number> barChart;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // إعداد المحاور والعنوان
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();

        xAxis.setLabel("اسم الحلقة");
        yAxis.setLabel("متوسط العلامات");

        barChart.setTitle("متوسط علامات كل حلقة");

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("الحلقات");

        try (Connection conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "SELECT c.c_name , AVG(e.mark) AS average_mark " +
                             "FROM circle c " +
                             "JOIN students s ON c.circleid = s.circleid " +
                             "JOIN stu_exam e ON s.student_id = e.student_id " +
                             "GROUP BY c.c_name")) {

            while (rs.next()) {
                String circleName = rs.getString("c_name");
                double avgMark = rs.getDouble("average_mark");
                series.getData().add(new XYChart.Data<>(circleName, avgMark));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        // أضف السلسلة للـ chart مرة واحدة بعد ملء البيانات
        barChart.getData().add(series);

        Platform.runLater(() -> {
            for (XYChart.Data<String, Number> data : series.getData()) {
                if (data.getNode() != null) {
                    data.getNode().setStyle("-fx-bar-fill: #b5c17f;"); // أخضر فاتح
                }
            }

            // تغيير لون المربع تبع الـ Legend
            for (Node node : barChart.lookupAll(".chart-legend-item-symbol")) {
                node.setStyle("-fx-background-color: #b5c17f;");
            }
        });


    } }

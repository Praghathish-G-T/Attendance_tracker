package com.attendance;

import com.attendance.model.*;
import com.attendance.util.HibernateUtil;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import org.hibernate.Session;

import java.util.Date;
import java.util.List;

public class App extends Application {

    private ComboBox<Course> courseBox;
    private ListView<Student> studentList;
    private TextArea resultArea;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Attendance System - Roll: 67, 68, 69");

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));

        Label title = new Label("📚 Student Attendance Tracker");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        HBox courseBox1 = new HBox(10);
        Label courseLabel = new Label("Select Course:");
        courseBox = new ComboBox<>();
        courseBox.setPrefWidth(300);
        loadCourses();
        courseBox1.getChildren().addAll(courseLabel, courseBox);

        Label studentLabel = new Label("Students:");
        studentList = new ListView<>();
        studentList.setPrefHeight(200);
        loadStudents();

        HBox buttonBox = new HBox(10);
        Button presentBtn = new Button("Mark Present");
        Button absentBtn = new Button("Mark Absent");
        Button viewBtn = new Button("View Report");

        presentBtn.setOnAction(e -> markAttendance("PRESENT"));
        absentBtn.setOnAction(e -> markAttendance("ABSENT"));
        viewBtn.setOnAction(e -> viewReport());

        buttonBox.getChildren().addAll(presentBtn, absentBtn, viewBtn);

        resultArea = new TextArea();
        resultArea.setPrefHeight(150);
        resultArea.setEditable(false);

        root.getChildren().addAll(title, courseBox1, studentLabel, 
                                  studentList, buttonBox, resultArea);

        Scene scene = new Scene(root, 600, 600);
        stage.setScene(scene);
        stage.show();
    }

    private void loadCourses() {
        Session session = HibernateUtil.getFactory().openSession();
        List<Course> courses = session.createQuery("FROM Course", Course.class).list();
        courseBox.getItems().addAll(courses);
        session.close();
    }

    private void loadStudents() {
        Session session = HibernateUtil.getFactory().openSession();
        List<Student> students = session.createQuery("FROM Student", Student.class).list();
        studentList.getItems().addAll(students);
        session.close();
    }

    private void markAttendance(String status) {
        Student student = studentList.getSelectionModel().getSelectedItem();
        Course course = courseBox.getValue();

        if (student == null || course == null) {
            resultArea.setText("❌ Please select both course and student!");
            return;
        }

        Session session = HibernateUtil.getFactory().openSession();
        session.beginTransaction();

        Attendance att = new Attendance();
        att.setStudentId(student.getId());
        att.setCourseId(course.getId());
        att.setDate(new Date());
        att.setStatus(status);

        session.save(att);
        session.getTransaction().commit();
        session.close();

        resultArea.setText("✅ Marked " + student.getName() + " as " + status + 
                          " for " + course.getName());
    }

    private void viewReport() {
        Session session = HibernateUtil.getFactory().openSession();
        
        String hql = "SELECT s.rollNumber, s.name, c.name, a.status, a.date " +
                    "FROM Attendance a, Student s, Course c " +
                    "WHERE a.studentId = s.id AND a.courseId = c.id";
        
        List<Object[]> results = session.createQuery(hql).list();
        
        StringBuilder report = new StringBuilder("📊 ATTENDANCE REPORT\n\n");
        for (Object[] row : results) {
            report.append(String.format("%s | %s | %s | %s | %s\n", 
                row[0], row[1], row[2], row[3], row[4]));
        }
        
        resultArea.setText(report.toString());
        session.close();
    }
}
package com.attendance.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Attendance")
public class Attendance {
    @Id
@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "att_gen")
@SequenceGenerator(name = "att_gen", sequenceName = "attendance_seq", allocationSize = 1)
@Column(name = "attendance_id")
private Long id;

    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "course_id")
    private Long courseId;

    @Column(name = "attendance_date")
    @Temporal(TemporalType.DATE)
    private Date date;

    @Column(name = "status")
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
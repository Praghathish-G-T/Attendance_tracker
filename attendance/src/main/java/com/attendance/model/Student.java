package com.attendance.model;

import javax.persistence.*;

@Entity
@Table(name = "Student")
public class Student {
    @Id
@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_gen")
@SequenceGenerator(name = "student_gen", sequenceName = "student_seq", allocationSize = 1)
@Column(name = "student_id")
private Long id;

    @Column(name = "roll_number")
    private String rollNumber;

    @Column(name = "student_name")
    private String name;

    @Column(name = "email")
    private String email;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return rollNumber + " - " + name;
    }
}
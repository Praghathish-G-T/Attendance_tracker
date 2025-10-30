package com.attendance.model;

import javax.persistence.*;

@Entity
@Table(name = "Course")
public class Course {
    @Id
@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "course_gen")
@SequenceGenerator(name = "course_gen", sequenceName = "course_seq", allocationSize = 1)
@Column(name = "course_id")
private Long id;

    @Column(name = "course_code")
    private String code;

    @Column(name = "course_name")
    private String name;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return code + " - " + name;
    }
}
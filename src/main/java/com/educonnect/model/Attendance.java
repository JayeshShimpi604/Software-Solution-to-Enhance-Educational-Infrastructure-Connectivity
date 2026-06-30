package com.educonnect.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "attendance")
public class Attendance {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long studentId;
    private LocalDate date;
    private boolean present;
    private String remarks;

    public Attendance(){}
    public Attendance(Long studentId, LocalDate date, boolean present) {
        this.studentId = studentId;
        this.date = date;
        this.present = present;
    }
    // getters & setters...
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public Long getStudentId(){ return studentId; }
    public void setStudentId(Long studentId){ this.studentId = studentId; }
    public LocalDate getDate(){ return date; }
    public void setDate(LocalDate date){ this.date = date; }
    public boolean isPresent(){ return present; }
    public void setPresent(boolean present){ this.present = present; }
    public String getRemarks(){ return remarks; }
    public void setRemarks(String remarks){ this.remarks = remarks; }
}

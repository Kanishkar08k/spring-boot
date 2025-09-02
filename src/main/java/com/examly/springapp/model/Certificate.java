package com.examly.springapp.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Certificate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentName;
    private String courseName;
    private String dateIssued;
    private String token;

    public Certificate() {
    }

    // Required constructor for tests
    public Certificate(String playerName, String courseName, String dateIssued) {
        this.studentName = playerName;
        this.courseName = courseName;
        this.dateIssued = dateIssued;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getDateIssued() { return dateIssued; }
    public void setDateIssued(String dateIssued) { this.dateIssued = dateIssued; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    // Alias for test compatibility
    public String getPlayerName() {
        return studentName;
    }
}

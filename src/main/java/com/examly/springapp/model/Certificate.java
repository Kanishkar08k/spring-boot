// Certificate.java
package com.examly.springapp.model;

import com.fasterxml.jackson.annotation.JsonAlias;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonAlias({"name", "studentName"})
    private String studentName;

    @JsonAlias({"course", "courseName"})
    private String courseName;

    private String issueDate;
    private String token;

    public Certificate() {}

    public Certificate(String studentName, String courseName, String issueDate) {
        this.studentName = studentName;
        this.courseName = courseName;
        this.issueDate = issueDate;
    }

    public Long getId() {
        return id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    // For tests using playerName
    public String getPlayerName() {
        return this.studentName;
    }

    public void setPlayerName(String playerName) {
        this.studentName = playerName;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}

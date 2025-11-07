package com.tnsif.CertificateService.entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "certificate")
public class Certificate {

    @Id
    @Column(name = "certificate_id")
    private int certificateId;

    @Column(name = "student_name")
    private String studentName;

    @Column(name = "course_name")
    private String courseName;

    @Column(name = "issue_date")
    private String issueDate;

    @Column(name = "expiry_date")
    private String expiryDate;

    @Column(name = "grade")
    private String grade;

    @Column(name = "college_name")
    private String collegeName;

    public Certificate() {
        super();
    }

    public Certificate(int certificateId, String studentName, String courseName, String issueDate,
                       String expiryDate, String grade, String collegeName) {
        super();
        this.certificateId = certificateId;
        this.studentName = studentName;
        this.courseName = courseName;
        this.issueDate = issueDate;
        this.expiryDate = expiryDate;
        this.grade = grade;
        this.collegeName = collegeName;
    }

    public int getCertificateId() {
        return certificateId;
    }

    public void setCertificateId(int certificateId) {
        this.certificateId = certificateId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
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

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    @Override
    public String toString() {
        return "Certificate [certificateId=" + certificateId + ", studentName=" + studentName +
                ", courseName=" + courseName + ", issueDate=" + issueDate +
                ", expiryDate=" + expiryDate + ", grade=" + grade + ", collegeName=" + collegeName + "]";
    }
}

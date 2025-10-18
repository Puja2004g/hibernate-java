package com.bootspring.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "student_certificates")
public class Certificates {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long certificateId;

    private String title;

    private String about;

    private String link;

    @ManyToOne
    @JoinColumn(name = "studentId")
    private Student student;

    public Certificates(String title, String about, String link, Student student) {
        this.title = title;
        this.about = about;
        this.link = link;
        this.student = student;
    }

    public long getCertificateId() {
        return certificateId;
    }

    public void setCertificateId(long certificateId) {
        this.certificateId = certificateId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}

package com.example.models;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

@Entity
public class UploadedFile extends PanacheEntity {

    public String fileName;

    public String filePath;

    public String fileType;

    public Long fileSize;

    @ManyToOne
    @JoinColumn(name = "citizen_id", nullable = false)
    public Citizen citizen;
}
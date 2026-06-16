package com.example.models;

import com.example.models.UploadedFile;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Citizen extends PanacheEntity {

    public String firstName;
    public String lastName;
    public String email;

    @OneToMany(mappedBy = "citizen", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<UploadedFile> uploadedFiles;
}
package com.example.hotelmgmtspring.entity;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int age;
    private String gender;
    private String disease;
    private String phoneNumber;
}

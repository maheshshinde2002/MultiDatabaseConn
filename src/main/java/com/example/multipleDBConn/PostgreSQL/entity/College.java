package com.example.multipleDBConn.PostgreSQL.entity;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.core.SpringVersion;

import java.security.KeyStore;


@Entity
@Table(name = "multiple_college")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class College {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private  String collegeName;
    private String collegeAddress;
    private String collegePhone;
    private  String collegeEmail;






}

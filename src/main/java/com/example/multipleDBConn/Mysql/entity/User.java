package com.example.multipleDBConn.Mysql.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "multiple_users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int id;
    private String username;
    private  String password;
    private String email;


}

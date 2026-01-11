package org.main.handlingsecurity.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Entity
@Table(name = "user_table")

public class User {

    @Id
    @GeneratedValue
    private UUID userId;
    private String fName;
    private String lName;
    private String username;
    private String email;
    private String password;
    private String role;
}

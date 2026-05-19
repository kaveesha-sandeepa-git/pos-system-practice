package com.kaveesha.pos.system.models;

import com.kaveesha.pos.system.domain.UserRole;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long userId;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false,unique = true)
    @Email(message = "email should ebe valid")
    private String email;

    @ManyToOne
//    @JoinColumn(name = "store_id")
    private Store store;

    private String phone;

    @ManyToOne
//    @JoinColumn(name = "branch_id")
    private Branch branch;

    @Column(nullable = false)
    private UserRole role;

    @Column(nullable = false)

    private String password;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastLogin;





}

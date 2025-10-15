package com.mrzod_services.authentication.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "forgot_password_token")
public class ForgotPasswordToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String forgotPasswordToken;

    @ManyToOne()
    @JoinColumn(name = "owner_id")
    private User owner;

    public ForgotPasswordToken( User owner) {
        this.forgotPasswordToken = UUID.randomUUID().toString();
        this.owner = owner;
    }

}

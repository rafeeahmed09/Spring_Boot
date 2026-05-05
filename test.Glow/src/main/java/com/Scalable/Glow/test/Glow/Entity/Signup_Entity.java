package com.Scalable.Glow.test.Glow.Entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Signup")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Signup_Entity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "Signup_id_seq")
    private Long id;
    private String name;
    private double phone;
    private String email;
    private String message;



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPhone() {
        return phone;
    }

    public void setPhone(double phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

package com.example.demoTest123.entity.oneToOne.UserPassport;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="passport")
public class Passport {

    @Id
    @GeneratedValue
    Long id;

    String state;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name="user_Id")
    User user;
}

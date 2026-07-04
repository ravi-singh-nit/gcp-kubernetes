package com.example.demoTest123.entity.oneToOne.UserPassport;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name ="entity_rela_users")
public class User {

    @Id
    @GeneratedValue
    Integer id;

    String name;

    int age;
}

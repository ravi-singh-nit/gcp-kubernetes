package com.example.demoTest123.entity.oneToOne.adharPerson;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name="person")
public class Person {

    @Id
    @GeneratedValue
    Long id;
    String name;

    @JsonBackReference
    @OneToOne(mappedBy = "person")
    Adhar adhar;
}

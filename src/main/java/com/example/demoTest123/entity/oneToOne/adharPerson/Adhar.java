package com.example.demoTest123.entity.oneToOne.adharPerson;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;


@Data
@Entity
@Table(name="adhar")
public class Adhar {

    @Id
    @GeneratedValue
    Long  id;

    @ToString.Exclude
  //  @JsonIgnore
    @JsonManagedReference
    @OneToOne
    @JoinColumn(name="person_id")
    Person person;


}

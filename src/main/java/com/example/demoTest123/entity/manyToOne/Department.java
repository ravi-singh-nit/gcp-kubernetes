package com.example.demoTest123.entity.manyToOne;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name="department")
public class Department {

    @Id
    @GeneratedValue
    Long id;

    String deptName;

    @JsonManagedReference
    @OneToMany(mappedBy = "department", fetch = FetchType.EAGER)
    List<Student> studentList;


}

package com.example.demoTest123.entity.manyToMany;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="movies")
public class Movie {

    @Id
    @GeneratedValue
    Long Id;

    String title;

    @ManyToMany(mappedBy = "movies")
    @JsonManagedReference
    Set<Actor> actors= new HashSet<>();

}

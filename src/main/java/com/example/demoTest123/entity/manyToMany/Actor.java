package com.example.demoTest123.entity.manyToMany;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="actor")
public class Actor {
    @Id
    @GeneratedValue
    Long id;

    String name;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(name = "actor_movie",
            joinColumns = @JoinColumn(name="actor_Id"),
            inverseJoinColumns = @JoinColumn(name="movie_id")
            )
    @JsonBackReference
    Set<Movie> movies=new HashSet();

}

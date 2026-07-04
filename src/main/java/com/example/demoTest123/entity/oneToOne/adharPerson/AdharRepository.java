package com.example.demoTest123.entity.oneToOne.adharPerson;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AdharRepository extends JpaRepository<Adhar,Integer> {

}

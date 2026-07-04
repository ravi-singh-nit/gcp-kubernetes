package com.example.demoTest123.controller;


import com.example.demoTest123.Aop.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/aop")
public class AopController {

    @Autowired
    MovieService movieService;

    @GetMapping("/createMovie")
    public String createMovie(){
        movieService.addMovie("Dhurandhar ");
        return "movie created";
    }


}

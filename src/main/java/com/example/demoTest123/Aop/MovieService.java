package com.example.demoTest123.Aop;


import org.springframework.stereotype.Service;

@Service
public class MovieService {

    public void addMovie(String movie){
        System.out.println("Movie added "+ movie);

    }
}

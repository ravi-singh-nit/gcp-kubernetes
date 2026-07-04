package com.example.demoTest123.controller;

import com.example.demoTest123.entity.manyToMany.Actor;
import com.example.demoTest123.entity.manyToMany.ActorRepository;
import com.example.demoTest123.entity.manyToMany.Movie;
import com.example.demoTest123.entity.manyToMany.MovieRepository;
import com.example.demoTest123.entity.manyToOne.Department;
import com.example.demoTest123.entity.manyToOne.DepartmentRepository;
import com.example.demoTest123.entity.manyToOne.Student;
import com.example.demoTest123.entity.manyToOne.StudentRepository;
import com.example.demoTest123.entity.oneToOne.UserPassport.Passport;
import com.example.demoTest123.entity.oneToOne.UserPassport.PassportRepository;
import com.example.demoTest123.entity.oneToOne.UserPassport.User;
import com.example.demoTest123.entity.oneToOne.UserPassport.UserRepository;
import com.example.demoTest123.entity.oneToOne.adharPerson.Adhar;
import com.example.demoTest123.entity.oneToOne.adharPerson.AdharRepository;
import com.example.demoTest123.entity.oneToOne.adharPerson.Person;
import com.example.demoTest123.entity.oneToOne.adharPerson.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/createRelation")
public class EntittyrelationController {

    @Autowired
    AdharRepository adharRepository;

    @Autowired
    PersonRepository personRepository;

    @GetMapping("/get")
    public Object getRelation(){
        Adhar adhar = new Adhar();
       // adhar.setId(1);

        Person person = new Person();
       // person.setId(1);
        person.setName("Ravi");

        personRepository.save(person);

        adhar.setPerson(person);

        return adharRepository.save(adhar);

    }

    @GetMapping("/adhar/{id}")
    public Object getAddharObject(@PathVariable int id){
        Optional<Adhar> adhar= adharRepository.findById(id);
        if(adhar.isPresent()){
         //   System.out.println(adhar);
            return adhar.get();
        }
        System.out.println("did not find any addhar object");
        return null;

    }

    @GetMapping("/person/{id}")
    public Object getPerson(@PathVariable int id){
        Optional<Person> person= personRepository.findById(id);
        if(person.isPresent()){
         //   System.out.println(person);
            return person.get();
        }
        System.out.println("did not find any person object");
        return null;

    }


    @Autowired
    PassportRepository passportRepository;

    @Autowired
    UserRepository userRepository;

    @PostMapping("/create/passportUser")
    public Object createPassportUser(){
        Passport passport = new Passport();
        User user = new User();
        user.setName("Sam Singh");
        user.setAge(32);
        passport.setUser(user);
        return passportRepository.save(passport);

    }

    //many to one
    @Autowired
    StudentRepository studentRepository;

    @Autowired
    DepartmentRepository departmentRepository;

    @PostMapping("/create/studentDept")
    public Object createManyToOneRelation(){
        Student s1= new Student();
        s1.setName("ravi ji");

        Department d1= new Department();
        d1.setDeptName("Developer");

        s1.setDepartment(d1);

        return studentRepository.save(s1);
    }

    @GetMapping("/get/student/{id}")
    public Object getStudnert(@PathVariable int id){
        return studentRepository.findById((long)id).get();
    }

    @GetMapping("/get/department/{id}")
    public Object getDepartment(@PathVariable int id){
        return departmentRepository.findById((long)id).get();
    }


    @Autowired
    ActorRepository actorRepository;

    @Autowired
    MovieRepository movieRepository;


    @PostMapping("/createMovie")
    public Object createMovie(){
        Actor actor= new Actor();
        actor.setName("Govinda");

        Movie movie2= new Movie();
        Movie movie1= new Movie();

        movie1.setTitle("Coolie No 1");
        movie2.setTitle("hero no 1");

        actor.getMovies().add(movie1);
        actor.getMovies().add(movie2);

        return actorRepository.save(actor);
    }

    @GetMapping("/movie/{id}")
    public Object getMovie(@PathVariable long id){
        return movieRepository.findById(id).get();
    }

    @GetMapping("/actor/{id}")
    public Object getActor(@PathVariable long id){
        return actorRepository.findById(id).get();
    }

}

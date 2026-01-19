package com.example.JPADemo.controller;


import com.example.JPADemo.model.Person;
import com.example.JPADemo.service.IPersonService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/demoJPA")
public class PersonController {

    private final IPersonService personService;

    public PersonController(IPersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/persons")
    public List<Person> getALL (){
        return personService.getPerson();
    }

    @GetMapping("/persons/{id}")
    public Person getById (@PathVariable Long id){
        return personService.findPerson(id);
    }

    @PostMapping("/persons")
    public String savePerson (@RequestBody Person person){
        personService.savePerson(person);
        return "Persona creada correctamente";
    }

    @PatchMapping("/{id}")
    public Person updatePerson ( @PathVariable Long id,@RequestBody Person person){
        return personService.updatePerson( person, id);
    }

    @DeleteMapping("/persons/{id}")
    public String deletePerson (@PathVariable Long id) {
        personService.deletePerson(id);
        return "Persona eliminada correctamente";
    }
}


// patch es solo una parte de lo q actualiza, no es necesario mandar todo el objeto
// PUT actualiza todo el objeto, es decir, si un campo no viene en el request, lo pone en null
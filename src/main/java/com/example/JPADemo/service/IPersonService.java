package com.example.JPADemo.service;

import com.example.JPADemo.model.Person;

import java.util.List;

public interface IPersonService {
    //metodo para traer todas las personas
    public List<Person> getPerson ();

    //metodo para traer una persona en especifico
    public Person findPerson (Long id);

    //metodo para guardar una personas
    public void savePerson (Person person);

    //metodo para eliminar una persona
    public void deletePerson (Long id);

    //metodo para actualizar una persona
    public Person updatePerson (Person datosNuevos, Long id);
}

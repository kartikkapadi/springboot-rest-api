package com.jsp.REST_API_ResponseWith_Exception5.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jsp.REST_API_ResponseWith_Exception5.entity.Animal;
import com.jsp.REST_API_ResponseWith_Exception5.service.AnimalService;

@RestController
public class Controller {

    @Autowired
    private AnimalService service;

    @PostMapping("/save")
    public ResponseEntity<Animal> save(@RequestBody Animal animal) {

        return new ResponseEntity<>(
                service.save(animal),
                HttpStatusCode.valueOf(201));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Animal> getById(@PathVariable int id) {

        return ResponseEntity.ok(service.getById(id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Animal> deleteById(@PathVariable int id) {

        return ResponseEntity.ok(service.deleteById(id));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Animal>> findAll() {

        return ResponseEntity.ok(service.findAll());
    }

    @PatchMapping("/update/{id}/{type}")
    public ResponseEntity<Animal> updateType(
            @PathVariable int id,
            @PathVariable String type) {

        return ResponseEntity.ok(
                service.updateTypeBasedOnId(id, type));
    }

    @PutMapping("/put")
    public ResponseEntity<Animal> update(
            @RequestBody Animal animal) {

        return ResponseEntity.ok(
                service.completeUpdate(animal));
    }
}

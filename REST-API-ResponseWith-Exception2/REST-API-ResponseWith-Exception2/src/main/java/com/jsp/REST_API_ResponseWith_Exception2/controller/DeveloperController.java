package com.jsp.REST_API_ResponseWith_Exception2.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jsp.REST_API_ResponseWith_Exception2.config.Developer;
import com.jsp.REST_API_ResponseWith_Exception2.service.DeveloperService;

@RestController
public class DeveloperController {

    @Autowired
    private DeveloperService service;

    @PostMapping("/save")
    public ResponseEntity<Developer> post(@RequestBody Developer developer) {
        service.save(developer);
        return new ResponseEntity<>(developer, HttpStatusCode.valueOf(200));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Developer> getById(@PathVariable int id) {

        Developer developer = service.getById(id);
        return new ResponseEntity<>(developer, HttpStatusCode.valueOf(200));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Developer> deleteById(@PathVariable int id) {

        Developer developer = service.deleteById(id);
        return new ResponseEntity<>(developer, HttpStatusCode.valueOf(200));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Developer>> findAll() {

        List<Developer> list = service.getAll();
        return new ResponseEntity<>(list, HttpStatusCode.valueOf(200));
    }

    @PatchMapping("/update/{id}/{loc}")
    public ResponseEntity<Developer> updatePartial(
            @PathVariable int id,
            @PathVariable String loc) {

        Developer developer = service.partialUpdate(id, loc);
        return new ResponseEntity<>(developer, HttpStatusCode.valueOf(200));
    }

    @PutMapping("/put")
    public ResponseEntity<Developer> update(
            @RequestBody Developer developer) {

        Developer update = service.update(developer);
        return new ResponseEntity<>(update, HttpStatusCode.valueOf(200));
    }
}
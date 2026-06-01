package com.jsp.REST_API_ResponseWith_Exception4.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jsp.REST_API_ResponseWith_Exception4.config.Bank;
import com.jsp.REST_API_ResponseWith_Exception4.service.Service;


@RestController
public class Controller {

    @Autowired
    private Service service;

    @PostMapping("/save")
    public ResponseEntity<Bank> save(@RequestBody Bank bank) {

        service.save(bank);

        return new ResponseEntity<>(bank,
                HttpStatusCode.valueOf(201));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Bank> getById(@PathVariable int id) {

        Bank bank = service.getById(id);

        return new ResponseEntity<>(bank,
                HttpStatusCode.valueOf(200));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Bank> deleteById(@PathVariable int id) {

        Bank bank = service.deleteById(id);

        return new ResponseEntity<>(bank,
                HttpStatusCode.valueOf(200));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Bank>> findAll() {

        List<Bank> list = service.findAll();

        return new ResponseEntity<>(list,
                HttpStatusCode.valueOf(200));
    }

    @PatchMapping("/update/{id}/{branch}")
    public ResponseEntity<Bank> updatePartial(
            @PathVariable int id,
            @PathVariable String branch) {

        Bank bank = service.updateBranchBasedOnId(id, branch);

        return new ResponseEntity<>(bank,
                HttpStatusCode.valueOf(200));
    }

    @PutMapping("/put")
    public ResponseEntity<Bank> update(@RequestBody Bank bank) {

        Bank update = service.completeUpdate(bank);

        return new ResponseEntity<>(update,
                HttpStatusCode.valueOf(200));
    }
}

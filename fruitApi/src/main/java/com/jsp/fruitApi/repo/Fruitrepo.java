package com.jsp.fruitApi.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.fruitApi.entity.Fruit;

public interface Fruitrepo extends JpaRepository<Fruit, Integer> {

}

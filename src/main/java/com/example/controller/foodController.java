package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import food.Food;
import food.DTO.FoodRespondeDTO;
import food.Repository.FoodRepository;

@RestController

@RequestMapping("food")
public class foodController {

    @Autowired
    private FoodRepository repository;

    @GetMapping
    public List<FoodRespondeDTO> getAll(){
        List<FoodRespondeDTO> foodList = repository.findAll().stream().map(FoodRespondeDTO::new).toList();
        return foodList;
    }
}

package com.toyreview.api.controllers;

import com.toyreview.api.Models.Toy;
import com.toyreview.api.service.ToyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import com.toyreview.api.dto.ToyDto;

import java.util.Optional;

@RestController
@RequestMapping("/api/")
public class ToyController {

    private ToyService toyService;

    @Autowired
    public ToyController(ToyService toyService) {
        this.toyService = toyService;
    }

    @GetMapping("toy")
    public ResponseEntity<List<ToyDto>> getToy(){
        return new ResponseEntity<>(toyService.getAllToys(), HttpStatus.OK);
    }

    @GetMapping("toy/{id}")
    public ResponseEntity<ToyDto> toyDetail(@PathVariable int id){
        return ResponseEntity.ok(toyService.getToyById(id));
    }

    @PostMapping("toy/create")
    public ResponseEntity<ToyDto> createToy(@RequestBody ToyDto ToyDto){
       return new ResponseEntity<>(toyService.createToy(ToyDto), HttpStatus.CREATED);
    }

    @PutMapping("toy/{id}/update")
    public ResponseEntity<ToyDto> updateToy(@PathVariable("id") int toyId, @RequestBody ToyDto toyDto){
        ToyDto response = toyService.updateToy(toyDto, toyId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("toy/{id}/delete")
    public ResponseEntity<String> deleteToy(@PathVariable("id") int toyId){
        toyService.deleteToyById(toyId);
        return new ResponseEntity<>("Deleted", HttpStatus.OK);
    }

    @DeleteMapping("toy/delete")
    public ResponseEntity<String> deleteAllToys(){
        toyService.deleteAllToys();
        return new ResponseEntity<>("All Elements are deleted", HttpStatus.OK);
    }
}

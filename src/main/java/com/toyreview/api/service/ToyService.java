package com.toyreview.api.service;

import com.toyreview.api.dto.ToyDto;

import java.util.List;

public interface ToyService {
    ToyDto createToy(ToyDto ToyDto);
    List<ToyDto> getAllToys();
    ToyDto getToyById(Integer id);
    ToyDto updateToy(ToyDto toyDto, int id);
    void deleteToyById(Integer toyId);
    void deleteAllToys();
}

package com.toyreview.api.service.impl;

import com.toyreview.api.Models.Toy;
import com.toyreview.api.dto.ToyDto;
import com.toyreview.api.exceptions.ToyNotFoundException;
import com.toyreview.api.repository.ToyRepository;
import com.toyreview.api.service.ToyService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class ToyServiceImpl implements ToyService {

    private ToyRepository toyRepository;

    public ToyServiceImpl(ToyRepository toyRepository) {
        this.toyRepository = toyRepository;
    }

    @Override
    public ToyDto getToyById(Integer id) {
        Toy toy = toyRepository.findById(id).orElseThrow(() -> new ToyNotFoundException("Toy Could not be Found"));
        return mapToDto(toy);
    }

    @Override
    public List<ToyDto> getAllToys() {
        List<Toy> toy = toyRepository.findAll();
        return toy.stream().map(t ->mapToDto(t)).collect(Collectors.toList());

    }

    @Override
    public ToyDto createToy(ToyDto ToyDto) {
        Toy toy = new Toy();
        toy.setName(ToyDto.getName());
        toy.setType(ToyDto.getType());

        Toy newToy = toyRepository.save(toy);

        ToyDto toyResponse = new ToyDto();

        toyResponse.setName(newToy.getName());
        toyResponse.setId(newToy.getId());
        toyResponse.setType(newToy.getType());

        return toyResponse;
    }

    @Override
    public ToyDto updateToy(ToyDto toyDto, int id) {
        Toy toy = toyRepository.findById(id).orElseThrow(() -> new ToyNotFoundException("Toy Could not be Updated"));
        toy.setName(toyDto.getName());
        toy.setType(toyDto.getType());

        Toy updatedToy = toyRepository.save(toy);
        ToyDto toyResponse = new ToyDto();
        return mapToDto(updatedToy);
    }

    @Override
    public void deleteToyById(Integer id) {
        Toy toy = toyRepository.findById(id).orElseThrow(() -> new ToyNotFoundException("Toy Could not be Deleted"));
        toyRepository.delete(toy);
    }

    @Override
    public void deleteAllToys() {
        toyRepository.deleteAll();
    }


    private ToyDto mapToDto(Toy toy) {
        ToyDto toyDto = new ToyDto();
        toyDto.setName(toy.getName());
        toyDto.setType(toy.getType());
        toyDto.setId(toy.getId());
        return toyDto;
    }
        private Toy mapToEntity(ToyDto toyDto) {
        Toy toy = new Toy();
        toy.setName(toyDto.getName());
        toy.setType(toyDto.getType());
        toy.setId(toyDto.getId());
        return toy;
    }
}

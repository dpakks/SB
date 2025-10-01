package com.toyreview.api.repository;

import com.toyreview.api.Models.Toy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToyRepository extends JpaRepository<Toy, Integer> {

}


package com.nk.pc_customise.repository;

import com.nk.pc_customise.model.Component;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComponentRepository extends JpaRepository<Component, Long> {

    List<Component> findByType(String type);
}
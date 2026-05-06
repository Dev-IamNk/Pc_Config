package com.nk.pc_customise.repository;

import com.nk.pc_customise.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Buildrepository extends JpaRepository<Build, Long> {

    List<Build> findByUserEmail(String email);
}
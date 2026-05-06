package com.nk.pc_customise.service;

import com.nk.pc_customise.model.Component;
import com.nk.pc_customise.repository.ComponentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComponentService {

    @Autowired
    private ComponentRepository repo;

    public Component add(Component c) {
        return repo.save(c);
    }

    public List<Component> getAll() {
        return repo.findAll();
    }

    public List<Component> getByType(String type) {
        return repo.findByType(type);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
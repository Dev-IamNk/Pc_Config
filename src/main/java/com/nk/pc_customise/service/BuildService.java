package com.nk.pc_customise.service;

import com.nk.pc_customise.model.Build;
import com.nk.pc_customise.model.Component;
import com.nk.pc_customise.repository.Buildrepository;
import com.nk.pc_customise.repository.ComponentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuildService {

    @Autowired
    private Buildrepository buildRepo;

    @Autowired
    private ComponentRepository componentRepo;

    public Build createBuild(String email, String buildName, List<Long> componentIds) {

        List<Component> components = componentRepo.findAllById(componentIds);

        double total = components.stream()
                .mapToDouble(Component::getPrice)
                .sum();

        Build build = new Build();
        build.setBuildName(buildName);
        build.setUserEmail(email);
        build.setComponents(components);
        build.setTotalPrice(total);

        return buildRepo.save(build);
    }

    public List<Build> getUserBuilds(String email) {
        return buildRepo.findByUserEmail(email);
    }
}
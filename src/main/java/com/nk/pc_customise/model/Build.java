package com.nk.pc_customise.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "builds")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Build {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String buildName;

    private String userEmail; // simple mapping (no complex relations now)

    @ManyToMany
    private List<Component> components;

    private double totalPrice;
}
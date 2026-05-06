package com.nk.pc_customise.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "components")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Component {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;        // Intel i5, RTX 4060 etc
    private String type;        // CPU, GPU, RAM, STORAGE
    private double price;

    private String specs;       // optional (like 16GB DDR4, 1TB SSD)
}
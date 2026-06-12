package com.example.demo.station.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@EqualsAndHashCode
@Accessors(chain = true)
public class MaterialModel implements Serializable {
    private static final long serialVersionUID=1L;

    private String id;

    private String name;

    private String code;

    private Float totalDosage;
}

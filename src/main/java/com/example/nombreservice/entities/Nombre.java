package com.example.nombreservice.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Nombre {

    private double a;
    private double b;
    public Nombre(double a, double b) {
        this.a = a;
        this.b = b;
    }

}

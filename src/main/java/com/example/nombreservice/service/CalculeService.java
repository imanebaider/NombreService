package com.example.nombreservice.service;
import com.example.nombreservice.entities.Nombre;
import org.springframework.stereotype.Service;
@Service
public class CalculeService {
    public  double somme(Nombre  n1) {
        return n1.getA() + n1.getA();
    }
}

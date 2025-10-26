package com.example.nombreservice.web;


import com.example.nombreservice.entities.Nombre;
import com.example.nombreservice.service.CalculeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/calculs")
public class API {
   private CalculeService calculeService;
   public API(CalculeService calculeService) {
       this.calculeService = calculeService;
   }
   @PostMapping
    public ResponseEntity<Double> calcul(@RequestBody Nombre nombres) {
       Double somme = calculeService.somme(nombres );
       if(nombres!=null) return  ResponseEntity.ok(somme);
       else return  ResponseEntity.internalServerError().build();
   }
}

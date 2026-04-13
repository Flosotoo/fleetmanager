package com.caso1.fleetmanager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.caso1.fleetmanager.model.Auto;
import com.caso1.fleetmanager.service.AutoService;

import jakarta.validation.Valid;



@RestController
@RequestMapping("/api/v1/autitos")
public class AutoController {
    @Autowired
    private AutoService autoService;

    @GetMapping
    public ResponseEntity<?> getAutos(){
        List<Auto> lista = autoService.readAll();
        if(lista.isEmpty()){
            return ResponseEntity.status(404).body("No hay autitos disponibles");
        }
        return ResponseEntity.ok(lista);
    }

    @PostMapping
    public ResponseEntity <String> postAuto (@Valid @RequestBody Auto auto){
        Auto creado = autoService.create(auto);
        if(creado == null){
            return ResponseEntity.status(409).body("Ya existe un auto con la patente registrada");
        }
        return ResponseEntity.ok("Auto agregado existosamente");
    }

    @PutMapping("{patente}")
    public ResponseEntity<?> putAuto(@PathVariable String patente, @Valid @RequestBody Auto auto){
        Auto actualizado = autoService.update(patente, auto);
        if(actualizado == null){
            return ResponseEntity.status(404).body("No encontrado");
        }
        return ResponseEntity.ok(actualizado);
    }

    @GetMapping("{patente}")
    public ResponseEntity<?> getAutoByPatente(@PathVariable String patente){
        Auto auto = autoService.readByPatente(patente);
        if(auto == null){
            return ResponseEntity.status(404).body("Autos no encontrados");
        }
        return ResponseEntity.ok(auto);
    }

    @DeleteMapping("{patente}")
    public ResponseEntity <String> deleteAuto(@PathVariable String patente){
        return ResponseEntity.ok(autoService.delete(patente));
    }
    
    @GetMapping("inicializar")
    public ResponseEntity <String> inicializar(){
        autoService.seed();
        return ResponseEntity.ok("Libros cargados correctamente");
    }
    
    
}

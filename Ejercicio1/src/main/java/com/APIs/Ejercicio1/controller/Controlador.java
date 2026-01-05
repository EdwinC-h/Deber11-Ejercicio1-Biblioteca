package com.APIs.Ejercicio1.controller;

import com.APIs.Ejercicio1.model.Libro;
import lombok.Getter;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class Controlador {
    private List<Libro> listaLibros= new ArrayList<>();

    public Controlador(){
        listaLibros.add(new Libro("0001", "978-00001","Pedro Páramo","Juan Rulfo", 1967,true));
        listaLibros.add(new Libro("0002", "978-00002","Un mundo feliz","Aldous Huxley ", 1988,true));
        listaLibros.add(new Libro("0003", "978-00003","The Hobbit","J.R.R. Tolkien", 1961,false));
        listaLibros.add(new Libro("0004", "978-00004","El señor de los anillos","J.R.R. Tolkien", 1927,false));
        listaLibros.add(new Libro("0005", "978-00005","El principito","Antoine de Saint-Exupéry", 1914,true));

    }

    @GetMapping("/libros")
    ResponseEntity<List> devolverLibros(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content_Type","application/json")
                .header("Cache-Control","no-cache")
                .header("X-App-Version","1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body(listaLibros);
    }

    @GetMapping("/libros/{id}")
    public ResponseEntity<Libro> libroPorId(@PathVariable String id){
        List<Libro> resultado = new ArrayList<>();
        for (Libro i : listaLibros){
            if(i.getId().equals(id)){
                resultado.add(i);
            }
        }
        if(resultado.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content_Type","application/json")
                .header("Cache-Control","no-cache")
                .header("X-App-Version","1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body( resultado.get(0));
    }

    @GetMapping("/libros/buscar")
    public ResponseEntity<List<Libro>> buscarLibro(@RequestParam String autor, @RequestParam(required = false) Integer anioPublicacion){
        List<Libro> resultado = new ArrayList<>();
        for (Libro i: listaLibros){
            if(i.getAutor().equalsIgnoreCase(autor) && (anioPublicacion == null || i.getAnioPublicacion() == anioPublicacion)){
                resultado.add(i);
            }
        }
        if (resultado.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content_Type", "application/json")
                .header("Cache-Control", "no-cache")
                .header("X-App-Version", "1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body(resultado);
    }

    @PostMapping("/librosPost")
    public ResponseEntity<Libro> crearLibro(@RequestBody Libro librito){
        listaLibros.add(librito);
        System.out.println("Libro creado");
        System.out.println("ID: " + librito.getId());
        System.out.println("ISBN: " + librito.getIsbn());
        System.out.println("Titulo: " + librito.getTitulo());
        System.out.println("Autor: " + librito.getAutor());
        System.out.println("Año de Publicacion: " + librito.getAnioPublicacion());
        System.out.println("Disponible: " + librito.isDisponible());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("Content_Type","application/json")
                .header("Cache-Control","no-cache")
                .header("X-App-Version","1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body(librito);
    }
}

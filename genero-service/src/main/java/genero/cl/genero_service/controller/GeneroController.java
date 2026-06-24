package genero.cl.genero_service.controller;


import genero.cl.genero_service.model.Genero;
import genero.cl.genero_service.service.GeneroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/generos")
@RequiredArgsConstructor
public class GeneroController {

    private final GeneroService generoService;

    @GetMapping
    public ResponseEntity<List<Genero>>
    listar() {

        return ResponseEntity.ok(
                generoService.findAll()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Genero>
    buscar(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                generoService.findById(id)
        );
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Genero>>
    buscarPorNombre(
            @RequestParam String nombre) {

        return ResponseEntity.ok(
                generoService
                        .buscarPorNombre(
                                nombre
                        )
        );
    }
    @GetMapping("/info")
    public ResponseEntity<Map<String, String>>
    info() {
        Map<String, String>
                informacion =
                new HashMap<>();
        informacion.put(
                "microservicio",
                "genero-service"
        );
        informacion.put(
                "estado",
                "activo"
        );
        informacion.put(
                "version",
                "1.0"
        );
        informacion.put(
                "puerto",
                "8094"
        );
        return ResponseEntity.ok(
                informacion
        );
    }
    @PostMapping
    public ResponseEntity<Genero>
    guardar(
            @Valid
            @RequestBody Genero genero) {

        return ResponseEntity
                .status(
                        HttpStatus.CREATED
                )
                .body(
                        generoService
                                .save(genero)
                );
    }
    @PutMapping("/{id}")
    public ResponseEntity<Genero>
    actualizar(
            @PathVariable Long id,

            @Valid
            @RequestBody Genero genero) {
        return ResponseEntity.ok(
                generoService
                        .update(
                                id,
                                genero
                        )
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    eliminar(
            @PathVariable Long id) {

        generoService.delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}

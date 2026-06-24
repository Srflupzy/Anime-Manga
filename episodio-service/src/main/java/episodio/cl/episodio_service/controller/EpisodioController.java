package episodio.cl.episodio_service.controller;


import episodio.cl.episodio_service.model.Episodio;
import episodio.cl.episodio_service.service.EpisodioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/episodios")
@RequiredArgsConstructor
public class EpisodioController {

    private final EpisodioService episodioService;

    @GetMapping
    public ResponseEntity<List<Episodio>> listar() {
        return ResponseEntity.ok(
                episodioService.findAll()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Episodio> buscar(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                episodioService.findById(id)
        );
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Episodio>>
    buscarPorTitulo(
            @RequestParam String titulo) {

        return ResponseEntity.ok(
                episodioService
                        .buscarPorTitulo(
                                titulo
                        )
        );
    }

    @GetMapping("/temporada/{temporadaId}")
    public ResponseEntity<List<Episodio>>
    buscarPorTemporada(
            @PathVariable Long temporadaId) {

        return ResponseEntity.ok(
                episodioService
                        .buscarPorTemporada(
                                temporadaId
                        )
        );
    }

    @GetMapping("/mas-largo")
    public ResponseEntity<Episodio>
    episodioMasLargo() {

        return ResponseEntity.ok(
                episodioService
                        .episodioMasLargo()
        );
    }

    @GetMapping("/info")
    public ResponseEntity<Map<String, String>>
    info() {

        Map<String, String> informacion =
                new HashMap<>();

        informacion.put(
                "microservicio",
                "episodio-service"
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
                "8091"
        );

        return ResponseEntity.ok(
                informacion
        );
    }

    @PostMapping
    public ResponseEntity<Episodio>
    guardar(

            @RequestParam
            String rol,

            @Valid
            @RequestBody
            Episodio episodio) {

        if (!rol.equalsIgnoreCase(
                "ADMIN")) {

            throw new RuntimeException(
                    "No tienes permisos"
            );
        }

        return ResponseEntity
                .status(
                        HttpStatus.CREATED
                )
                .body(
                        episodioService
                                .save(
                                        episodio
                                )
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Episodio>
    actualizar(

            @PathVariable Long id,

            @RequestParam
            String rol,

            @Valid
            @RequestBody
            Episodio episodio) {

        if (!rol.equalsIgnoreCase(
                "ADMIN")) {

            throw new RuntimeException(
                    "No tienes permisos"
            );
        }

        return ResponseEntity.ok(
                episodioService
                        .update(
                                id,
                                episodio
                        )
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    eliminar(

            @PathVariable Long id,

            @RequestParam
            String rol) {

        if (!rol.equalsIgnoreCase(
                "ADMIN")) {

            throw new RuntimeException(
                    "No tienes permisos"
            );
        }

        episodioService
                .delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}

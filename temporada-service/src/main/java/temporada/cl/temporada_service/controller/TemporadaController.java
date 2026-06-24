package temporada.cl.temporada_service.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import temporada.cl.temporada_service.dto.TemporadaDTO;
import temporada.cl.temporada_service.model.Temporada;
import temporada.cl.temporada_service.service.TemporadaService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/temporadas")
@RequiredArgsConstructor
public class TemporadaController {

    private final TemporadaService temporadaService;


    @GetMapping
    public ResponseEntity<List<TemporadaDTO>>
    listar() {
        return ResponseEntity.ok(
                temporadaService.findAllConNombre()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<TemporadaDTO>
    buscar(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                temporadaService
                        .findByIdConAnime(id)
        );
    }
    @GetMapping("/buscar")
    public ResponseEntity<List<Temporada>>
    buscarPorNumero(
            @RequestParam Integer numero) {

        return ResponseEntity.ok(
                temporadaService
                        .buscarPorNumero(numero)
        );
    }
    @GetMapping("/anime/{animeId}")
    public ResponseEntity<List<TemporadaDTO>>
    buscarPorAnime(
            @PathVariable Long animeId) {

        return ResponseEntity.ok(
                temporadaService
                        .buscarPorAnimeConNombre(
                                animeId
                        )
        );
    }

    @GetMapping("/anime/{animeId}/numero/{numero}")
    public ResponseEntity<Temporada>
    buscarTemporadaEspecifica(
            @PathVariable Long animeId,
            @PathVariable Integer numero) {

        return ResponseEntity.ok(
                temporadaService
                        .buscarTemporadaEspecifica(
                                animeId,
                                numero
                        )
        );
    }
    @GetMapping("/info")
    public ResponseEntity<Map<String, String>>
    info() {

        Map<String, String> informacion =
                new HashMap<>();

        informacion.put(
                "microservicio",
                "temporada-service"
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
    public ResponseEntity<Temporada>
    guardar(
            @Valid
            @RequestBody Temporada temporada) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        temporadaService
                                .save(temporada)
                );
    }
    @PutMapping("/{id}")
    public ResponseEntity<Temporada>
    actualizar(
            @PathVariable Long id,
            @Valid
            @RequestBody Temporada temporada) {

        return ResponseEntity.ok(
                temporadaService
                        .update(id, temporada)
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    eliminar(
            @PathVariable Long id) {

        temporadaService.delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}

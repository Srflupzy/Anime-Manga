package anime.cl.anime_service.controller;


import anime.cl.anime_service.dto.AnimeDTO;
import anime.cl.anime_service.model.Anime;
import anime.cl.anime_service.service.AnimeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/animes")
@RequiredArgsConstructor
public class AnimeController {

    private final AnimeService animeService;

    @GetMapping
    public ResponseEntity<List<AnimeDTO>> listar() {
        return ResponseEntity.ok(
                animeService.findAll()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnimeDTO> buscar(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                animeService.findById(id)
        );
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<AnimeDTO>>
    buscarPorTitulo(
            @RequestParam String titulo) {

        return ResponseEntity.ok(
                animeService.buscarPorTitulo(
                                titulo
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
                "anime-service"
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
                "8090"
        );

        return ResponseEntity.ok(
                informacion
        );
    }

    @PostMapping
    public ResponseEntity<Anime>
    guardar(

            @RequestParam
            String rol,

            @Valid
            @RequestBody
            Anime anime) {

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
                        animeService
                                .save(anime)
                );

    }
    @PutMapping("/{id}")
    public ResponseEntity<Anime>
    actualizar(
            @PathVariable Long id,

            @Valid
            @RequestBody Anime anime) {

        return ResponseEntity.ok(
                animeService
                        .update(id, anime)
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

        animeService.delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}

package manga.cl.manga_service.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import manga.cl.manga_service.dto.MangaDTO;
import manga.cl.manga_service.model.Manga;
import manga.cl.manga_service.service.MangaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/v1/mangas")
@RequiredArgsConstructor
public class MangaController {

    private final MangaService mangaService;

    @GetMapping
    public ResponseEntity<List<MangaDTO>>
    listar() {
        return ResponseEntity.ok(
                mangaService
                        .findAllConGenero()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<MangaDTO>
    buscar(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                mangaService
                        .findByIdConGenero(id)
        );
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Manga>>
    buscarPorTitulo(
            @RequestParam String titulo) {

        return ResponseEntity.ok(
                mangaService
                        .buscarPorTitulo(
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
                "manga-service"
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
                "8095"
        );

        return ResponseEntity.ok(
                informacion
        );
    }
    @PostMapping
    public ResponseEntity<Manga>
    guardar(
            @Valid
            @RequestBody Manga manga) {

        return ResponseEntity
                .status(
                        HttpStatus.CREATED
                )
                .body(
                        mangaService.save(manga)
                );
    }
    @PutMapping("/{id}")
    public ResponseEntity<Manga>
    actualizar(
            @PathVariable Long id,

            @Valid
            @RequestBody Manga manga) {

        return ResponseEntity.ok(
                mangaService
                        .update(id, manga)
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    eliminar(
            @PathVariable Long id) {

        mangaService.delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}

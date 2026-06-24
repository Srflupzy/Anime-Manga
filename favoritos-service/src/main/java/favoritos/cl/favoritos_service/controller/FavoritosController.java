package favoritos.cl.favoritos_service.controller;


import favoritos.cl.favoritos_service.dto.FavoritoDTO;
import favoritos.cl.favoritos_service.model.Favorito;
import favoritos.cl.favoritos_service.service.FavoritosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/favoritos")
@RequiredArgsConstructor
public class FavoritosController {

    private final FavoritosService favoritoService;

    @GetMapping
    public ResponseEntity<List<FavoritoDTO>>
    listar() {return ResponseEntity.ok(favoritoService.findAllConDatos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FavoritoDTO>
    buscar(@PathVariable Long id) {
        return ResponseEntity.ok(
                favoritoService.findByIdConDatos(id));
    }
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<
            List<FavoritoDTO>>
    buscarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(favoritoService.findAllConDatos());
    }

    @GetMapping("/anime/{animeId}")
    public ResponseEntity<List<Favorito>>
    buscarPorAnime(@PathVariable Long animeId) {
        return ResponseEntity.ok(favoritoService.buscarPorAnime(animeId
                        )
        );
    }
    @GetMapping("/conteo/{animeId}")
    public ResponseEntity<Long>
    conteoFavoritos(@PathVariable Long animeId) {
        return ResponseEntity.ok(favoritoService.conteoFavoritos(animeId));
    }
    @GetMapping("/info")
    public ResponseEntity<Map<String, String>>
    info() {

        Map<String, String> informacion =
                new HashMap<>();

        informacion.put(
                "microservicio",
                "favoritos-service"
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
                "8093"
        );

        return ResponseEntity.ok(
                informacion
        );
    }

    @PostMapping
    public ResponseEntity<Favorito> guardar(@Valid @RequestBody Favorito favorito) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        favoritoService
                                .save(favorito)
                );
    }
    @PutMapping("/{id}")
    public ResponseEntity<Favorito>
    actualizar(@PathVariable Long id, @Valid @RequestBody Favorito favorito) {
        return ResponseEntity.ok(
                favoritoService
                        .update(
                                id,
                                favorito
                        )
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    eliminar(
            @PathVariable Long id) {

        favoritoService.delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}
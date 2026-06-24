package estudio.cl.estudio_service.controller;


import estudio.cl.estudio_service.model.Estudio;
import estudio.cl.estudio_service.service.EstudioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/v1/estudios")
@RequiredArgsConstructor
public class EstudioController {

    private final EstudioService estudioService;

    @GetMapping
    public ResponseEntity<List<Estudio>> listar() {
        return ResponseEntity.ok(estudioService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudio> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(estudioService.findById(id));
    }

    @GetMapping("/buscar")
    public ResponseEntity<Estudio>
    buscarPorNombre(
            @RequestParam
            String nombre) {

        return ResponseEntity.ok(
                estudioService
                        .buscarPorNombre(
                                nombre
                        )
        );
    }

    @GetMapping("/info")
    public ResponseEntity<Map<String, String>> info() {

        Map<String, String> informacion =
                new HashMap<>();

        informacion.put(
                "microservicio",
                "estudio-service"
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
    public ResponseEntity<Estudio> guardar(
            @Valid @RequestBody Estudio estudio) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(estudioService.save(estudio));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudio> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Estudio estudio) {

        return ResponseEntity.ok(
                estudioService.update(id, estudio)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id) {

        estudioService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
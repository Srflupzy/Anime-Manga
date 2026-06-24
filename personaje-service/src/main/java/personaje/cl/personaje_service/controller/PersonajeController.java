package personaje.cl.personaje_service.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import personaje.cl.personaje_service.dto.PersonajeDTO;
import personaje.cl.personaje_service.model.Personaje;
import personaje.cl.personaje_service.service.PersonajeService;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/v1/personajes")
@RequiredArgsConstructor
public class PersonajeController {

    private final PersonajeService personajeService;

    @GetMapping
    public ResponseEntity<List<PersonajeDTO>> listar() {
        return ResponseEntity.ok(personajeService.findAllConAnime());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonajeDTO>
    buscar(@PathVariable Long id) {return ResponseEntity.ok(personajeService.findByIdConAnime(id));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Personaje>>
    buscarPorNombre(
            @RequestParam String nombre) {

        return ResponseEntity.ok(
                personajeService
                        .buscarPorNombre(nombre)
        );
    }

    @GetMapping("/info")
    public ResponseEntity<Map<String, String>>
    info() {
        Map<String, String> informacion =
                new HashMap<>();
        informacion.put(
                "microservicio",
                "personaje-service"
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
                "8096"
        );
        return ResponseEntity.ok(
                informacion
        );
    }
    @PostMapping
    public ResponseEntity<Personaje>
    guardar(

            @RequestParam
            String rol,

            @Valid
            @RequestBody
            Personaje personaje) {

        if (!rol.equalsIgnoreCase(
                "ADMIN")) {

            throw new RuntimeException(
                    "No tienes permisos"
            );
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(personajeService.save(personaje));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Personaje>
    actualizar(

            @PathVariable Long id,

            @RequestParam
            String rol,

            @Valid
            @RequestBody
            Personaje personaje) {

        if (!rol.equalsIgnoreCase(
                "ADMIN")) {

            throw new RuntimeException(
                    "No tienes permisos"
            );
        }

        return ResponseEntity.ok(
                personajeService
                        .update(
                                id,
                                personaje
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

        personajeService
                .delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}

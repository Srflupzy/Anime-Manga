package usuario.cl.usuario_service.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import usuario.cl.usuario_service.Rol;
import usuario.cl.usuario_service.model.Usuario;
import usuario.cl.usuario_service.service.UsuarioService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<Usuario>> listar() {
        return ResponseEntity.ok(
                usuarioService.findAll()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscar(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                usuarioService.findById(id)
        );
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Usuario>>
    buscarPorNombre(
            @RequestParam String nombre) {

        return ResponseEntity.ok(
                usuarioService
                        .buscarPorNombre(
                                nombre
                        )
        );
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Usuario>
    buscarPorEmail(
            @PathVariable String email) {

        return ResponseEntity.ok(
                usuarioService
                        .buscarPorEmail(
                                email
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
                "usuario-service"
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
                "8099"
        );

        return ResponseEntity.ok(
                informacion
        );
    }

    @PostMapping
    public ResponseEntity<Usuario> guardar(
            @Valid
            @RequestBody Usuario usuario) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        usuarioService
                                .save(usuario)
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuario>
    actualizar(
            @PathVariable Long id,
            @Valid
            @RequestBody Usuario usuario) {

        return ResponseEntity.ok(
                usuarioService
                        .update(id, usuario)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    eliminar(
            @PathVariable Long id) {

        usuarioService.delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }
    @GetMapping("/rol/{rol}")
    public ResponseEntity<
            List<Usuario>>
    buscarPorRol(
            @PathVariable String rol){

        return ResponseEntity.ok(
                usuarioService
                        .buscarPorRol(
                                rol
                        )
        );
    }

}

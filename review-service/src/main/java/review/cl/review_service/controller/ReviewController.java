package review.cl.review_service.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import review.cl.review_service.dto.ReviewDTO;
import review.cl.review_service.model.Review;
import review.cl.review_service.service.ReviewService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping
    public ResponseEntity<List<ReviewDTO>>
    listar() {return ResponseEntity.ok(reviewService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReviewDTO>
    buscar(@PathVariable Long id) {return ResponseEntity.ok(reviewService.findById(id));
    }

    @GetMapping("/anime/{animeId}")
    public ResponseEntity<List<Review>>
    buscarPorAnime(
            @PathVariable Long animeId) {

        return ResponseEntity.ok(
                reviewService
                        .buscarPorAnime(
                                animeId
                        )
        );
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Review>>
    buscarPorUsuario(
            @PathVariable Long usuarioId) {

        return ResponseEntity.ok(
                reviewService
                        .buscarPorUsuario(
                                usuarioId
                        )
        );
    }

    @GetMapping("/top")
    public ResponseEntity<List<Review>>
    topReviews() {

        return ResponseEntity.ok(
                reviewService
                        .topReviews()
        );
    }

    @GetMapping("/promedio/{animeId}")
    public ResponseEntity<Double>
    promedioAnime(
            @PathVariable Long animeId) {

        return ResponseEntity.ok(
                reviewService
                        .promedioAnime(
                                animeId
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
                "review-service"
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
                "8097"
        );

        return ResponseEntity.ok(
                informacion
        );
    }

    @PostMapping
    public ResponseEntity<Review> guardar(
            @Valid
            @RequestBody Review review) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        reviewService
                                .save(review)
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Review>
    actualizar(
            @PathVariable Long id,
            @Valid
            @RequestBody Review review) {

        return ResponseEntity.ok(
                reviewService
                        .update(id, review)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    eliminar(
            @PathVariable Long id) {

        reviewService.delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}

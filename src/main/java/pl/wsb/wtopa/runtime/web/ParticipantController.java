package pl.wsb.wtopa.runtime.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.wtopa.runtime.application.ParticipantService;
import pl.wsb.wtopa.runtime.dto.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/participants")
public class ParticipantController {

    private final ParticipantService service;

    public ParticipantController(ParticipantService service) {
        this.service = service;
    }

    // lista i dodawanie

    // GET /api/participants -> 200 i lista
    @GetMapping
    public List<ParticipantResponseDTO> all() {
        return service.all();
    }

    // POST /api/participants -> 201 i nagłówek Location; złe dane: 400
    @PostMapping
    public ResponseEntity<ParticipantResponseDTO> add(@Valid @RequestBody NewParticipantRequestDTO request) {
        ParticipantResponseDTO saved = service.add(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    // jeden wynik i ranking

}

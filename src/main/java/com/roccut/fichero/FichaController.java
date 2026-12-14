package com.roccut.fichero;

import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

@RestController
@RequestMapping("/api/fichas")
@CrossOrigin(origins = "*")
public class FichaController {

    private final FichaRepository fichaRepository;

    public FichaController(FichaRepository fichaRepository) {
        this.fichaRepository = fichaRepository;
    }

    @PostConstruct
    public void cargarDatosIniciales() {
        if (fichaRepository.count() == 0) {
            fichaRepository.saveAll(List.of(
                new Ficha(
                    "Michel Foucault",
                    "El sujeto y el poder",
                    "Filosofía",
                    "Relaciones de poder",
                    "El ejercicio del poder consiste en conducir conductas y disponer la probabilidad.",
                    List.of("poder", "subjetividad", "discurso"),
                    true
                ),
                new Ficha(
                    "Stuart Hall",
                    "Codificar y decodificar",
                    "Teorías de la Comunicación",
                    "Lectura negociada y oposicional",
                    "Antes de que un mensaje pueda tener un efecto, debe ser apropiado como discurso significativo y decodificado.",
                    List.of("recepción", "medios", "hegemonía"),
                    true
                ),
                new Ficha(
                    "Adela Cortina",
                    "Aporofobia, el rechazo al pobre",
                    "Derechos Humanos",
                    "Aporofobia",
                    "El problema no es tanto la raza o la extranjería como la pobreza; lo que molesta es el pobre que parece no poder devolver nada.",
                    List.of("desigualdad", "ética", "exclusión"),
                    true
                )
            ));
        } else {
            // Protege las 3 fichas iniciales si ya existían en Neon
            List<String> autoresBase = List.of("Michel Foucault", "Stuart Hall", "Adela Cortina");
            fichaRepository.findAll().forEach(f -> {
                if (autoresBase.contains(f.getAutor()) && !f.isProtegida()) {
                    f.setProtegida(true);
                    fichaRepository.save(f);
                }
            });
        }
    }

    @GetMapping
    public List<Ficha> listarTodas() {
        return fichaRepository.findAll();
    }

    @GetMapping("/aleatoria")
    public Ficha obtenerAleatoria() {
        List<Ficha> todas = fichaRepository.findAll();
        if (todas.isEmpty()) {
            return null;
        }
        int indice = ThreadLocalRandom.current().nextInt(todas.size());
        return todas.get(indice);
    }

    @GetMapping("/buscar")
    public List<Ficha> buscar(@RequestParam String q) {
        return fichaRepository.findByAutorContainingIgnoreCaseOrMateriaContainingIgnoreCaseOrConceptoContainingIgnoreCaseOrObraContainingIgnoreCase(
            q, q, q, q
        );
    }

    @PostMapping
    public Ficha agregar(@RequestBody Ficha nueva) {
        nueva.setId(null);
        nueva.setProtegida(false);
        return fichaRepository.save(nueva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@PathVariable Long id, @RequestBody Ficha datosActualizados) {
        Optional<Ficha> existenteOpt = fichaRepository.findById(id);
        if (existenteOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Ficha ficha = existenteOpt.get();
        if (ficha.isProtegida()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body("Las fichas predeterminadas no se pueden editar.");
        }

        ficha.setAutor(datosActualizados.getAutor());
        ficha.setObra(datosActualizados.getObra());
        ficha.setMateria(datosActualizados.getMateria());
        ficha.setConcepto(datosActualizados.getConcepto());
        ficha.setCita(datosActualizados.getCita());
        ficha.setEtiquetas(datosActualizados.getEtiquetas());

        return ResponseEntity.ok(fichaRepository.save(ficha));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Optional<Ficha> existenteOpt = fichaRepository.findById(id);
        if (existenteOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Ficha ficha = existenteOpt.get();
        if (ficha.isProtegida()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body("Las fichas predeterminadas no se pueden eliminar.");
        }

        fichaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

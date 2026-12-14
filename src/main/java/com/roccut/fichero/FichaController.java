package com.roccut.fichero;

import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.*;
import java.util.List;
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
                    List.of("poder", "subjetividad", "discurso")
                ),
                new Ficha(
                    "Stuart Hall",
                    "Codificar y decodificar",
                    "Teorías de la Comunicación",
                    "Lectura negociada y oposicional",
                    "Antes de que un mensaje pueda tener un efecto, debe ser apropiado como discurso significativo y decodificado.",
                    List.of("recepción", "medios", "hegemonía")
                ),
                new Ficha(
                    "Adela Cortina",
                    "Aporofobia, el rechazo al pobre",
                    "Derechos Humanos",
                    "Aporofobia",
                    "El problema no es tanto la raza o la extranjería como la pobreza; lo que molesta es el pobre que parece no poder devolver nada.",
                    List.of("desigualdad", "ética", "exclusión")
                )
            ));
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
        return fichaRepository.save(nueva);
    }
}

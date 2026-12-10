package com.roccut.fichero;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/fichas")
@CrossOrigin(origins = "*")
public class FichaController {

    private final List<Ficha> fichas = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong(1);

    public FichaController() {
        fichas.add(new Ficha(
            contador.getAndIncrement(),
            "Michel Foucault",
            "El sujeto y el poder",
            "Filosofía",
            "Relaciones de poder",
            "El ejercicio del poder consiste en conducir conductas y disponer la probabilidad.",
            List.of("poder", "subjetividad", "discurso")
        ));
        fichas.add(new Ficha(
            contador.getAndIncrement(),
            "Stuart Hall",
            "Codificar y decodificar",
            "Teorías de la Comunicación",
            "Lectura negociada y oposicional",
            "Antes de que un mensaje pueda tener un efecto, debe ser apropiado como discurso significativo y decodificado.",
            List.of("recepción", "medios", "hegemonía")
        ));
        fichas.add(new Ficha(
            contador.getAndIncrement(),
            "Adela Cortina",
            "Aporofobia, el rechazo al pobre",
            "Derechos Humanos",
            "Aporofobia",
            "El problema no es tanto la raza o la extranjería como la pobreza; lo que molesta es el pobre que parece no poder devolver nada.",
            List.of("desigualdad", "ética", "exclusión")
        ));
    }

    @GetMapping
    public List<Ficha> listarTodas() {
        return fichas;
    }

    @GetMapping("/aleatoria")
    public Ficha obtenerAleatoria() {
        int indice = ThreadLocalRandom.current().nextInt(fichas.size());
        return fichas.get(indice);
    }

    @GetMapping("/buscar")
    public List<Ficha> buscar(@RequestParam String q) {
        String termino = q.toLowerCase();
        return fichas.stream()
            .filter(f -> f.autor().toLowerCase().contains(termino)
                      || f.materia().toLowerCase().contains(termino)
                      || f.concepto().toLowerCase().contains(termino)
                      || f.obra().toLowerCase().contains(termino))
            .toList();
    }

    @PostMapping
    public Ficha agregar(@RequestBody Ficha nueva) {
        Ficha guardada = new Ficha(
            contador.getAndIncrement(),
            nueva.autor(),
            nueva.obra(),
            nueva.materia(),
            nueva.concepto(),
            nueva.cita(),
            nueva.etiquetas() != null ? nueva.etiquetas() : List.of()
        );
        fichas.add(guardada);
        return guardada;
    }
}

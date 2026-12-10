package com.roccut.fichero;

import java.util.List;

public record Ficha(
    Long id,
    String autor,
    String obra,
    String materia,
    String concepto,
    String cita,
    List<String> etiquetas
) {}

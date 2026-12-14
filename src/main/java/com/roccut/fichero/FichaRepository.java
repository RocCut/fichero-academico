package com.roccut.fichero;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FichaRepository extends JpaRepository<Ficha, Long> {
    List<Ficha> findByAutorContainingIgnoreCaseOrMateriaContainingIgnoreCaseOrConceptoContainingIgnoreCaseOrObraContainingIgnoreCase(
        String autor, String materia, String concepto, String obra
    );
}

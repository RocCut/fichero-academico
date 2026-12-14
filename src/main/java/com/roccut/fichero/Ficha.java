package com.roccut.fichero;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "fichas")
public class Ficha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String autor;
    private String obra;
    private String materia;
    private String concepto;

    @Column(columnDefinition = "TEXT")
    private String cita;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "ficha_etiquetas", joinColumns = @JoinColumn(name = "ficha_id"))
    @Column(name = "etiqueta")
    private List<String> etiquetas = new ArrayList<>();

    @Column(nullable = false, columnDefinition = "boolean default false")
    private Boolean protegida = false;

    public Ficha() {
    }

    public Ficha(String autor, String obra, String materia, String concepto, String cita, List<String> etiquetas, Boolean protegida) {
        this.autor = autor;
        this.obra = obra;
        this.materia = materia;
        this.concepto = concepto;
        this.cita = cita;
        this.etiquetas = etiquetas != null ? etiquetas : new ArrayList<>();
        this.protegida = protegida != null ? protegida : false;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getObra() { return obra; }
    public void setObra(String obra) { this.obra = obra; }

    public String getMateria() { return materia; }
    public void setMateria(String materia) { this.materia = materia; }

    public String getConcepto() { return concepto; }
    public void setConcepto(String concepto) { this.concepto = concepto; }

    public String getCita() { return cita; }
    public void setCita(String cita) { this.cita = cita; }

    public List<String> getEtiquetas() { return etiquetas; }
    public void setEtiquetas(List<String> etiquetas) { this.etiquetas = etiquetas; }

    public boolean isProtegida() { return Boolean.TRUE.equals(this.protegida); }
    public void setProtegida(Boolean protegida) { this.protegida = protegida != null ? protegida : false; }
}

package com.iset.evaluativo.modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Getter
@Setter
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column
    private String nombre;

    @Column
    private String descripcion;

    @Column
    private LocalDateTime fecha;

    @Column
    @ElementCollection
    @CollectionTable(
            name = "asistentes",
            joinColumns = @JoinColumn(name = "evento_id")
    )
    private Set<String> asistentes;

    @Column
    @ElementCollection
    @CollectionTable(
            name = "comentarios",
            joinColumns = @JoinColumn(name = "evento_id")
    )
    private Set<String> comentarios;

    public void agregarAssistente(String nombre){
        asistentes.add(nombre);
    }

    public void agregarComentario(String comentario){
        comentarios.add(comentario);
    }
}

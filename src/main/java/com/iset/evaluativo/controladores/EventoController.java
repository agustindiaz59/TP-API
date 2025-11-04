package com.iset.evaluativo.controladores;

import com.iset.evaluativo.modelos.Evento;
import com.iset.evaluativo.servicios.EventoServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/v1/eventos")
public class EventoController {

    @Autowired
    private EventoServicio eventoServicio;

    @Operation(
            summary = "Listar todos los eventos registrados en la base de datos",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Solicitud ejecutada correctamente"
                    )
            }
    )
    @GetMapping
    public ResponseEntity<List<Evento>> listAllEvents(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(eventoServicio.traerTodos());
    }


    @PostMapping
    @Transactional
    @Operation(
            summary = "Crear un nuevo evento en el sistema",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Solicitud ejecutada correctamente"
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Error en la solicitud"
                    )
            }
    )
    public ResponseEntity<Evento> addEvent(
            @RequestBody
            Evento nuevo
    ){
        eventoServicio.guardar(nuevo);
        return ResponseEntity.ofNullable(nuevo);
    }



    @GetMapping("{id}")
    @Operation(
            summary = "Traer un evento en especifico",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Solicitud ejecutada correctamente"
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Evento no existente en el sistema"
                    )
            }
    )
    public ResponseEntity<Evento> findEvent(
            @RequestParam(name = "id") Integer id
    ){
        Optional<Evento> encotrado = eventoServicio.traer(id);

        if (encotrado.isPresent()){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(encotrado.get());
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(null);
    }


    @PatchMapping
    @Operation(
            summary = "Actualizar un evento existente en el sistema",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Solicitud ejecutada correctamente"
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Evento no existente en el sistema"
                    )
            }
    )
    public ResponseEntity<Evento> updateEvent(
            @RequestBody Evento nuevo
    ){
        Optional<Evento> encotrado = eventoServicio.traer(nuevo.getId());

        if (encotrado.isPresent()){
            eventoServicio.guardar(nuevo);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(eventoServicio.traer(nuevo.getId()).orElse(null));
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(null);
    }

    @DeleteMapping
    @Operation(
            summary = "Eliminar un evento del sistema",
            responses = {
                    @ApiResponse(
                            responseCode = "204",
                            description = "Solicitud ejecutada correctamente"
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Evento no existente en el sistema"
                    )
            }
    )
    public ResponseEntity<Void> deleteEvent(
            @RequestParam(name = "id") Integer id
    ){
        if (eventoServicio.existe(id)){
            eventoServicio.eliminar(id);
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body(null);
        }

        return ResponseEntity
                .notFound()
                .build();
    }

 //--------------------------------------------------

    @GetMapping("/{id}/asistentes")
    @Operation(
            summary = "Listar todos los asistentes registrados en una galeria en particular",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Solicitud ejecutada correctamente"
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Evento no existente en el sistema"
                    )
            }
    )
    public ResponseEntity<Set<String>> listAllAssistants(
            @RequestParam Integer id
    ){
        Optional<Evento> evento = eventoServicio.traer(id);

        if(evento.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(evento.get().getAsistentes());
    }











    @GetMapping("/{id}/comentarios")
    @Operation(
            summary = "Listar todos los comentarios registrados en una galeria en particular",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Solicitud ejecutada correctamente"
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Evento no existente en el sistema"
                    )
            }
    )
    public ResponseEntity<Set<String>> listAllComments(
            @RequestParam Integer id
    ){
        Optional<Evento> buscado = eventoServicio.traer(id);

        if (buscado.isEmpty())
            return ResponseEntity.notFound().build();
        else
            return ResponseEntity
                    .ok()
                    .body(buscado.get().getComentarios());
    }









    @PostMapping("/{id}/asistentes")
    @Operation(
            summary = "Agregar un asistente en una galeria en particular",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Solicitud ejecutada correctamente"
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Evento no existente en el sistema"
                    )
            }
    )
    public ResponseEntity<String> addAssistant(
            @RequestParam Integer id,
            @RequestParam String asistente
    ){
        Optional<Evento> buscado = eventoServicio.traer(id);

        if (buscado.isEmpty())
            return ResponseEntity.notFound().build();


        Evento modificado = buscado.get();
        modificado.getAsistentes().add(asistente);
        eventoServicio.guardar(modificado);

        return ResponseEntity
                .ok()
                .body(null);
    }










    @PostMapping("/{id}/comentarios")
    @Operation(
            summary = "Agregar un comentario en una galeria en particular",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Solicitud ejecutada correctamente"
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Evento no existente en el sistema"
                    )
            }
    )
    public ResponseEntity<Void> addComment(
            @RequestParam Integer id,
            @RequestParam String comentario
    ){
        Optional<Evento> buscado = eventoServicio.traer(id);

        if (buscado.isEmpty())
            return ResponseEntity.notFound().build();


        Evento modificado = buscado.get();
        modificado.getComentarios().add(comentario);
        eventoServicio.guardar(modificado);

        return ResponseEntity
                .ok()
                .body(null);
    }

}

package com.iset.evaluativo.servicios;

import com.iset.evaluativo.modelos.Evento;
import com.iset.evaluativo.repositorios.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EventoServicio {

    @Autowired
    private EventoRepository repository;



    @Transactional
    public Boolean existe(Integer id){
        return repository.existsById(id);
    }


    @Transactional
    public Evento guardar(Evento evento){
        return repository.save(evento);
    }

    @Transactional
    public Optional<Evento> traer(Integer id){
        return repository.findById(id);
    }

    @Transactional
    public List<Evento> traerTodos(){
        return repository.findAll();
    }

    @Transactional
    public Page<Evento> traerTodos(Pageable pagina){
        return repository.findAll(pagina);
    }


    @Transactional
    public void eliminar(Integer id){
        repository.deleteById(id);
    }


    @Transactional
    public Optional<Evento> actualizar(Evento evento){
        if (!repository.existsById(evento.getId())){
            return Optional.ofNullable(null);
        }

        eliminar(evento.getId());
        guardar(evento);

        return traer(evento.getId());
    }
}

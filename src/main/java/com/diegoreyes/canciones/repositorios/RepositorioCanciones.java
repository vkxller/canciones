package com.diegoreyes.repositorios;

import com.diegoreyes.modelos.Cancion;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository //Detectar y gestionar esta interfaz como un repositorio
public interface RepositorioCanciones extends CrudRepository<Cancion, Long> {
    
    List<Cancion> findAll();    //Genera SELECT * FROM canciones
}
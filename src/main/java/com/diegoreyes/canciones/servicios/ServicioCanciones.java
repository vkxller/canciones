package com.diegoreyes.servicios;

import com.diegoreyes.modelos.Cancion;
import com.diegoreyes.repositorios.RepositorioCanciones;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

//Logica de negocio
@Service
public class ServicioCanciones {

    @Autowired
    private RepositorioCanciones repositorioCanciones;

    public List<Cancion> obtenerTodasLasCanciones() { //Lista de canciones = 
        return repositorioCanciones.findAll(); //Llama al metodo del repositorio: SELECT * FROM canciones
    }

    public Cancion obtenerCancionPorId(Long id) {
        Optional<Cancion> cancion = repositorioCanciones.findById(id); //Busca la cancion por id
        return cancion.orElse(null); //Si la cancion no eixste, retorna null
    }
}
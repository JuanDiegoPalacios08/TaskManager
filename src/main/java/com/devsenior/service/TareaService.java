package com.devsenior.service;

import com.devsenior.exception.DatosInvalidosException;
import com.devsenior.exception.ListadeTareasVacias;
import com.devsenior.exception.TareaCompletadaException;
import com.devsenior.exception.TareaNoEncontradaException;
import com.devsenior.model.Tarea;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class TareaService {

    private static final Logger log = LoggerFactory.getLogger(TareaService.class);
    private List<Tarea> tareas;

    public TareaService(){
        tareas = new ArrayList<>();
    }

    public void agregarTarea(String descripcion) throws DatosInvalidosException {
        validaciones(descripcion);
        Tarea nuevaTarea = new Tarea(descripcion);
        tareas.add(nuevaTarea);
        log.info("Cita registrada con exito: {}",nuevaTarea.getId());
    }

    public List<Tarea> listarTareas(){
        log.info("Listando todas las tareas creadas");
        if (!tareas.isEmpty() ){
            return tareas;
        }else{
            throw new ListadeTareasVacias("No se ha agregado ninguna tareas.");
        }
    }

    public Tarea getTareaById (int id){
        log.info("Buscando cita por id {}",id);
        for (Tarea tarea : tareas){
            if (tarea.getId() == id){
                return tarea;
            }
        }
        throw new TareaNoEncontradaException("La tarea no existe");
    }

    public void tareaCompletada (int id) throws TareaCompletadaException {
        Tarea tareaExiste = getTareaById(id);
        if (tareaExiste.isCompletada() == true){
            throw new TareaCompletadaException("La tarea ya fue completada.");
        }
        log.info("Se completo la tarea {}",id);
        tareaExiste.setCompletada(true);
    }

    public void eliminarTarea(int id){
        Tarea tareaExiste = getTareaById(id);
        log.info("Se elimino la tarea {}",id);
        tareas.removeIf(t -> t.getId() == tareaExiste.getId());
    }

    public void validaciones(String descripcion) throws DatosInvalidosException {
        ValidacionService.validarDescripcion(descripcion);
    }

}

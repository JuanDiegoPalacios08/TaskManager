package com.devsenior.service;

import com.devsenior.exception.DatosInvalidosException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ValidacionService {
    public static final Logger log = LoggerFactory.getLogger(ValidacionService.class);

    public static void validarDescripcion(String descripcion) throws DatosInvalidosException {
        log.info("Validando la descripcion de la tarea.");
        if (descripcion == null || descripcion.isEmpty()){
            throw new DatosInvalidosException("La descripcion de la tarea no puede ser nula o vacia.");
        }
    }

}

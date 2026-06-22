import com.devsenior.exception.DatosInvalidosException;
import com.devsenior.exception.ListadeTareasVacias;
import com.devsenior.exception.TareaNoEncontradaException;
import com.devsenior.model.Tarea;
import com.devsenior.service.TareaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TareaServiceTest {
    TareaService ts;
    @BeforeEach
    void init (){
        ts = new TareaService();
    }

    @Test
    void testCrearTarea() throws DatosInvalidosException {
        //Arrange
        String descripcion = "Nueva Tarea";
        //Act
        //Assert
        assertDoesNotThrow(() -> {
            ts.agregarTarea(descripcion);
            ts.listarTareas();
        });
    }

     @Test
    void testAsignarIdAlaTarea() throws DatosInvalidosException {
        ts.agregarTarea("Estudiar");

        Tarea tareas = ts.listarTareas().get(0);

        assertNotNull(tareas.getId());
     }

     @Test
     void testNoAsignarUnaDescripcionNula(){
        assertThrows(DatosInvalidosException.class, ()-> ts.agregarTarea(null));
     }

    @Test
    void testNoAsignarUnaDescripcionVacia(){
        assertThrows(DatosInvalidosException.class, ()-> ts.agregarTarea(""));
    }

    @Test
    void testListaTareasVaciasDebeLanzarException(){
        assertThrows(ListadeTareasVacias.class, ()-> ts.listarTareas(),"Debe de lanzar excepcion cuando no hay tareas creadas");
    }

    @Test
    void testListaTareasConTareasDebeLanzarException() throws DatosInvalidosException {
        //Arrange
        ts.agregarTarea("Nueva tarea");

        //Act y Assert
        assertDoesNotThrow(()-> ts.listarTareas());
    }

    @Test
    void testListaTareasConTareasDebeRetornarLista() throws DatosInvalidosException {
        //Arrange
        String descripcion = "Nueva tarea";
        ts.agregarTarea(descripcion);

        //Act
        List<Tarea> tareas = ts.listarTareas();

        //Assert
        assertNotNull(tareas);
        assertEquals(1, tareas.size());
        assertEquals(descripcion,tareas.get(0).getDescripcion());
    }

    @Test
    void testEliminaTareaExistente() throws DatosInvalidosException {
        //Arrange
        ts.agregarTarea("Tarea uno");
        ts.agregarTarea("Tarea dos");
        int idEliminar = ts.listarTareas().get(0).getId();

        //Act
        ts.eliminarTarea(idEliminar);

        //Assert
        assertEquals(1,ts.listarTareas().size());

    }
    @Test
    void testNoDebeExistirTareaDespuesdeEliminar() throws DatosInvalidosException {
        //Arrange
        ts.agregarTarea("Tarea uno");
        ts.agregarTarea("Tarea dos");
        int idEliminar = ts.listarTareas().get(0).getId();

        //Act
        ts.eliminarTarea(idEliminar);

        //Assert
        assertThrows(TareaNoEncontradaException.class, ()-> ts.getTareaById(idEliminar));
    }
}

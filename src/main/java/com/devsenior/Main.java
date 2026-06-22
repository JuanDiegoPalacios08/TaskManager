package com.devsenior;

import com.devsenior.exception.DatosInvalidosException;
import com.devsenior.exception.ListadeTareasVacias;
import com.devsenior.exception.TareaCompletadaException;
import com.devsenior.exception.TareaNoEncontradaException;
import com.devsenior.service.TareaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Scanner;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        TareaService service = new TareaService();
        Scanner sc = new Scanner(System.in);
        int opc;

        do {
            System.out.println("--- MENU DE TAREAS ---\n" +
                    "1. Agregar Tareas\n" +
                    "2. Listar Tareas\n" +
                    "3. Completar Tareas\n" +
                    "4. Eliminar Tareas\n" +
                    "5. Salir\n" +
                    "Ingrese una opción: ");
            opc = sc.nextInt();
            sc.nextLine(); // limpiar buffer
            try {
                switch (opc) {
                    case 1:
                        System.out.println("Digite la descripcion de la tarea: ");
                        String descripcon = sc.nextLine();
                        service.agregarTarea(descripcon);
                        break;

                    case 2:
                        service.listarTareas().forEach(System.out::println);
                        break;
                    case 3:
                        System.out.println("Digite el id de la tarea para completar");
                        service.tareaCompletada(sc.nextInt());
                        sc.nextLine();
                        break;
                    case 4:
                        System.out.println("Digite el id de la tarea para eliminar.");
                        service.eliminarTarea(sc.nextInt());
                        sc.nextLine();
                        break;
                }
            }catch(DatosInvalidosException e){
                log.error("Datos invalidos: {}",e.getMessage());
            }catch(ListadeTareasVacias e){
                log.error("Lista vacia: {}",e.getMessage());
            }catch(TareaNoEncontradaException e){
                log.error("Tarea no existe: {}",e.getMessage());
            }
            catch(TareaCompletadaException e){
                log.error("Tarea completada: {}",e.getMessage());
            }
            } while (opc < 5) ;
            System.out.println("Saliendo del programa...");
            sc.close();

    }
}
import java.util.HashSet;

class Solicitud {
    int idSolicitud;
    int codigoEstudiante;
    String tipoSolicitud;
    String prioridad;
    String fechaRegistro;
    String estado;

    Solicitud siguiente;

    public Solicitud(int idSolicitud, int codigoEstudiante,
                     String tipoSolicitud, String prioridad,
                     String fechaRegistro, String estado) {

        this.idSolicitud = idSolicitud;
        this.codigoEstudiante = codigoEstudiante;
        this.tipoSolicitud = tipoSolicitud;
        this.prioridad = prioridad;
        this.fechaRegistro = fechaRegistro;
        this.estado = estado;
    }
}

public class ejercicio_1 {

    static Solicitud cabeza;

    public static void insertar(Solicitud nueva) {

        if (cabeza == null) {
            cabeza = nueva;
            return;
        }

        Solicitud aux = cabeza;

        while (aux.siguiente != null) {
            aux = aux.siguiente;
        }

        aux.siguiente = nueva;
    }

    public static void eliminarDuplicados() {

        HashSet<Integer> ids = new HashSet<>();

        Solicitud actual = cabeza;
        Solicitud anterior = null;

        while (actual != null) {

            if (ids.contains(actual.idSolicitud)) {
                anterior.siguiente = actual.siguiente;
            } else {
                ids.add(actual.idSolicitud);
                anterior = actual;
            }

            actual = actual.siguiente;
        }
    }

    public static void moverPrioridadAlta() {

        Solicitud altaInicio = null;
        Solicitud altaFin = null;

        Solicitud otrasInicio = null;
        Solicitud otrasFin = null;

        Solicitud actual = cabeza;

        while (actual != null) {

            Solicitud siguiente = actual.siguiente;
            actual.siguiente = null;

            if (actual.prioridad.equalsIgnoreCase("alta")) {

                if (altaInicio == null) {
                    altaInicio = altaFin = actual;
                } else {
                    altaFin.siguiente = actual;
                    altaFin = actual;
                }

            } else {

                if (otrasInicio == null) {
                    otrasInicio = otrasFin = actual;
                } else {
                    otrasFin.siguiente = actual;
                    otrasFin = actual;
                }
            }

            actual = siguiente;
        }

        if (altaFin != null) {
            altaFin.siguiente = otrasInicio;
            cabeza = altaInicio;
        } else {
            cabeza = otrasInicio;
        }
    }

    public static void eliminarCanceladas() {

        while (cabeza != null &&
                cabeza.estado.equalsIgnoreCase("cancelada")) {

            cabeza = cabeza.siguiente;
        }

        Solicitud actual = cabeza;

        while (actual != null && actual.siguiente != null) {

            if (actual.siguiente.estado.equalsIgnoreCase("cancelada")) {
                actual.siguiente = actual.siguiente.siguiente;
            } else {
                actual = actual.siguiente;
            }
        }
    }

    public static void imprimir() {

        Solicitud aux = cabeza;

        while (aux != null) {

            System.out.println(
                    aux.idSolicitud + " - " +
                            aux.tipoSolicitud + " - " +
                            aux.prioridad + " - " +
                            aux.estado
            );

            aux = aux.siguiente;
        }
    }

    public static void main(String[] args) {


        // 1. CASO NORMAL
        System.out.println(" 1. CASO NORMAL ");

        insertar(new Solicitud(1, 101, "Certificado", "baja", "2023-10-01", "pendiente"));
        insertar(new Solicitud(2, 102, "Grado", "alta", "2023-10-02", "pendiente"));
        insertar(new Solicitud(3, 103, "Retiro", "media", "2023-10-03", "cancelada"));
        insertar(new Solicitud(1, 101, "Certificado", "baja", "2023-10-01", "pendiente")); // Duplicado de ID 1
        insertar(new Solicitud(4, 104, "Reingreso", "alta", "2023-10-04", "aprobada"));

        System.out.println("Lista Original:");
        imprimir();

        eliminarDuplicados();
        eliminarCanceladas();
        moverPrioridadAlta();


        System.out.println("Lista Procesada:");
        imprimir();



        // 2. CASO LÍMITE

        cabeza = null; // Reiniciamos la lista
        System.out.println("\n 2. CASO LÍMITE ");

        insertar(new Solicitud(10, 201, "Beca", "alta", "2023-10-10", "cancelada"));
        insertar(new Solicitud(11, 202, "Traslado", "baja", "2023-10-11", "cancelada"));
        insertar(new Solicitud(12, 203, "Grado", "alta", "2023-10-12", "cancelada"));

        System.out.println("Lista Original:");
        imprimir();

        eliminarDuplicados();
        eliminarCanceladas();
        moverPrioridadAlta();

        System.out.println("\nResultado esperado: Nada (la lista está vacía).");
        System.out.println("Lista Procesada:");
        imprimir();



        // 3. CASO PROPENSO A ERRORES

        cabeza = null; // Reiniciamos la lista
        System.out.println("\n 3. CASO QUE GENERA ERROR SI EL CÓDIGO ESTÁ MAL DISEÑADO ");


        insertar(new Solicitud(20, 301, "A", "baja", "fecha", "cancelada")); // Cancelado en cabeza
        insertar(new Solicitud(21, 302, "B", "baja", "fecha", "cancelada")); // Cancelado consecutivo
        insertar(new Solicitud(22, 303, "C", "media", "fecha", "pendiente"));
        insertar(new Solicitud(22, 303, "C", "media", "fecha", "pendiente")); // Duplicado consecutivo 1
        insertar(new Solicitud(22, 303, "C", "media", "fecha", "pendiente")); // Duplicado consecutivo 2
        insertar(new Solicitud(23, 304, "D", "alta", "fecha", "pendiente"));  // Prioridad alta al final (Tail)

        System.out.println("Lista Original:");
        imprimir();

        eliminarDuplicados();
        eliminarCanceladas();
        moverPrioridadAlta();


        System.out.println("Lista Procesada:");
        imprimir();
    }
}

/*
1. ¿Por qué la estructura elegida es adecuada para este problema?
Se eligio la estructura de una lista enlazada para la solución ya que este metodo es el que va a permitir mayor eficiencia.
Al eliminar no se deben mover todos los elementos, solo cambiar la nodo al que apunta.
Al mover los elementos con otras estructuras también se debería mover todos los elementos, con la lista se modifica la referencia
para enlazar al inicio.

2. ¿Qué complejidad tiene la eliminación de duplicados?
Complejidad de tiempo: O(n) Se recorre la lista enlazada una vez. El tiempo de ejecución crece de forma proporcional al tamaño de la lista.
Complejidad de espacio: O(n) En el peor de los casos, el HashSet termina almacenando los N identificadores de las solicitudes.

3. ¿Cómo cambiaría su solución si la cantidad de solicitudes fuera de un millón?
Para que funcione con un millón de solicitudes podría procesarse por bloques más pequeños.

4. ¿Qué riesgo tendría aceptar sin revisar una solución generada por IA para este ejercicio?
La IA podría dar soluciones ignorando ciertas restricciones o limites propuestos para el ejercicio, además de utilizar otro tipo de estructuras
 */
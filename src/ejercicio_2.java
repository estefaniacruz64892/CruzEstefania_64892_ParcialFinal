import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ejercicio_2 {

    public static void validar(String[] acciones) {

        Queue<String> cola = new LinkedList<>();

        for (String accion : acciones) {
            cola.add(accion);
        }

        Stack<Integer> pila = new Stack<>();

        while (!cola.isEmpty()) {

            String accion = cola.poll();

            if (accion.startsWith("ABRIR_PREGUNTA")) {

                int num = extraerNumero(accion);
                pila.push(num);

            } else if (accion.startsWith("RESPONDER")) {

                int num = extraerNumero(accion);

                if (pila.isEmpty()) {
                    System.out.println("Inválida: no hay pregunta abierta");
                    return;
                }

                if (pila.peek() != num) {
                    System.out.println(
                            "Inválida: se intenta responder "
                                    + num +
                                    " pero la activa es "
                                    + pila.peek()
                    );
                    return;
                }

            } else if (accion.equals("VOLVER")) {

                if (!pila.isEmpty()) {
                    pila.pop();
                }

            } else if (accion.equals("ENVIAR")) {

                System.out.println("Traza válida");
                return;
            }
        }
    }

    public static int extraerNumero(String texto) {

        int inicio = texto.indexOf("(");
        int fin = texto.indexOf(")");

        return Integer.parseInt(
                texto.substring(inicio + 1, fin)
        );
    }

    public static void main(String[] args) {

        // 1. CASO NORMAL

        String[] casoNormal = {
                "ABRIR_PREGUNTA(10)",
                "ABRIR_PREGUNTA(20)",
                "RESPONDER(20)",
                "VOLVER",
                "RESPONDER(10)",
                "ENVIAR"
        };

        // 2. CASO LÍMITE

        String[] casoLimite = {
                "VOLVER",
                "VOLVER",
                "ENVIAR"
        };

        // 3. CASO QUE PUEDA GENERAR ERROR EN UN MAL DISEÑO

        String[] casoErrorDiseno = {
                "RESPONDER(1)",
                "ENVIAR"
        };


        System.out.println(" Caso Normal ");
        validar(casoNormal);

        System.out.println("\n Caso Límite ");
        validar(casoLimite);

        System.out.println("\n Caso Error por Mal Diseño (Pila vacía) ");
        validar(casoErrorDiseno);

    }
}

/*
1. ¿Qué representa la pila en este problema?: La pila funcionaría como el historial de navegación,
haciendo que el ultimo en entrar sea el primero en salir.

2. ¿Qué representa la cola?: La cola sería el flujo cronológico de acciones generado por el estudiante, haciendo
que el primero en entrar sea el primero en salir.

3. ¿Qué ocurriría si se procesaran las acciones sin respetar el orden de llegada?
El sistema perdería la coherencia y reportaría errores falsos

4. ¿Por qué este ejercicio no se resuelve correctamente copiando una solución genérica de paréntesis balanceados?

Porque aquí existen estados, validaciones y un contexto específico

 */
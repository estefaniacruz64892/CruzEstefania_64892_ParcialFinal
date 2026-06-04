import java.util.ArrayList;

class Nodo {

    String nombre;
    ArrayList<Nodo> hijos;

    public Nodo(String nombre) {
        this.nombre = nombre;
        hijos = new ArrayList<>();
    }

    public void agregarHijo(Nodo hijo) {
        hijos.add(hijo);
    }
}

public class ejercicio_3 {

    public static int contarActividades(Nodo nodo) {

        int total = 0;

        if (nodo.nombre.startsWith("Actividad")) {
            total++;
        }

        for (Nodo hijo : nodo.hijos) {
            total += contarActividades(hijo);
        }

        return total;
    }

    public static int profundidad(Nodo nodo) {

        int max = 0;

        for (Nodo hijo : nodo.hijos) {
            max = Math.max(max, profundidad(hijo));
        }

        return max + 1;
    }

    public static boolean buscar(Nodo nodo, String nombre) {

        if (nodo.nombre.equals(nombre)) {
            return true;
        }

        for (Nodo hijo : nodo.hijos) {

            if (buscar(hijo, nombre)) {
                return true;
            }
        }

        return false;
    }

    public static void imprimir(Nodo nodo, int nivel) {

        for (int i = 0; i < nivel; i++) {
            System.out.print("  ");
        }

        System.out.println(nodo.nombre);

        for (Nodo hijo : nodo.hijos) {
            imprimir(hijo, nivel + 1);
        }
    }


        public static void main(String[] args) {


            // 1. CASO NORMAL

            System.out.println("1. CASO NORMAL ");
            Nodo proyecto = new Nodo("Proyecto Final");

            Nodo fase1 = new Nodo("Fase de Diseño");
            fase1.agregarHijo(new Nodo("Actividad 1: Bocetos"));
            fase1.agregarHijo(new Nodo("Actividad 2: Mockups"));

            Nodo fase2 = new Nodo("Fase de Desarrollo");
            Nodo subFase2 = new Nodo("Backend");
            subFase2.agregarHijo(new Nodo("Actividad 3: Base de Datos"));
            fase2.agregarHijo(subFase2);

            proyecto.agregarHijo(fase1);
            proyecto.agregarHijo(fase2);
            proyecto.agregarHijo(new Nodo("Actividad 4: Despliegue"));

            ejercicio_3.imprimir(proyecto, 0);
            System.out.println("Total de actividades: " + ejercicio_3.contarActividades(proyecto)); // Esperado: 4
            System.out.println("Profundidad del árbol: " + ejercicio_3.profundidad(proyecto)); // Esperado: 4
            System.out.println("¿Existe 'Backend'?: " + ejercicio_3.buscar(proyecto, "Backend")); // Esperado: true



            // 2. CASO LÍMITE
            System.out.println("\n 2. CASO LÍMITE ");
            Nodo nodoUnico = new Nodo("Actividad Solitaria");

            ejercicio_3.imprimir(nodoUnico, 0);
            System.out.println("Total de actividades: " + ejercicio_3.contarActividades(nodoUnico));
            System.out.println("Profundidad del árbol: " + ejercicio_3.profundidad(nodoUnico));
            System.out.println("¿Existe 'Otra cosa'?: " + ejercicio_3.buscar(nodoUnico, "Otra cosa"));

            // 3. CASO QUE GENERA ERROR

            System.out.println("\n 3. CASO DE ERROR ");

            Nodo nodoNulo = new Nodo(null);
            System.out.println("Ejecutando contarActividades con un nodo de nombre null");
            ejercicio_3.contarActividades(nodoNulo);


        }


}

/*
1. ¿Cuál es el caso base de cada función?
contarActividades(Nodo nodo)
Caso base = nodo.hijos = []

profundidad(Nodo nodo)
Caso base = nodo.hijos.size() == 0

buscar(Nodo nodo, String nombre)
Caso Base : nodo.nombre.equals(nombre) = true

imprimir(Nodo nodo, int nivel)
Caso Base: nodo.hijos.size() == 0

2. ¿Qué diferencia hay entre recorrer esta estructura recursivamente y recorrerla iterativamente con una pila?

Recursivo: La pila es la call stack de Java. Cada llamada guarda su propio nodo en memoria de forma automática.
Se pierde el control sobre cuanto crece la pila

Iterativo: Se debe hacer el stack<Nodo> haciendo push/pop. así que se hace más engorroso pero hay control total.

3. ¿En qué caso una solución recursiva podría fallar por profundidad excesiva?

4. ¿Cómo verificaría que una respuesta generada por IA realmente respeta la estructura jerárquica del problema?

Se debería verifica que exista el caso base, un recorrido completo y también que la estructura sea realmemte jerárquica.
 */
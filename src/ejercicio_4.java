import java.util.ArrayList;

class Evaluacion {

    String codigo;
    int estudiantes;
    String horario;
    boolean computador;

    public Evaluacion(String codigo,
                      int estudiantes,
                      String horario,
                      boolean computador) {

        this.codigo = codigo;
        this.estudiantes = estudiantes;
        this.horario = horario;
        this.computador = computador;
    }
}

class Sala {

    String codigo;
    int capacidad;
    ArrayList<String> horarios;
    boolean computadores;

    public Sala(String codigo,
                int capacidad,
                boolean computadores) {

        this.codigo = codigo;
        this.capacidad = capacidad;
        this.computadores = computadores;
        horarios = new ArrayList<>();
    }
}

public class ejercicio_4 {

    static ArrayList<String> asignaciones =
            new ArrayList<>();

    public static boolean backtracking(
            ArrayList<Evaluacion> evals,
            ArrayList<Sala> salas,
            int indice
    ) {

        if (indice == evals.size()) {
            return true;
        }

        Evaluacion e = evals.get(indice);

        for (Sala s : salas) {

            if (valida(e, s)) {

                asignaciones.add(
                        e.codigo + " -> " + s.codigo
                );

                s.horarios.remove(e.horario);

                if (backtracking(evals, salas,
                        indice + 1)) {

                    return true;
                }

                asignaciones.remove(
                        asignaciones.size() - 1
                );

                s.horarios.add(e.horario);
            }
        }

        return false;
    }

    public static boolean valida(
            Evaluacion e,
            Sala s
    ) {

        if (e.estudiantes > s.capacidad) {
            return false;
        }

        if (!s.horarios.contains(e.horario)) {
            return false;
        }

        if (e.computador && !s.computadores) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {


        // CASO 1: Caso Normal

        System.out.println("CASO 1: Caso Normal ");

        ArrayList<Evaluacion> evals1 = new ArrayList<>();
        evals1.add(new Evaluacion("E1", 20, "H1", false));
        evals1.add(new Evaluacion("E2", 15, "H2", true));

        ArrayList<Sala> salas1 = new ArrayList<>();
        Sala salaA = new Sala("Sala_A", 30, false);
        salaA.horarios.add("H1");
        Sala salaB = new Sala("Sala_B", 20, true);
        salaB.horarios.add("H2");

        salas1.add(salaA);
        salas1.add(salaB);

        asignaciones.clear();
        boolean res1 = backtracking(evals1, salas1, 0);
        System.out.println("¿Se pudo resolver?: " + res1);
        System.out.println("Asignaciones: " + asignaciones);
        System.out.println();



        // CASO 2: Caso Límite

        System.out.println("CASO 2: Caso Límite ");

        ArrayList<Evaluacion> evals2 = new ArrayList<>();
        evals2.add(new Evaluacion("E_Limite", 50, "H3", true));

        ArrayList<Sala> salas2 = new ArrayList<>();
        Sala salaC = new Sala("Sala_C", 50, true); // Capacidad exacta y tiene PCs
        salaC.horarios.add("H3");
        salas2.add(salaC);

        asignaciones.clear();
        boolean res2 = backtracking(evals2, salas2, 0);
        System.out.println("¿Se pudo resolver?: " + res2);
        System.out.println("Asignaciones: " + asignaciones);
        System.out.println();



        // CASO 3: Caso de error potencial

        System.out.println("CASO 3: Error potencial  ");

        ArrayList<Evaluacion> evals3 = new ArrayList<>();
        evals3.add(new Evaluacion("E_Pequeña", 10, "H1", false));
        evals3.add(new Evaluacion("E_Grande", 40, "H1", false));

        ArrayList<Sala> salas3 = new ArrayList<>();
        Sala salaGrande = new Sala("Sala_Grande", 50, false);
        salaGrande.horarios.add("H1");
        Sala salaPequena = new Sala("Sala_Pequeña", 15, false);
        salaPequena.horarios.add("H1");


        salas3.add(salaGrande);
        salas3.add(salaPequena);

        asignaciones.clear();
        boolean res3 = backtracking(evals3, salas3, 0);
        System.out.println("¿Se pudo resolver?: " + res3);
        System.out.println("Asignaciones: " + asignaciones);
    }

}

/*
1. ¿Cuál es el espacio de búsqueda del problema?
El espacio de búsqueda de todas la combinaciones posibles sería M^N

2. ¿Qué significa podar una rama en este contexto?
Descartar ramas inválidas antes de seguir explorando.

3. ¿Qué criterio podría mejorar el rendimiento del algoritmo antes de iniciar el backtracking?
Para mejorar el rendimiento se podrían  las evaluaciones de mayor a menor dificultad de asignar.

4. ¿Por qué una solución voraz podría fallar en este problema?
Un voraz simplemente asigna cada evaluación a la primera sala disponible que sea válida, sin mirar hacia adelante.
El problema es que esa decisión localmente buena puede bloquear asignaciones futuras.
 */
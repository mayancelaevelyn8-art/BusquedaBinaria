public class BusquedaBinaria {

    public static void ordenar(Persona[] personas) {
        int n = personas.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (personas[j].getEdad() > personas[j + 1].getEdad()) {
                    Persona tmp = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = tmp;
                }
            }
        }
    }

    public static void buscar(Persona[] personas, int edadBuscada) {
        int bajo = 0;
        int alto = personas.length - 1;

        while (bajo <= alto) {
            int centro = (bajo + alto) / 2;
            int valorCentro = personas[centro].getEdad();

            StringBuilder sb = new StringBuilder();
            for (int i = bajo; i <= alto; i++) {
                sb.append(personas[i].getEdad());
                if (i < alto) sb.append(" | ");
            }
            sb.append(" ");
            System.out.println(sb);

            if (valorCentro == edadBuscada) {
                System.out.printf("bajo=%d alto=%d centro=%d valorCentro=%d --> ENCONTRADO%n",
                        bajo, alto, centro, valorCentro);
                System.out.printf("La persona con la edad %d es %s%n",
                        edadBuscada, personas[centro].getNombre());
                return;
            } else if (edadBuscada > valorCentro) {
                System.out.printf("bajo=%d alto=%d centro=%d valorCentro=%d --> DERECHA%n",
                        bajo, alto, centro, valorCentro);
                bajo = centro + 1;
            } else {
                System.out.printf("bajo=%d alto=%d centro=%d valorCentro=%d --> IZQUIERDA%n",
                        bajo, alto, centro, valorCentro);
                alto = centro - 1;
            }
        }

        System.out.printf("Persona con edad %d no encontrada.%n", edadBuscada);
    }
}
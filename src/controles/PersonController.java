package controles;

import models.Person;

public class PersonController {

    // ORDEN POR EDAD (Inserción)
    public void sortPersonByAge(Person[] personas) {
        for (int i = 1; i < personas.length; i++) {
            Person aux = personas[i];
            int j = i - 1;

            while (j >= 0 && personas[j].getEdad() > aux.getEdad()) {
                personas[j + 1] = personas[j];
                j--;
            }

            personas[j + 1] = aux;
        }
    }

    // ORDEN POR PROMEDIO (Selección)
    public void sortPersonByAvrNotas(Person[] personas) {
        for (int i = 0; i < personas.length; i++) {
            int auxMenor = i;

            for (int j = i + 1; j < personas.length; j++) {
                if (personas[j].getPromedio() < personas[auxMenor].getPromedio()) {
                    auxMenor = j;
                }
            }

            if (auxMenor != i) {
                Person aux = personas[i];
                personas[i] = personas[auxMenor];
                personas[auxMenor] = aux;
            }
        }
    }

    // Orden por valor del nombre
    public void sortPersonByNamevalue(Person[] personas) {
        for (int i = 1; i < personas.length; i++) {
            Person aux = personas[i];
            int j = i - 1;

            while (j >= 0 && personas[j].calcularValorNombre() > aux.calcularValorNombre()) {
                personas[j + 1] = personas[j];
                j--;
            }

            personas[j + 1] = aux;
        }
    }
}
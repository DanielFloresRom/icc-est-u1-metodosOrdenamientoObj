import controles.PersonController;
import models.Person;

public class App {
    public static void main(String[] args) {

        Person[] personas = {
            new Person("Juan", 25, new int[]{10, 15, 20}),
            new Person("Ana", 19, new int[]{15, 15, 20}),
            new Person("Carlos", 30, new int[]{10, 10, 10}),
            new Person("Maria", 22, new int[]{20, 15, 20}),
            new Person("Diego", 15, new int[]{20, 10, 20}),
        };

        PersonController controller = new PersonController();

        // SIN ORDEN
        System.out.println("----Sin ordenar----");
        for (Person p : personas) {
            System.out.println(p);
        }

        // ORDEN POR EDAD
        controller.sortPersonByAge(personas);
        System.out.println("\n----Ordenado por edad----");
        for (Person p : personas) {
            System.out.println(p);
        }

        // ORDEN POR PROMEDIO
        controller.sortPersonByAvrNotas(personas);
        System.out.println("\n----Ordenado por promedio----");
        for (Person p : personas) {
            System.out.println(p);
        }

        //  ORDEN POR VALOR DEL NOMBRE
        controller.sortPersonByNamevalue(personas);
        System.out.println("\n----Ordenado por valor del nombre----");
        for (Person p : personas) {
            System.out.println(p);
        }
    }
}
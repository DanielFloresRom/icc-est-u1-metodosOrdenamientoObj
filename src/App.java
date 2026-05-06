import controles.PersonController;
import models.Person;

public class App {
    public static void main(String[] args) throws Exception {
        Person[] personas = {
            new Person("Juan",25),
            new Person("Ana",19),
            new Person("Carlos",30),
            new Person("Maria",22),
            new Person("Diego",15),
        };

        //Imprime sin ordenamiento
        for (Person person : personas){
            System.out.println(person);
        }

        //Ordenamiento de la edad
        PersonController personController= new PersonController();
            System.out.println(".....................PROCESO DE ORDENAR.............................");        
        personController.sortPersonByte(personas);
            System.out.println("..................................................");

        //Imprime con edad ordenada
            System.out.println("......................ORDENADO............................");
            for(Person person :personas){
                System.out.println(person);
            }
    }
}

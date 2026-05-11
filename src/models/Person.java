package models;

public class Person {
    private String name;
    private int edad;
    private int[] notas;

    public Person(String name, int edad, int[] notas) {
        this.name = name;
        this.edad = edad;
        this.notas = notas;
    }

    public String getName() {
        return name;
    }

    public int getEdad() {
        return edad;
    }

    public int[] getNotas() {
        return notas;
    }

    public int getPromedio() {
        int sum = 0;
        for (int nota : notas) {
            sum += nota;
        }
        return sum / notas.length;
    }


    public int calcularValorNombre() {
        String nombre = name.toLowerCase();
        int valor = 0;

        for (int i = 0; i < nombre.length(); i++) {
            char c = nombre.charAt(i);

            if ("aeiou".indexOf(c) != -1) {
                valor += 5;
            } else if (Character.isLetter(c)) {
                valor += edad;
            }
        }

        return valor;
    }

    @Override
    public String toString() {
        return "Person [name=" + name
                + ", edad=" + edad
                + ", promedio=" + getPromedio()
                + ", valorNombre=" + calcularValorNombre()
                + "]";
    }
}
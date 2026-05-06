package models;

public class Person {
    private String name;
    private int edad;

    public Person(String name, int edad) {
        this.name = name;
        this.edad = edad;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return edad;
    }

    public void setAge(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Person [name=" + name + ", edad=" + edad + "]";
    }
    
}

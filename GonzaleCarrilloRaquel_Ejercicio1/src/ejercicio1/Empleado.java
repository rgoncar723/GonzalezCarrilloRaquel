package ejercicio1;

import java.io.Serializable;

public class Empleado implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private int age;
    private double salary;
    private final int id;

    public Empleado(int id, String name, int age, double salary){
        this. id = id;
        this.name=name;
        this.age=age;
        this.salary=salary;
    }

    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public int getId(){
        return id;
    }
    public double getSalary() {
        return salary;
    }
    public void changeSalary(double salary){
        this.salary=salary;
    }
    @Override
    public String toString(){
        return String.format("ID: %d Nombre: %s, Edad: %d, Salario: %.2f\n",id,name,age,salary);
    }
}
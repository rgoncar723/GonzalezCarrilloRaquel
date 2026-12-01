package ejercicio1;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.dataformat.xml.annotation.*;

@JacksonXmlRootElement(localName = "Employees") // Etiqueta raíz personalizada


public class EmpleadoXML {
    @JacksonXmlProperty(localName = "Name")
    private String name;

    @JacksonXmlProperty(localName = "Age")
    private int age;

    @JacksonXmlProperty(localName = "Salary")
    private double salary;

    public EmpleadoXML(String name, int age,  double salary) {
        this.name = name;
        this.age=age;
        this.salary=salary;
    }

    public EmpleadoXML() {

    }

    public String getName() {
        return name;
    }

    public int getAge(){return age;}

    public double getSalary(){return salary;}

    @Override
    public String toString() {
        return String.format("Nombre:%s\nedad:%d\nSalary:%.2f",name,age,salary);
    }
}

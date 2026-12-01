package ejercicio1;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.List;

@JacksonXmlRootElement(localName = "Employees")
public class EmpleadoList {
    @JacksonXmlElementWrapper(useWrapping = false) // Elimina el nodo "ArrayList"
    @JacksonXmlProperty(localName = "Employee") // Etiqueta para cada elemento. Si no se pone, coge el nombre del atributo: vehicles

    private List<EmpleadoXML> empleadoXMLS;

    public EmpleadoList(){}

    public EmpleadoList(List<EmpleadoXML> contactXMLS){
        this.empleadoXMLS =contactXMLS;
    }
    public List<EmpleadoXML> getEmpleadoXMLS(){
        return empleadoXMLS;
    }
    public void setEmpleadoXMLS(List<EmpleadoXML> empleadoXMLS){
        this.empleadoXMLS = empleadoXMLS;
    }
}

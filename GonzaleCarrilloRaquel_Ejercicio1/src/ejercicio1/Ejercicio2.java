package ejercicio1;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Ejercicio2 {
    private static final int NAME_LENGTH = 30;
    private static final int RECORD_SIZE = 4 + (NAME_LENGTH*2) +4+8;
    public void show(){
        List<Empleado> empleados = generateEmpleados();
        Path directory = Paths.get("examFiles2");
        Path file1, file2, file3,file4,file5;
        List<Empleado> empleadoList;
        EmpleadoList empleadoXML = generateEmpleado();
        try {
            Files.createDirectory(directory);
            file1 = Paths.get(directory.toString(),"employees.dat");
            Files.createFile(file1);
            file2 = Paths.get(directory.toString(),"employeeRandom.dat");
            Files.createFile(file2);
            // 1. Guarda los elementos en un fichero binario
            writeObjects(file1,empleados);
            file3 = Paths.get(directory.toString(),"employees.txt");
            Files.createFile(file3);

            //2 Lee el fichero employee.dat
           empleadoList =  readObjects(file1);
           // Escribe en el fichero de acceso aleatorio
            writeIntoRandomAccessFile(file2,empleadoList);
            // 3. Lee el fichero de acceso aleatorio
            empleadoList = readRandomAccessFile(file2);
            writeIntoTXT(file3,empleadoList);
            //5 Escritura y lectura del xml
            file5 = Paths.get(directory.toString(),"employees.xml");
            writeXml(file5,empleadoXML);
            readXml(file5);

        } catch (IOException e) {
           System.out.printf("I/0 Error 1: %s",e.getMessage());
        }

    }
    //1. Guarda los objetos empleados en el fichero utilizando serialización
    public void writeObjects(Path file, List<Empleado> empleados){
        try(ObjectOutputStream writer = new ObjectOutputStream(new FileOutputStream(file.toFile()))){
            for(Empleado e : empleados){
                writer.writeObject(e); //Escribe el objeto empleado en el fichero
            }
        }catch (IOException e){
            System.out.printf("Error de entrada/salida 2: %s",e.getMessage());
        }
    }
    // 2. Lee los empleados del fichero employees.dat y los almacena en un fichero aleatorio llamado employeesRandom.dat
    public List<Empleado> readObjects(Path file)  {
        Empleado empleado;
        List<Empleado> empleados = new ArrayList<>();
        try (ObjectInputStream reader = new ObjectInputStream(new FileInputStream(file.toFile()));) {
            while (true){
                empleado = (Empleado)  reader.readObject();
                empleados.add(empleado);
            }
        }catch (EOFException e){
            System.out.println("Lectura del fichero finalizada");
        }catch (ClassNotFoundException e){
            System.out.printf("Clase no encontrada: %s\n",e.getMessage());
        }catch (FileNotFoundException e){
            System.out.printf("El fichero no existe: %s\n",e.getMessage());
        }catch (IOException e){
            System.out.printf("Error de entrada/salida : %s",e.getMessage());
        }
        return empleados;
    }
    //Escribe en el fichero aleatorio
    public void writeIntoRandomAccessFile(Path file, List<Empleado> empleados) {
        try (RandomAccessFile writer = new RandomAccessFile(file.toFile(), "rw")) {
            for (Empleado e : empleados) {
                writer.writeInt(e.getId());
                writeFixedString(writer, e.getName(), NAME_LENGTH);
                writer.writeInt(e.getAge());
                writer.writeDouble(e.getSalary());
            }
        } catch (IOException e) {
            System.out.printf("Error de entrada/salida 3: %s%n", e.getMessage());
        }
    }

    private void writeFixedString(RandomAccessFile raf, String value, int length)  {
        StringBuilder sb = new StringBuilder(value == null ? "" : value);
        sb.setLength(length); // La longitud del nombre cumple con NAME_LENGTH
       try {
           raf.writeChars(sb.toString());
       } catch (IOException e){
           System.out.printf("Error de entrada /salida 4 : %s\n",e.getMessage());
       }
    }

    // 3 Lee los empleados del fichero de acceso aleatorio anterior y los almancena en employees.txt

    public List<Empleado> readRandomAccessFile(Path file) {
        int id, age;
        String name;
        double salary;
        List<Empleado> empleados = new ArrayList<>();
        try (RandomAccessFile reader = new RandomAccessFile(file.toFile(), "r")){
            while (reader.getFilePointer() + RECORD_SIZE <= reader.length()) {
                 id = reader.readInt();
                 name = readFixedString(reader, NAME_LENGTH).trim();
                 age = reader.readInt();
                 salary = reader.readDouble();
                empleados.add(new Empleado(id,name,age,salary));
            }
        } catch (IOException e) {
            System.out.printf("Error de entrada/salida 5 : %s%n", e.getMessage());
        }
        return empleados;
    }
    private String readFixedString(RandomAccessFile raf, int length)  {
        char[] chars = new char[length];
        try{
            for (int i = 0; i < length; i++) {
                chars[i] = raf.readChar();
            }
        } catch (IOException e) {
            System.out.printf("Error de entrada/salida 6 : %s\n",e.getMessage());
        }

        return new String(chars);
    }
    //Escribe la lista en el fichero txt
    public void writeIntoTXT(Path destination, List<Empleado> empleados){
        try(BufferedWriter bw = Files.newBufferedWriter(destination)){
            for (Empleado e: empleados){
                bw.write(e.getName());
                bw.write(String.format("\n"));
                bw.write(String.valueOf(e.getAge()));
                bw.write(String.format("\n"));
                bw.write(String.valueOf(e.getSalary()));
                bw.write(String.format("\n"));
            }
        }catch (IOException e){
            System.out.printf("Error de Entrada/Salida 7 : %s\n",e.getMessage());
        }
    }

    private List<Empleado> generateEmpleados(){
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado(1,"Juan Antonio Molina",26,1890.24));
        empleados.add(new Empleado( 2,"Ana Romero",32,2050.74));
        empleados.add(new Empleado( 3,"Jose Manuel Castillo",45, 3620.84));
        empleados.add(new Empleado( 4,"Juan Manuel Navarro",35,2546.96));
        empleados.add(new Empleado( 5,"Rafael Serrano",40,4269.47));
        return empleados;
    }
    //5. Escrtitura y lectura del fichero XML
    private void writeXml(Path file, EmpleadoList contactsList) {

        XmlMapper xmlMapper = new XmlMapper();
        xmlMapper.registerModule(new JavaTimeModule());
        String xml;

        try {
            xml = xmlMapper.writeValueAsString(contactsList);
            Files.writeString(file, xml);
        } catch (IOException e) {
            System.err.printf("Error de entrada/salida: %s%n", e.getMessage());
        }
    }

    private void readXml(Path file) {
        List<String> lines;
        String xml;
        XmlMapper xmlMapper = new XmlMapper();
        xmlMapper.registerModule(new JavaTimeModule());

        try {
            lines = Files.readAllLines(file);
            xml = String.join("", lines);




        } catch (FileNotFoundException e) {
            System.err.printf("El fichero no existe: %s%n", e.getMessage());
        } catch (IOException e) {
            System.err.printf("Error de entrada/salida: %s%n", e.getMessage());
        }
    }

    //Genera los empleados XML
    private EmpleadoList generateEmpleado(){
        List<EmpleadoXML> empleadoXMLS = new ArrayList<>();
        EmpleadoList empleadoList;
        empleadoXMLS.add(new EmpleadoXML("Juan Antonio Molina",26,1890.24));
        empleadoXMLS.add(new EmpleadoXML( "Ana Romero",32,2050.74));
        empleadoXMLS.add(new EmpleadoXML( "Jose Manuel Castillo",45, 3620.84));
        empleadoXMLS.add(new EmpleadoXML( "Juan Manuel Navarro",35,2546.96));
        empleadoXMLS.add(new EmpleadoXML( "Rafael Serrano",40,4269.47));
        empleadoList = new EmpleadoList(empleadoXMLS);
        return empleadoList;
    }

    public static void main(String[] args){
        new Ejercicio2().show();
    }
}

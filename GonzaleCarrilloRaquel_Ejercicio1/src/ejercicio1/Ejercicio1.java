package ejercicio1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;

public class Ejercicio1 {

    public void show(){
        Path directory, file ,subDirectory, copyFile;
        directory = Paths.get("examFiles1");
        try{
            //Creo la carpeta llamada examFiles1 en el proyecto
            Files.createDirectory(directory);
            System.out.printf("Directorio creado con exito\n");
            // Creo el archivo llamado myInfo.txt
            file = Paths.get("examFiles1","myInfo.txt");
            Files.createFile(file);
            System.out.printf("Fichero creado con exito\n");
           //Escribo la información en el fichero
            writeContentToFile(file);
           //Creo la subcarpeta subFolder en la carpeta examFiles1
           subDirectory = Paths.get("examFiles1","subFolder");
           Files.createDirectory(subDirectory);
           // Se le asigna la ruta al nuevo archivo
            copyFile = Paths.get(subDirectory.toString(),"myInfoCopy.txt");
           //Copio el fichero myInfo.txt en la subcarpeta subFolder con el nombre myInfoCopy.txt
            Files.copy(file,copyFile);
            System.out.printf("Fichero movido con éxito a: %s\n",subDirectory.toAbsolutePath());
        } catch (IOException e) {
            System.out.printf("I/O Error 1: %s\n",e.getMessage());
        }


    }
    public void writeContentToFile(Path file){
        long size;
        Iterable<String> lines = Arrays.asList("Raquel Gonzalez Carrillo",file.getParent().toString(),file.toAbsolutePath().toString() );
        try{
            Files.write(file, lines);
            size = Files.size(file);
            Files.write(file, String.format("%d\n",size).getBytes(), StandardOpenOption.APPEND);
        } catch (IOException e) {
           System.out.printf("I/O Error al escribir en el fichero %s: %s\n",file.getFileName(),e.getMessage());
        }
    }

    public static void main(String[] args){
        new Ejercicio1().show();
    }
}

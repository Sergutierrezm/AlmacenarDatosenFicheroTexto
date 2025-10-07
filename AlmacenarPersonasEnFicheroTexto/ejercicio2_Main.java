
package ejercicio2.AlmacenarPersonasEnFicheroTexto;
import java.util.Scanner;
import java.io.*;

/**
 *
 * @author sergiogutierrez
 */
public class ejercicio2_Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       
       //pedir ruta y nombre del fichero
       System.out.println("Introduce la ruta y el nombre del fichero");
       String rutaFichero = sc.nextLine();
       
       File archivo = new File(rutaFichero);
       
       
       //Comprobar si el directorio existe
       if(!archivo.getParentFile().exists()){
           System.out.println("La ruta no existe");
           return;
       }
       
       //Comprobar si el fichero existe
       boolean append = false;
       
       if(archivo.exists()){
           System.out.println("El fichero ya existe, ¿Quieres añadir el texto al final del archivo? indica A. ¿Quieres sobrecribir el archivo? indica B");
           String opcion = sc.nextLine().trim().toUpperCase();
           if (opcion.equals("A")){
               append = true;
               System.out.println("Aviso: Se añadiran datos al final de texto de archivo existente");
           }else{
               System.out.println("Aviso: El fichero sera sobrescrito");
           }
       }else{
           System.out.println("El fichero no existia. Se ha creado un nuevo fichero");
       }
        
       try (FileWriter fw = new FileWriter(archivo, append);
            BufferedWriter bw = new BufferedWriter(fw);
               PrintWriter pw = new PrintWriter(bw)){
           
           
           for(int i = 1; i<=3; i++){
              System.out.println("Introduce los datos de las persona " + i + ":");
              System.out.print("Nombre: ");
              String nombre = sc.nextLine();
              System.out.print("Apellido: ");
              String apellido = sc.nextLine();
              System.out.print("Ciudad: ");
              String ciudad = sc.nextLine();
              System.out.print("Nacionalidad: ");
              String nacionalidad = sc.nextLine();
              System.out.print("Edad: ");
              int edad = Integer.parseInt(sc.nextLine());
              
              persona persona = new persona (nombre, apellido, ciudad, nacionalidad, edad);
              
              //Se guarda en el fichero
              pw.println(persona.toString());
              
           }
           
           System.out.println("Datos guardados correctamente en el fichero");
           
           
       }catch(IOException e){
        System.out.println("Error al escribir en el fichero: " + e.getMessage());
    }
       
       //Mostar el contenido del fichero creado
       try(BufferedReader br = new BufferedReader(new FileReader(archivo))){
           String linea;
           while((linea = br.readLine()) != null){
               System.out.println(linea);
           }
       }catch(IOException e){
           System.out.println("Error al leer el fichero: " + e.getMessage());
       }
               
               
        
    }
    
}

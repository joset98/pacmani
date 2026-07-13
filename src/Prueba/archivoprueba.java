/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author meganiu
 */
package Prueba;
import java.io.FileWriter;
import java.io.IOException;
import org.jdom.*;
import org.jdom.output.Format;
import org.jdom.output.XMLOutputter;
import java.util.Scanner;
import java.io.*;
import org.xml.sax.*;

public class archivoprueba {
    
        public void Leer (){
    
        FileInputStream fis = null;
        DataInputStream entrada = null;
        int n;
        try {
            fis = new FileInputStream("/home/meganiu/Descargas/prueba.xml");
            entrada = new DataInputStream(fis);
            while (true) {   
                n = entrada.readInt();  //se lee  un entero del fichero
                System.out.println(n);  //se muestra en pantalla
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (EOFException e) {
            System.out.println("Fin de fichero");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                if (fis != null) {
                    fis.close();
                }
                if (entrada != null) {
                    entrada.close();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

    }//FIN DEL METODO LEER

    public void Escribir(){
        
        Scanner sc = new Scanner(System.in);
        FileOutputStream fos = null;
        DataOutputStream salida = null;
        int n;

        try {
            //fos = new FileOutputStream("/home/meganiu/Descargas/diccionario.bin");//VACIA ARCHIVO Y LO SOBREESCRIBE
            fos = new FileOutputStream("/home/meganiu/Descargas/dic.xml",true);//ESCRIBE DESDE EL FINAL
            salida = new DataOutputStream(fos);

           // System.out.print("Introduce número entero. -1 para acabar: ");
            n = sc.nextInt();
            
          //  while (n != -1) {
                salida.writeInt(n); //se escribe el número entero en el fichero
            //    System.out.print("Introduce número entero. -1 para acabar: ");
                n = sc.nextInt();
        //    }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                if (fos != null) {
                    fos.close();
                }
                if (salida != null) {
                    salida.close();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }//FIN DEL METODO ESCRIBIR

   
}


     








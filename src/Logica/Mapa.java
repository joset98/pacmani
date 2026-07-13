
package Logica;

import java.io.*;
import java.util.Formatter;
import java.lang.IllegalStateException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Mapa {
    private Formatter salida;
    private Scanner entrada;
    public static int map[][] = new int [33][57];
    private int cantPacDots;
    private int cantPowerPellets;
    private char objEspeciales;
    private int objEspecialSig;
    private final int LARGO_IMAGENES = 22;
    private final int ALTURA_IMAGENES = 22;
        
    public Mapa() {
    for (int i=0;i<32;i++){
        for (int j=0;j<56;j++){
            if (this.map[i][j]==0)
                this.cantPacDots++;
            else
                if(this.map[i][j]==3){
                    Pacman.w = i;
                    Pacman.z = j;
                }
                else
                    if(this.map[i][j]==5){
                    Blinky.w = i;
                    Blinky.z = j;
                }
                else 
                    if(this.map[i][j]==6){
                    Pinky.w = i;
                    Pinky.z = j;
                    }
                 else 
                    if(this.map[i][j]==8){
                    Inky.w = i;
                    Inky.z = j;
                    }
            else 
                    if(this.map[i][j]==4){
                    Clyde.w = i;
                    Clyde.z = j;
                    }
        }
    }
    this.cantPowerPellets=4;
    this.objEspeciales=' ';
    this.objEspecialSig=0;
    }
    
    public Mapa(String x) throws FileNotFoundException{
    try{
    Archivo a = new Archivo();
    x="laberintoM";
    this.map= a.LeerTxt(x);
    for (int i=0;i<32;i++){
        for (int j=0;j<56;j++){
            if (this.map[i][j]==0)
                this.cantPacDots++;
            else
                if(this.map[i][j]==3){
                    Pacman.w =i;
                    Pacman.z =j;
                }
        }
    }
    this.cantPowerPellets=4;
    this.objEspeciales=' ';
    this.objEspecialSig=0;
    } catch (Exception io) {
        System.out.println(io.getMessage());
    }
}
    
   /* public Mapa(int cantPacDots, int cantPowerPellets, char objEspeciales, int objEspecialSig){   
    for (int i=0;i<31;i++){
        for (int j=0;j<57;j++){
            this.map[i][j]=0;
        }
    }    
    this.cantPacDots=cantPacDots;
    this.cantPowerPellets=cantPowerPellets;
    this.objEspeciales=objEspeciales;
    this.objEspecialSig=objEspecialSig;

    }*/

    public int[][] getMap() {
        return map;
    }

    public void setMap(int[][] map) {
        this.map = map;
    }
    
    public char getObjEspeciales() {
        return objEspeciales;
    }

    public void setObjEspeciales(char objEspeciales) {
        this.objEspeciales = objEspeciales;
    }

    public int getCantPacDots() {
        return cantPacDots;
    }

    public void setCantPacDots(int cantPacDots) {
        this.cantPacDots = cantPacDots;
    }

    public int getCantPowerPellets() {
        return cantPowerPellets;
    }

    public void setCantPowerPellets(int cantPowerPellets) {
        this.cantPowerPellets = cantPowerPellets;
    }

    public int getObjEspecialSig() {
        return objEspecialSig;
    }

    public void setObjEspecialSig(int objEspecialSig) {
        this.objEspecialSig = objEspecialSig;
    }
    
    public int DevolverLargoImagenes(){return LARGO_IMAGENES;}
    public int DevolverAlturaImagenes(){return ALTURA_IMAGENES;} 
    public int DeolverCodigoImagenMatriz(int Fila, int Columna){return map[Fila][Columna];}
    
    
}//FIN DE CLASE MAPA

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author meganiu
 */
package Logica;
public class Personaje {
    
    private String nombre;
    private String color;
    private boolean puedes_comer=false;
    private int velocidad=1;
    public int[] posicionI = new int[2];

    public int getPosicionI(int i) {
        return posicionI[i];
    }

    public void setPosicionI(int a, int b) {
        this.posicionI[0] = a;
        this.posicionI[1] = b;
    }

    
    public Personaje (){
        this.nombre="";
        this.color="";
    }
    
    public Personaje (String nombre, String color){
        this.nombre=nombre;
        this.color=color;
    }
    
    public Personaje (String nombre, String color, int velocidad){
        this.nombre=nombre;
        this.color=color;
        this.velocidad= velocidad;
        this.puedes_comer= true;
    }
    
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isPuedes_comer() {
        return puedes_comer;
    }

    public void setPuedes_comer(boolean puedes_comer) {
        this.puedes_comer = puedes_comer;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }
    
    public void mover(){
    
    }
    
    public void comer(){
        
    }
    
    public void reaparecer(){
        
    }
   
    
}//FIN DE CLASE PERSONAJE

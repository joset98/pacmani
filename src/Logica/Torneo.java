
package Logica;
public class Torneo {
    
    private String nombre;
    private int jugadoresPresentes;
    private int jugadoresMax;

    public Torneo (){
        this.nombre="";
        this.jugadoresPresentes=0;
        this.jugadoresMax=0;        
    }
    
    public Torneo (String nombre, int jugadoresPresentes, int jugadoresMax){
        this.nombre=nombre;
        this.jugadoresPresentes=jugadoresPresentes;
        this.jugadoresMax=jugadoresMax;        
    }
    
    public int getJugadoresMax() {
        return jugadoresMax;
    }

    public void setJugadoresMax(int jugadoresMax) {
        this.jugadoresMax = jugadoresMax;
    }

    public int getJugadoresPresentes() {
        return jugadoresPresentes;
    }

    public void setJugadoresPresentes(int jugadoresPresentes) {
        this.jugadoresPresentes = jugadoresPresentes;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void compararJugares (){
        
    }
    
}//FIN DE CLASE TORNEO

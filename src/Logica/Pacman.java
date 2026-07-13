
package Logica;

public class Pacman extends Personaje {
    
    private int vida;
    public static int puntuacion=0;// PROVICIONAL PARA UN JUGADOR
    private Estadistica estadistica;
    public static int w;
    public static int z;
    private int contador=0;

    public Pacman(){
        super("","");
        this.vida=3;
        this.puntuacion=0;
        this.estadistica = new Estadistica();
    }    
    
    public Pacman(String nombre, String color, int vida, int puntuacion, Estadistica estadistica){
        super(nombre,color);
        this.vida=vida;
        this.puntuacion=puntuacion;
    }

    public int getContador() {
        return contador;
    }

    public void setContador(int contador) {
        this.contador = contador;
    }
    
    public Estadistica getEstadistica() {
        return estadistica;
    }

    public void setEstadistica(Estadistica estadistica) {
        this.estadistica = estadistica;
    }

    public static int getPuntuacion() {
        return puntuacion;
    }

    public static void setPuntuacion(int puntuacion) {
        puntuacion = puntuacion;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    } 
    
    public void comer(Personaje x){
        if(x.getNombre()=="Blinky")
            if ((w==Blinky.w)&& (z==Blinky.z)){
                x.reaparecer();
            }
        if(x.getNombre()=="Pinky")
            if ((w==Pinky.w)&& (z==Pinky.z)){
                x.reaparecer();
            }
        if(x.getNombre()=="Inky")
            if ((w==Inky.w)&& (z==Inky.z)){
                x.reaparecer();
            }
        if(x.getNombre()=="Clyde")
            if ((w==Clyde.w)&& (z==Clyde.z)){
                x.reaparecer();
            }

    }
    
    public void reaparecer(){
        if(vida>0){
        w=posicionI[0];
        z= posicionI[1];
        vida--;
        }
    }
    
    
}//FIN DE CLASE PACMAN

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author meganiu
 */
package Logica;
public class Estadistica {
    
    private String usuario;
    private int partidasGanadas;
    private int partidasPerdidas;
    private int partidasJugadas;
    private int partidasAbandonadas;
    
    public Estadistica(){
        
    this.usuario="";
    this.partidasGanadas=0;
    this.partidasPerdidas=0;
    this.partidasJugadas=0;
    this.partidasAbandonadas=0;

    }
    
    public Estadistica(String usuario, int partidasGanadas, int partidasPerdidas, int partidasJugadas, int partidasAbandonadas){
        
    this.usuario=usuario;
    this.partidasGanadas=partidasGanadas;
    this.partidasPerdidas=partidasPerdidas;
    this.partidasJugadas=partidasJugadas;
    this.partidasAbandonadas=partidasAbandonadas;

    }

    public int getPartidasAbandonadas() {
        return partidasAbandonadas;
    }

    public void setPartidasAbandonadas(int partidasAbandonadas) {
        this.partidasAbandonadas = partidasAbandonadas;
    }

    public int getPartidasGanadas() {
        return partidasGanadas;
    }

    public void setPartidasGanadas(int partidasGanadas) {
        this.partidasGanadas = partidasGanadas;
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    public void setPartidasJugadas(int partidasJugadas) {
        this.partidasJugadas = partidasJugadas;
    }

    public int getPartidasPerdidas() {
        return partidasPerdidas;
    }

    public void setPartidasPerdidas(int partidasPerdidas) {
        this.partidasPerdidas = partidasPerdidas;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
}//FIN DE CLASE ESTADISTICA

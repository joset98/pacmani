/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
//////////////////////URGENTE ACOMODAR A BLINKY AL MENOS PERSIGUE AL PACMAN :D////////////////////
/**
 *
 * @author meganiu
 */
package Logica;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Blinky extends Personaje {//EL ROJO
    public static int w;
    public static int z;
    public int ant = 7;
    public boolean arriba=false;
    public boolean abajo=false;
    public boolean izquierda=true;
    public boolean derecha=false;        
   

public Blinky (){
    super("Blinky", "rojo", 3);
          
    }
    @Override
    public void mover(){
        /*try {
            Thread.sleep(1500);
        } catch (InterruptedException ex) {
            Logger.getLogger(Blinky.class.getName()).log(Level.SEVERE, null, ex);
        }*/
       /*Thread mover_Bhilo = new Thread(new Runnable() {//HILO BLINKY
                
        @Override
        public void run() {*/

        if ((Pacman.w<w) && (Pacman.z<z)){//ARRIBA Y A LA IZQUIERDA
            if(/*(arriba==false) && */(Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
            Mapa.map[Blinky.w][Blinky.z]=ant;
            ant=Mapa.map[Blinky.w-1][Blinky.z];
            Mapa.map[Blinky.w-1][Blinky.z]=5;
            Blinky.w--;
            abajo=true;   
            arriba=false;
            izquierda=false;
            derecha=false;
            //System.out.println("Arriba");
            }
            else
                if(/*(izquierda==false) &&*/ (Mapa.map[Blinky.w][Blinky.z-1]==0) || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                    Mapa.map[Blinky.w][Blinky.z]=ant;
                    ant=Mapa.map[Blinky.w][Blinky.z-1];
                    Mapa.map[Blinky.w][Blinky.z-1]=5;
                    Blinky.z--;   
                    arriba=false;
                    abajo=false;
                    izquierda=false;
                    derecha=true;     
                    //System.out.println("Izquierda");
                }
                else
                    if(/*(derecha==false) && */(Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w][Blinky.z+1];
                        Mapa.map[Blinky.w][Blinky.z+1]=5;
                        Blinky.z+=1;  
                        arriba=false;
                        abajo=false;
                        izquierda=true;
                        derecha=false;
                    //    System.out.println("Derecha");
                    }    
                    else
                        if(/*(abajo==false) &&*/ (Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Blinky.w][Blinky.z]=ant;
                            ant=Mapa.map[Blinky.w+1][Blinky.z];
                            Mapa.map[Blinky.w+1][Blinky.z]=5;
                            Blinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                  //          System.out.println("Abajo");
                        }
        }
        else
            if ((Pacman.w>w) && (Pacman.z>z)){//ABAJO Y A LA DERECHA
                //System.out.println("2");
                if(/*(abajo==false) && */(Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w+1][Blinky.z];
                        Mapa.map[Blinky.w+1][Blinky.z]=5;
                        Blinky.w++;   
                        arriba=true;
                        abajo=false;
                        izquierda=false;
                        derecha=false;
                        //System.out.println("Abajo");
                    }
                else
                    if(/*(derecha==false) &&*/ (Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w][Blinky.z+1];
                        Mapa.map[Blinky.w][Blinky.z+1]=5;
                        Blinky.z+=1;  
                        arriba=false;
                        abajo=false;
                        izquierda=true;
                        derecha=false;
                      //  System.out.println("Derecha");
                    }
                    else
                       if(/*(izquierda==false) &&*/ (Mapa.map[Blinky.w][Blinky.z-1]==0) || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                            Mapa.map[Blinky.w][Blinky.z]=ant; 
                            ant=Mapa.map[Blinky.w][Blinky.z-1];
                            Mapa.map[Blinky.w][Blinky.z-1]=5;
                            Blinky.z--;   
                            arriba=false;
                            abajo=false;
                            izquierda=false;
                            derecha=true;     
                    //        System.out.println("Izquierda");
                        }
                        else
                            if(/*(arriba==false) &&*/ (Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w-1][Blinky.z];
                                Mapa.map[Blinky.w-1][Blinky.z]=5;
                                Blinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                  //              System.out.println("Arriba");
                            }
            }
            else
            if (Pacman.w<w && Pacman.z>z){//ARRIBA Y A LA DERECHA
                //System.out.println("3");
                if(/*(derecha==false) && */(Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                    Mapa.map[Blinky.w][Blinky.z]=ant;
                    ant=Mapa.map[Blinky.w][Blinky.z+1];
                    Mapa.map[Blinky.w][Blinky.z+1]=5;
                    Blinky.z+=1;  
                    arriba=false;
                    abajo=false;
                    izquierda=true;
                    derecha=false;
                    //System.out.println("Derecha");
                }
                else
                    if(/*(arriba==false) && */(Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w-1][Blinky.z];
                        Mapa.map[Blinky.w-1][Blinky.z]=5;
                        Blinky.w--;
                        abajo=true;   
                        arriba=false;
                        izquierda=false;
                        derecha=false;
                        //System.out.println("Arriba");
                    }
                    else
                        if(/*(izquierda==false) &&*/ (Mapa.map[Blinky.w][Blinky.z-1]==0) || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                            Mapa.map[Blinky.w][Blinky.z]=ant;
                            ant=Mapa.map[Blinky.w][Blinky.z-1];
                            Mapa.map[Blinky.w][Blinky.z-1]=5;
                            Blinky.z--;   
                            arriba=false;
                            abajo=false;
                            izquierda=false;
                            derecha=true;     
                           // System.out.println("Izquierda");
                        }
                        else
                            if(/*(abajo==false) &&*/ (Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w+1][Blinky.z];
                                Mapa.map[Blinky.w+1][Blinky.z]=5;
                                Blinky.w++;   
                                arriba=true;
                                abajo=false;
                                izquierda=false;
                                derecha=false;
                         //       System.out.println("Abajo");
                            }   
            }
            else
                if((Pacman.w>w && Pacman.z<z)){//ABAJO Y A LA IZQUIERDA
                  //  System.out.println("4");
                    if(/*(izquierda==false) &&*/ (Mapa.map[Blinky.w][Blinky.z-1]==0) || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w][Blinky.z-1];
                        Mapa.map[Blinky.w][Blinky.z-1]=5;
                        Blinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                        //System.out.println("Izquierda");
                    }
                    else
                        if(/*(abajo==false) && */(Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Blinky.w][Blinky.z]=ant;
                            ant=Mapa.map[Blinky.w+1][Blinky.z];
                            Mapa.map[Blinky.w+1][Blinky.z]=5;
                            Blinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                            //System.out.println("Abajo");
                        }   
                        else
                            if(/*(arriba==false) &&*/ (Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w-1][Blinky.z];
                                Mapa.map[Blinky.w-1][Blinky.z]=5;
                                Blinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                                //System.out.println("Arriba");
                            }
                            else
                                if(/*(derecha==false) && */(Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Blinky.w][Blinky.z]=ant;
                                    ant=Mapa.map[Blinky.w][Blinky.z+1];
                                    Mapa.map[Blinky.w][Blinky.z+1]=5;
                                    Blinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                                    //System.out.println("Derecha");
                                }
                }
        else
                    if((Pacman.w==w && Pacman.z<z)){ //IGUAL FILA Y A LA IZQUIERDA
                         if((izquierda==false) && (Mapa.map[Blinky.w][Blinky.z-1]==0) || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w][Blinky.z-1];
                        Mapa.map[Blinky.w][Blinky.z-1]=5;
                        Blinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
                         else
                              if((abajo==false) && (Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Blinky.w][Blinky.z]=ant;
                            ant=Mapa.map[Blinky.w+1][Blinky.z];
                            Mapa.map[Blinky.w+1][Blinky.z]=5;
                            Blinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }   
                        else
                            if((arriba==false) && (Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w-1][Blinky.z];
                                Mapa.map[Blinky.w-1][Blinky.z]=5;
                                Blinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                            else
                                if((derecha==false) && (Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Blinky.w][Blinky.z]=ant;
                                    ant=Mapa.map[Blinky.w][Blinky.z+1];
                                    Mapa.map[Blinky.w][Blinky.z+1]=5;
                                    Blinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                   
                    
                    }
        else
                    if((Pacman.w==w && Pacman.z>z)){ //IGUAL FILA Y A LA DERECHA
                    if((derecha==false) && (Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Blinky.w][Blinky.z]=ant;
                                    ant=Mapa.map[Blinky.w][Blinky.z+1];
                                    Mapa.map[Blinky.w][Blinky.z+1]=5;
                                    Blinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
                         if((arriba==false) && (Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w-1][Blinky.z];
                                Mapa.map[Blinky.w-1][Blinky.z]=5;
                                Blinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                    else
                             if((abajo==false) && (Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Blinky.w][Blinky.z]=ant;
                            ant=Mapa.map[Blinky.w+1][Pinky.z];
                            Mapa.map[Blinky.w+1][Blinky.z]=5;
                            Blinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }
                    else
                         if((izquierda==false) && (Mapa.map[Blinky.w][Blinky.z-1]==0) || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w][Blinky.z-1];
                        Mapa.map[Blinky.w][Blinky.z-1]=5;
                        Blinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
                    }
        else
            if((Pacman.w<w && Pacman.z==z)){ //IGUAL COLUMNA Y ARRIBA
              if((arriba==false) && (Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w-1][Blinky.z];
                                Mapa.map[Blinky.w-1][Blinky.z]=5;
                                Blinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                    else
                  if((derecha==false) && (Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Blinky.w][Blinky.z]=ant;
                                    ant=Mapa.map[Blinky.w][Blinky.z+1];
                                    Mapa.map[Blinky.w][Blinky.z+1]=5;
                                    Blinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
                       if((izquierda==false) && (Mapa.map[Blinky.w][Blinky.z-1]==0) || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w][Blinky.z-1];
                        Mapa.map[Blinky.w][Blinky.z-1]=5;
                        Blinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
              else
                            if((abajo==false) && (Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Blinky.w][Blinky.z]=ant;
                            ant=Mapa.map[Blinky.w+1][Blinky.z];
                            Mapa.map[Blinky.w+1][Blinky.z]=5;
                            Blinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }
                  
            }
        else
            if((Pacman.w>w && Pacman.z==z)){ //IGUAL COLUMNA Y ABAJO
                if((abajo==false) && (Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Blinky.w][Blinky.z]=ant;
                            ant=Mapa.map[Blinky.w+1][Blinky.z];
                            Mapa.map[Blinky.w+1][Blinky.z]=5;
                            Blinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                }
                else
                    if((izquierda==false) && (Mapa.map[Blinky.w][Blinky.z-1]==0) || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w][Blinky.z-1];
                        Mapa.map[Blinky.w][Blinky.z-1]=5;
                        Blinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
              else
                        if((derecha==false) && (Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Blinky.w][Blinky.z]=ant;
                                    ant=Mapa.map[Blinky.w][Blinky.z+1];
                                    Mapa.map[Blinky.w][Blinky.z+1]=5;
                                    Blinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
              if((arriba==false) && (Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w-1][Blinky.z];
                                Mapa.map[Blinky.w-1][Blinky.z]=5;
                                Blinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
            }//FIN SI ESTA EN IGUAL COLUMNA O FILA
            /*}
        });//FIN HILO MOVER
        mover_Bhilo.start();*/
    }//FIN DEL METODO MOVER
    
    
    
    
    
        public void correr(){
        //try {
            //Thread.sleep(1500);
       // } catch (InterruptedException ex) {
            //Logger.getLogger(Blinky.class.getName()).log(Level.SEVERE, null, ex);
        //}
            Thread mover_Bhilo = new Thread(new Runnable() {//HILO BLINKY
                
                @Override
            public void run() {
            
            
                    if ((Pacman.w>w) && (Pacman.z>z)){//ABAJO A LA DERECHA
           // System.out.println("1");
            if((arriba==false) && (Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
            Mapa.map[Blinky.w][Blinky.z]=ant;
            ant=Mapa.map[Blinky.w-1][Blinky.z];
            Mapa.map[Blinky.w-1][Blinky.z]=5;
            Blinky.w--;
            abajo=true;   
            arriba=false;
            izquierda=false;
            derecha=false;
            //System.out.println("Arriba");
            }
            else
                if((izquierda==false) && (Mapa.map[Blinky.w][Blinky.z-1]==0 || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3))){//MOVER IZQUIERDA
                    Mapa.map[Blinky.w][Blinky.z]=ant;
                    ant=Mapa.map[Blinky.w][Blinky.z-1];
                    Mapa.map[Blinky.w][Blinky.z-1]=5;
                    Blinky.z--;   
                    arriba=false;
                    abajo=false;
                    izquierda=false;
                    derecha=true;     
              //      System.out.println("Izquierda");
                }
                else
                            if((derecha==false) && (Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w][Blinky.z+1];
                                Mapa.map[Blinky.w][Blinky.z+1]=5;
                                Blinky.z+=1;  
                                arriba=false;
                                abajo=false;
                                izquierda=true;
                                derecha=false;
                  //              System.out.println("Derecha");
                            }
                else
                    if((abajo==false) && (Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7 || (Mapa.map[Blinky.w+1][Blinky.z]==3))){//MOVER ABAJO
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w+1][Blinky.z];
                        Mapa.map[Blinky.w+1][Blinky.z]=5;
                        Blinky.w++;   
                        arriba=true;
                        abajo=false;
                        izquierda=false;
                        derecha=false;
                //        System.out.println("Abajo");
                        }
                        
        }
        else
            if ((Pacman.w<w) && (Pacman.z<z)){//ABAJO Y A LA DERECHA
                //System.out.println("2");
                if((abajo==false) && (Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]== 7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w+1][Blinky.z];
                        Mapa.map[Blinky.w+1][Blinky.z]=5;
                        Blinky.w++;   
                        arriba=true;
                        abajo=false;
                        izquierda=false;
                        derecha=false;
                  //      System.out.println("Abajo");
                    }
                else
                    if((derecha==false) && (Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]== 7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w][Blinky.z+1];
                        Mapa.map[Blinky.w][Blinky.z+1]=5;
                        Blinky.z+=1;  
                        arriba=false;
                        abajo=false;
                        izquierda=true;
                        derecha=false;
                    //    System.out.println("Derecha");
                    }
                    else
                       if((izquierda==false) && (Mapa.map[Blinky.w][Blinky.z-1]==0)|| (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                            Mapa.map[Blinky.w][Blinky.z]=ant; 
                            ant=Mapa.map[Blinky.w][Blinky.z-1];
                            Mapa.map[Blinky.w][Blinky.z-1]=5;
                            Blinky.z--;   
                            arriba=false;
                            abajo=false;
                            izquierda=false;
                            derecha=true;     
                      //      System.out.println("Izquierda");
                        }
                        else
                            if((arriba==false) && (Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w-1][Blinky.z];
                                Mapa.map[Blinky.w-1][Blinky.z]=5;
                                Blinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                        //        System.out.println("Arriba");
                            }
            }
            else
            if (Pacman.w>w && Pacman.z<z){//ABAJO Y A LA IZQUIERDA
                //System.out.println("3");
                if((derecha==false) && (Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                            Mapa.map[Blinky.w][Blinky.z]=ant;
                            ant=Mapa.map[Blinky.w][Blinky.z+1];
                            Mapa.map[Blinky.w][Blinky.z+1]=5;
                            Blinky.z+=1;  
                            arriba=false;
                            abajo=false;
                            izquierda=true;
                            derecha=false;
                    //        System.out.println("Derecha");
                        }
                        else
                if((arriba==false) && (Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
                    Mapa.map[Blinky.w][Blinky.z]=ant;
                    ant=Mapa.map[Blinky.w-1][Blinky.z];
                    Mapa.map[Blinky.w-1][Blinky.z]=5;
                    Blinky.w--;
                    abajo=true;   
                    arriba=false;
                    izquierda=false;
                    derecha=false;
                  //  System.out.println("Arriba");
                    }
                    else
                        
                        if((izquierda==false) && (Mapa.map[Blinky.w][Blinky.z-1]==0) || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                            Mapa.map[Blinky.w][Blinky.z]=ant;
                            ant=Mapa.map[Blinky.w][Blinky.z-1];
                            Mapa.map[Blinky.w][Blinky.z-1]=5;
                            Blinky.z--;   
                            arriba=false;
                            abajo=false;
                            izquierda=false;
                            derecha=true;     
                      //      System.out.println("Izquierda");
                        }
                        else
                            if((abajo==false) && (Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w+1][Blinky.z];
                                Mapa.map[Blinky.w+1][Blinky.z]=5;
                                Blinky.w++;   
                                arriba=true;
                                abajo=false;
                                izquierda=false;
                                derecha=false;
                        //        System.out.println("Abajo");
                            }   
            }
            else
                if((Pacman.w<w && Pacman.z>z)){//ARRIBA Y A LA DERECHA
                    //System.out.println("5");
                    if((izquierda==false) && (Mapa.map[Blinky.w][Blinky.z-1]==0) || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w][Blinky.z-1];
                        Mapa.map[Blinky.w][Blinky.z-1]=5;
                        Blinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
                    else
                        if((abajo==false) && (Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Blinky.w][Blinky.z]=ant;
                            ant=Mapa.map[Blinky.w+1][Blinky.z];
                            Mapa.map[Blinky.w+1][Blinky.z]=5;
                            Blinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }   
                        else
                            if((arriba==false) && (Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w-1][Blinky.z];
                                Mapa.map[Blinky.w-1][Blinky.z]=5;
                                Blinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                            else
                                if((derecha==false) && (Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Blinky.w][Blinky.z]=ant;
                                    ant=Mapa.map[Blinky.w][Blinky.z+1];
                                    Mapa.map[Blinky.w][Blinky.z+1]=5;
                                    Blinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                                    
                } 
        else
                    if((Pacman.w==w && Pacman.z>z)){ //IGUAL FILA Y A LA DERECHA
                         if((izquierda==false) && (Mapa.map[Blinky.w][Blinky.z-1]==0) || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w][Blinky.z-1];
                        Mapa.map[Blinky.w][Blinky.z-1]=5;
                        Blinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");v
                    }
                         else
                              if((abajo==false) && (Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Blinky.w][Blinky.z]=ant;
                            ant=Mapa.map[Blinky.w+1][Blinky.z];
                            Mapa.map[Blinky.w+1][Blinky.z]=5;
                            Blinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }   
                        else
                            if((arriba==false) && (Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w-1][Blinky.z];
                                Mapa.map[Blinky.w-1][Blinky.z]=5;
                                Blinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                            else
                                if((derecha==false) && (Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Blinky.w][Blinky.z]=ant;
                                    ant=Mapa.map[Blinky.w][Blinky.z+1];
                                    Mapa.map[Blinky.w][Blinky.z+1]=5;
                                    Blinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                   
                    
                    }
        else
                    if((Pacman.w==w && Pacman.z<z)){ //IGUAL FILA Y A LA IZQUIERDA
                    if((derecha==false) && (Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Blinky.w][Blinky.z]=ant;
                                    ant=Mapa.map[Blinky.w][Blinky.z+1];
                                    Mapa.map[Blinky.w][Blinky.z+1]=5;
                                    Blinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
                         if((arriba==false) && (Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w-1][Blinky.z];
                                Mapa.map[Blinky.w-1][Blinky.z]=5;
                                Blinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                    else
                             if((abajo==false) && (Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Blinky.w][Blinky.z]=ant;
                            ant=Mapa.map[Blinky.w+1][Blinky.z];
                            Mapa.map[Blinky.w+1][Blinky.z]=5;
                            Blinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }
                    else
                         if((izquierda==false) && (Mapa.map[Blinky.w][Blinky.z-1]==0) || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w][Blinky.z-1];
                        Mapa.map[Blinky.w][Blinky.z-1]=5;
                        Blinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
                    }
        else
            if((Pacman.w>w && Pacman.z==z)){ //IGUAL COLUMNA Y ABAJO
              if((arriba==false) && (Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w-1][Blinky.z];
                                Mapa.map[Blinky.w-1][Blinky.z]=5;
                                Blinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                    else
                  if((derecha==false) && (Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Blinky.w][Blinky.z]=ant;
                                    ant=Mapa.map[Blinky.w][Blinky.z+1];
                                    Mapa.map[Blinky.w][Blinky.z+1]=5;
                                    Blinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
                       if((izquierda==false) && (Mapa.map[Blinky.w][Blinky.z-1]==0) || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w][Blinky.z-1];
                        Mapa.map[Blinky.w][Blinky.z-1]=5;
                        Blinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
              else
                            if((abajo==false) && (Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Blinky.w][Blinky.z]=ant;
                            ant=Mapa.map[Blinky.w+1][Blinky.z];
                            Mapa.map[Blinky.w+1][Blinky.z]=5;
                            Blinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }
                  
            }
        else
            if((Pacman.w<w && Pacman.z==z)){ //IGUAL COLUMNA Y ARRIBA
                if((abajo==false) && (Mapa.map[Blinky.w+1][Blinky.z]==0) || (Mapa.map[Blinky.w+1][Blinky.z]==7) || (Mapa.map[Blinky.w+1][Blinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Blinky.w][Blinky.z]=ant;
                            ant=Mapa.map[Blinky.w+1][Blinky.z];
                            Mapa.map[Blinky.w+1][Blinky.z]=5;
                            Blinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                }
                else
                    if((izquierda==false) && (Mapa.map[Blinky.w][Blinky.z-1]==0) || (Mapa.map[Blinky.w][Blinky.z-1]==7) || (Mapa.map[Blinky.w][Blinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Blinky.w][Blinky.z]=ant;
                        ant=Mapa.map[Blinky.w][Blinky.z-1];
                        Mapa.map[Blinky.w][Blinky.z-1]=5;
                        Blinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
              else
                        if((derecha==false) && (Mapa.map[Blinky.w][Blinky.z+1]==0) || (Mapa.map[Blinky.w][Blinky.z+1]==7) || (Mapa.map[Blinky.w][Blinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Blinky.w][Blinky.z]=ant;
                                    ant=Mapa.map[Blinky.w][Blinky.z+1];
                                    Mapa.map[Blinky.w][Blinky.z+1]=5;
                                    Blinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
              if((arriba==false) && (Mapa.map[Blinky.w-1][Blinky.z]==0) || (Mapa.map[Blinky.w-1][Blinky.z]==7) || (Mapa.map[Blinky.w-1][Blinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Blinky.w][Blinky.z]=ant;
                                ant=Mapa.map[Blinky.w-1][Blinky.z];
                                Mapa.map[Blinky.w-1][Blinky.z]=5;
                                Blinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
            }//FIN SI ESTA EN IGUAL COLUMNA O FILA
                }
            });//FIN HILO MOVER
        mover_Bhilo.start();
                        
        }// FIN DE CORRE


    
    public void comer(Pacman pac){
        if(super.isPuedes_comer()==true){
        if ((w==Pacman.w)&& (z==Pacman.z)){
            ant=7;
            pac.reaparecer();
        }
        }
    }
    
     public void reaparecer(){
        w=posicionI[0];
        z= posicionI[1];
 
    }
    
    
    
}//FIN DE CLASE BLINKY
    
//////////////////////URGENTE ACOMODAR A BLINKY AL MENOS PERSIGUE AL PACMAN :D////////////////////
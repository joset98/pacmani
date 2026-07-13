/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author meganiu
 */
package Logica;

import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Inky extends Personaje {
    public static int w;
    public static int z;
    public int ant = 7;
    public boolean arriba=false;
    public boolean abajo=false;
    public boolean izquierda=true;
    public boolean derecha=false; 
    
    
    public Inky (){
    super("Inky", "Azul", 2);
    }
    
    public void mover(){
            /*        try {
            Thread.sleep(1500);
        } catch (InterruptedException ex) {
            Logger.getLogger(Blinky.class.getName()).log(Level.SEVERE, null, ex);
        }*/
    /*   Thread mover_Bhilo = new Thread(new Runnable() {//HILO BLINKY
                
        @Override
        public void run() {*/
        int aux=0;
        int m=0;
         Random rn = new Random();
        while(aux==0){
           
            m = rn.nextInt((4)+1);
            //System.out.println(m);
            switch(m){
        
            case 1:
            if(/*(arriba==false) &&*/ (Mapa.map[Inky.w-1][Inky.z]==0) || (Mapa.map[Inky.w-1][Inky.z]==7) || (Mapa.map[Inky.w-1][Inky.z]==3)){//MOVER ARRIBA
            Mapa.map[Inky.w][Inky.z]=ant;
            ant=Mapa.map[Inky.w-1][Inky.z];
            Mapa.map[Inky.w-1][Inky.z]=8;
            aux=1;
            Inky.w--;
            abajo=true;   
            arriba=false;
            izquierda=false;
            derecha=false;
            //System.out.println("Arriba");
            }
            break;
      
                case 2:
                if(/*(izquierda==false) &&*/ (Mapa.map[Inky.w][Inky.z-1]==0) || (Mapa.map[Inky.w][Inky.z-1]==7) || (Mapa.map[Inky.w][Inky.z-1]==3)){//MOVER IZQUIERDA
                    Mapa.map[Inky.w][Inky.z]=ant;
                    ant=Mapa.map[Inky.w][Inky.z-1];
                    Mapa.map[Inky.w][Inky.z-1]=8;
                    aux=2;
                    Inky.z--;   
                    arriba=false;
                    abajo=false;
                    izquierda=false;
                    derecha=true;     
              //      System.out.println("Izquierda");
                }
                break;
          
                case 3:
                    if(/*(derecha==false) && */(Mapa.map[Inky.w][Inky.z+1]==0) || (Mapa.map[Inky.w][Inky.z+1]==7) || (Mapa.map[Inky.w][Inky.z+1]==3)){//MOVER DERECHA
                        Mapa.map[Inky.w][Inky.z]=ant;
                        ant=Mapa.map[Inky.w][Inky.z+1];
                        Mapa.map[Inky.w][Inky.z+1]=8;
                        aux=3;
                        Inky.z+=1;  
                        arriba=false;
                        abajo=false;
                        izquierda=true;
                        derecha=false;

                    }
                break;
           
                case 4:
                        if(/*(abajo==false) &&*/ (Mapa.map[Inky.w+1][Inky.z]==0) || (Mapa.map[Inky.w+1][Inky.z]==7) || (Mapa.map[Inky.w+1][Inky.z]==3)){//MOVER ABAJO
                            Mapa.map[Inky.w][Inky.z]=ant;
                            ant=Mapa.map[Inky.w+1][Inky.z];
                            Mapa.map[Inky.w+1][Inky.z]=8;
                            aux=4;
                            Inky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
   
                        }
                break;
        }
    }
        
     /* }
            });//FIN HILO CORRER
        mover_Bhilo.start(); */ 
    }//FIN DE MOVER
    
    
    
    
            public void correr(){
             /*               try {
            Thread.sleep(1500);
        } catch (InterruptedException ex) {
            Logger.getLogger(Blinky.class.getName()).log(Level.SEVERE, null, ex);
        }
       Thread mover_Bhilo = new Thread(new Runnable() {//HILO BLINKY
                
        @Override
        public void run() {*/
                    if ((Pacman.w>w) && (Pacman.z>z)){//ABAJO A LA DERECHA
           // System.out.println("1");
            if((arriba==false) && (Mapa.map[Inky.w-1][Inky.z]==0) || (Mapa.map[Inky.w-1][Inky.z]==7) || (Mapa.map[Inky.w-1][Inky.z]==3)){//MOVER ARRIBA
            Mapa.map[Inky.w][Inky.z]=ant;
            ant=Mapa.map[Inky.w-1][Inky.z];
            Mapa.map[Inky.w-1][Inky.z]=8;
            Inky.w--;
            abajo=true;   
            arriba=false;
            izquierda=false;
            derecha=false;
            //System.out.println("Arriba");
            }
            else
                if((izquierda==false) && (Mapa.map[Inky.w][Inky.z-1]==0 || (Mapa.map[Inky.w][Inky.z-1]==7) || (Mapa.map[Inky.w][Inky.z-1]==3))){//MOVER IZQUIERDA
                    Mapa.map[Inky.w][Inky.z]=ant;
                    ant=Mapa.map[Inky.w][Inky.z-1];
                    Mapa.map[Inky.w][Inky.z-1]=8;
                    Inky.z--;   
                    arriba=false;
                    abajo=false;
                    izquierda=false;
                    derecha=true;     
              //      System.out.println("Izquierda");
                }
                else
                            if((derecha==false) && (Mapa.map[Inky.w][Inky.z+1]==0) || (Mapa.map[Inky.w][Inky.z+1]==7) || (Mapa.map[Inky.w][Inky.z+1]==3)){//MOVER DERECHA
                                Mapa.map[Inky.w][Inky.z]=ant;
                                ant=Mapa.map[Inky.w][Inky.z+1];
                                Mapa.map[Inky.w][Inky.z+1]=8;
                                Inky.z+=1;  
                                arriba=false;
                                abajo=false;
                                izquierda=true;
                                derecha=false;
                  //              System.out.println("Derecha");
                            }
                else
                    if((abajo==false) && (Mapa.map[Inky.w+1][Inky.z]==0) || (Mapa.map[Inky.w+1][Inky.z]==7 || (Mapa.map[Inky.w+1][Inky.z]==3))){//MOVER ABAJO
                        Mapa.map[Inky.w][Inky.z]=ant;
                        ant=Mapa.map[Inky.w+1][Inky.z];
                        Mapa.map[Inky.w+1][Inky.z]=8;
                        Inky.w++;   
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
                if((abajo==false) && (Mapa.map[Inky.w+1][Inky.z]==0) || (Mapa.map[Inky.w+1][Inky.z]== 7) || (Mapa.map[Inky.w+1][Inky.z]==3)){//MOVER ABAJO
                        Mapa.map[Inky.w][Inky.z]=ant;
                        ant=Mapa.map[Inky.w+1][Inky.z];
                        Mapa.map[Inky.w+1][Inky.z]=8;
                        Inky.w++;   
                        arriba=true;
                        abajo=false;
                        izquierda=false;
                        derecha=false;
                  //      System.out.println("Abajo");
                    }
                else
                    if((derecha==false) && (Mapa.map[Inky.w][Inky.z+1]==0) || (Mapa.map[Inky.w][Inky.z+1]== 7) || (Mapa.map[Inky.w][Inky.z+1]==3)){//MOVER DERECHA
                        Mapa.map[Inky.w][Inky.z]=ant;
                        ant=Mapa.map[Inky.w][Inky.z+1];
                        Mapa.map[Inky.w][Inky.z+1]=8;
                        Inky.z+=1;  
                        arriba=false;
                        abajo=false;
                        izquierda=true;
                        derecha=false;
                    //    System.out.println("Derecha");
                    }
                    else
                       if((izquierda==false) && (Mapa.map[Inky.w][Inky.z-1]==0)|| (Mapa.map[Inky.w][Inky.z-1]==7) || (Mapa.map[Inky.w][Inky.z-1]==3)){//MOVER IZQUIERDA
                            Mapa.map[Inky.w][Inky.z]=ant; 
                            ant=Mapa.map[Inky.w][Inky.z-1];
                            Mapa.map[Inky.w][Inky.z-1]=8;
                            Inky.z--;   
                            arriba=false;
                            abajo=false;
                            izquierda=false;
                            derecha=true;     
                      //      System.out.println("Izquierda");
                        }
                        else
                            if((arriba==false) && (Mapa.map[Inky.w-1][Inky.z]==0) || (Mapa.map[Inky.w-1][Inky.z]==7) || (Mapa.map[Inky.w-1][Inky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Inky.w][Inky.z]=ant;
                                ant=Mapa.map[Inky.w-1][Inky.z];
                                Mapa.map[Inky.w-1][Inky.z]=8;
                                Inky.w--;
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
                if((derecha==false) && (Mapa.map[Inky.w][Inky.z+1]==0) || (Mapa.map[Inky.w][Inky.z+1]==7) || (Mapa.map[Inky.w][Inky.z+1]==3)){//MOVER DERECHA
                            Mapa.map[Inky.w][Inky.z]=ant;
                            ant=Mapa.map[Inky.w][Inky.z+1];
                            Mapa.map[Inky.w][Inky.z+1]=8;
                            Inky.z+=1;  
                            arriba=false;
                            abajo=false;
                            izquierda=true;
                            derecha=false;
                    //        System.out.println("Derecha");
                        }
                        else
                if((arriba==false) && (Mapa.map[Inky.w-1][Inky.z]==0) || (Mapa.map[Inky.w-1][Inky.z]==7) || (Mapa.map[Inky.w-1][Inky.z]==3)){//MOVER ARRIBA
                    Mapa.map[Inky.w][Inky.z]=ant;
                    ant=Mapa.map[Inky.w-1][Inky.z];
                    Mapa.map[Inky.w-1][Inky.z]=8;
                    Inky.w--;
                    abajo=true;   
                    arriba=false;
                    izquierda=false;
                    derecha=false;
                  //  System.out.println("Arriba");
                    }
                    else
                        
                        if((izquierda==false) && (Mapa.map[Inky.w][Inky.z-1]==0) || (Mapa.map[Inky.w][Inky.z-1]==7) || (Mapa.map[Inky.w][Inky.z-1]==3)){//MOVER IZQUIERDA
                            Mapa.map[Inky.w][Inky.z]=ant;
                            ant=Mapa.map[Inky.w][Inky.z-1];
                            Mapa.map[Inky.w][Inky.z-1]=8;
                            Inky.z--;   
                            arriba=false;
                            abajo=false;
                            izquierda=false;
                            derecha=true;     
                      //      System.out.println("Izquierda");
                        }
                        else
                            if((abajo==false) && (Mapa.map[Inky.w+1][Inky.z]==0) || (Mapa.map[Inky.w+1][Inky.z]==7) || (Mapa.map[Inky.w+1][Inky.z]==3)){//MOVER ABAJO
                                Mapa.map[Inky.w][Inky.z]=ant;
                                ant=Mapa.map[Inky.w+1][Inky.z];
                                Mapa.map[Inky.w+1][Inky.z]=8;
                                Inky.w++;   
                                arriba=true;
                                abajo=false;
                                izquierda=false;
                                derecha=false;
                        //        System.out.println("Abajo");
                            }   
            }
            else
                if((Pacman.w<w && Pacman.z>z)){//ARRIBA Y A LA DERECHA
                    //System.out.println("4");
                    if((izquierda==false) && (Mapa.map[Inky.w][Inky.z-1]==0) || (Mapa.map[Inky.w][Inky.z-1]==7) || (Mapa.map[Inky.w][Inky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Inky.w][Inky.z]=ant;
                        ant=Mapa.map[Inky.w][Inky.z-1];
                        Mapa.map[Inky.w][Inky.z-1]=8;
                        Inky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
                    else
                        if((abajo==false) && (Mapa.map[Inky.w+1][Inky.z]==0) || (Mapa.map[Inky.w+1][Inky.z]==7) || (Mapa.map[Inky.w+1][Inky.z]==3)){//MOVER ABAJO
                            Mapa.map[Inky.w][Inky.z]=ant;
                            ant=Mapa.map[Inky.w+1][Inky.z];
                            Mapa.map[Inky.w+1][Inky.z]=8;
                            Inky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }   
                        else
                            if((arriba==false) && (Mapa.map[Inky.w-1][Inky.z]==0) || (Mapa.map[Inky.w-1][Inky.z]==7) || (Mapa.map[Inky.w-1][Inky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Inky.w][Inky.z]=ant;
                                ant=Mapa.map[Inky.w-1][Inky.z];
                                Mapa.map[Inky.w-1][Inky.z]=8;
                                Inky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                            else
                                if((derecha==false) && (Mapa.map[Inky.w][Inky.z+1]==0) || (Mapa.map[Inky.w][Inky.z+1]==7) || (Mapa.map[Inky.w][Inky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Inky.w][Inky.z]=ant;
                                    ant=Mapa.map[Inky.w][Inky.z+1];
                                    Mapa.map[Inky.w][Inky.z+1]=8;
                                    Inky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                                    
                } 
        else
                    if((Pacman.w==w && Pacman.z>z)){ //IGUAL FILA Y A LA DERECHA
                         if((izquierda==false) && (Mapa.map[Inky.w][Inky.z-1]==0) || (Mapa.map[Inky.w][Inky.z-1]==7) || (Mapa.map[Inky.w][Inky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Inky.w][Inky.z]=ant;
                        ant=Mapa.map[Inky.w][Inky.z-1];
                        Mapa.map[Inky.w][Inky.z-1]=8;
                        Inky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");v
                    }
                         else
                              if((abajo==false) && (Mapa.map[Inky.w+1][Inky.z]==0) || (Mapa.map[Inky.w+1][Inky.z]==7) || (Mapa.map[Inky.w+1][Inky.z]==3)){//MOVER ABAJO
                            Mapa.map[Inky.w][Inky.z]=ant;
                            ant=Mapa.map[Inky.w+1][Inky.z];
                            Mapa.map[Inky.w+1][Inky.z]=8;
                            Pinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }   
                        else
                            if((arriba==false) && (Mapa.map[Inky.w-1][Inky.z]==0) || (Mapa.map[Inky.w-1][Inky.z]==7) || (Mapa.map[Inky.w-1][Inky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Inky.w][Inky.z]=ant;
                                ant=Mapa.map[Inky.w-1][Inky.z];
                                Mapa.map[Inky.w-1][Inky.z]=8;
                                Inky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                            else
                                if((derecha==false) && (Mapa.map[Inky.w][Inky.z+1]==0) || (Mapa.map[Inky.w][Inky.z+1]==7) || (Mapa.map[Inky.w][Inky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Inky.w][Inky.z]=ant;
                                    ant=Mapa.map[Inky.w][Inky.z+1];
                                    Mapa.map[Inky.w][Inky.z+1]=8;
                                    Inky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                   
                    
                    }
        else
                    if((Pacman.w==w && Pacman.z<z)){ //IGUAL FILA Y A LA IZQUIERDA
                    if((derecha==false) && (Mapa.map[Inky.w][Inky.z+1]==0) || (Mapa.map[Inky.w][Inky.z+1]==7) || (Mapa.map[Inky.w][Inky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Inky.w][Inky.z]=ant;
                                    ant=Mapa.map[Inky.w][Inky.z+1];
                                    Mapa.map[Inky.w][Inky.z+1]=8;
                                    Inky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
                         if((arriba==false) && (Mapa.map[Inky.w-1][Inky.z]==0) || (Mapa.map[Inky.w-1][Inky.z]==7) || (Mapa.map[Inky.w-1][Inky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Inky.w][Inky.z]=ant;
                                ant=Mapa.map[Inky.w-1][Inky.z];
                                Mapa.map[Inky.w-1][Inky.z]=8;
                                Inky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                    else
                             if((abajo==false) && (Mapa.map[Inky.w+1][Inky.z]==0) || (Mapa.map[Inky.w+1][Inky.z]==7) || (Mapa.map[Inky.w+1][Inky.z]==3)){//MOVER ABAJO
                            Mapa.map[Inky.w][Inky.z]=ant;
                            ant=Mapa.map[Inky.w+1][Inky.z];
                            Mapa.map[Inky.w+1][Inky.z]=8;
                            Inky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }
                    else
                         if((izquierda==false) && (Mapa.map[Inky.w][Inky.z-1]==0) || (Mapa.map[Inky.w][Inky.z-1]==7) || (Mapa.map[Inky.w][Inky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Inky.w][Inky.z]=ant;
                        ant=Mapa.map[Inky.w][Inky.z-1];
                        Mapa.map[Inky.w][Inky.z-1]=8;
                        Inky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
                    }
        else
            if((Pacman.w>w && Pacman.z==z)){ //IGUAL COLUMNA Y ABAJO
              if((arriba==false) && (Mapa.map[Inky.w-1][Inky.z]==0) || (Mapa.map[Inky.w-1][Inky.z]==7) || (Mapa.map[Inky.w-1][Inky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Inky.w][Inky.z]=ant;
                                ant=Mapa.map[Inky.w-1][Inky.z];
                                Mapa.map[Inky.w-1][Inky.z]=8;
                                Inky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                    else
                  if((derecha==false) && (Mapa.map[Inky.w][Inky.z+1]==0) || (Mapa.map[Inky.w][Inky.z+1]==7) || (Mapa.map[Inky.w][Inky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Inky.w][Inky.z]=ant;
                                    ant=Mapa.map[Inky.w][Inky.z+1];
                                    Mapa.map[Inky.w][Inky.z+1]=8;
                                    Inky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
                       if((izquierda==false) && (Mapa.map[Inky.w][Inky.z-1]==0) || (Mapa.map[Inky.w][Inky.z-1]==7) || (Mapa.map[Inky.w][Inky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Inky.w][Inky.z]=ant;
                        ant=Mapa.map[Inky.w][Inky.z-1];
                        Mapa.map[Inky.w][Inky.z-1]=8;
                        Inky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
              else
                            if((abajo==false) && (Mapa.map[Inky.w+1][Inky.z]==0) || (Mapa.map[Inky.w+1][Inky.z]==7) || (Mapa.map[Inky.w+1][Inky.z]==3)){//MOVER ABAJO
                            Mapa.map[Inky.w][Inky.z]=ant;
                            ant=Mapa.map[Inky.w+1][Inky.z];
                            Mapa.map[Inky.w+1][Inky.z]=8;
                            Inky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }
                  
            }
        else
            if((Pacman.w<w && Pacman.z==z)){ //IGUAL COLUMNA Y ARRIBA
                if((abajo==false) && (Mapa.map[Inky.w+1][Inky.z]==0) || (Mapa.map[Inky.w+1][Inky.z]==7) || (Mapa.map[Inky.w+1][Inky.z]==3)){//MOVER ABAJO
                            Mapa.map[Inky.w][Inky.z]=ant;
                            ant=Mapa.map[Inky.w+1][Inky.z];
                            Mapa.map[Inky.w+1][Inky.z]=8;
                            Inky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                }
                else
                    if((izquierda==false) && (Mapa.map[Inky.w][Inky.z-1]==0) || (Mapa.map[Inky.w][Inky.z-1]==7) || (Mapa.map[Inky.w][Inky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Inky.w][Inky.z]=ant;
                        ant=Mapa.map[Inky.w][Inky.z-1];
                        Mapa.map[Inky.w][Inky.z-1]=8;
                        Inky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
              else
                        if((derecha==false) && (Mapa.map[Inky.w][Inky.z+1]==0) || (Mapa.map[Inky.w][Inky.z+1]==7) || (Mapa.map[Inky.w][Inky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Inky.w][Inky.z]=ant;
                                    ant=Mapa.map[Inky.w][Inky.z+1];
                                    Mapa.map[Inky.w][Inky.z+1]=8;
                                    Inky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
              if((arriba==false) && (Mapa.map[Inky.w-1][Inky.z]==0) || (Mapa.map[Inky.w-1][Inky.z]==7) || (Mapa.map[Inky.w-1][Inky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Inky.w][Inky.z]=ant;
                                ant=Mapa.map[Inky.w-1][Inky.z];
                                Mapa.map[Inky.w-1][Inky.z]=8;
                                Inky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
            }//FIN SI ESTA EN IGUAL COLUMNA O FILA
           /* }
            });//FIN HILO CORRER
        mover_Bhilo.start();*/
                        
        }// FIN DE CORRE
    
    public void comer(Pacman pac){
        if(super.isPuedes_comer()==true){
        if ((w==Pacman.w)&& (z==Pacman.z)){
            ant=7;
            pac.reaparecer();
        }
        }
    }//FIN DE COMER
    
    public void reaparecer(){
        w=posicionI[0];
        z= posicionI[1];
 
    }//FIN DE REAPARECER
    
}//FIN DE CLASE INKY
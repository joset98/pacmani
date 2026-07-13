/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author meganiu
 */
package Logica;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Pinky extends Personaje {
    public int ant=7;
    public static int w;
    public static int z;
    public boolean arriba=false;
    public boolean abajo=false;
    public boolean izquierda=true;
    public boolean derecha=false;
    
    
    public Pinky (){
    super("Pinky", "rosa", 1);
    }
    
    
        public void mover(){
            
        /*    try {
            Thread.sleep(1500);
        } catch (InterruptedException ex) {
            Logger.getLogger(Blinky.class.getName()).log(Level.SEVERE, null, ex);
        }*/
      /* Thread mover_Bhilo = new Thread(new Runnable() {//HILO BLINKY
                
        @Override
        public void run() {*/
       
       // for(int i=0; i<56; i++)
         //   for(int j=0; j<56; j++)
        if ((Pacman.w<w) && (Pacman.z<z)){//ARRIBA Y A LA IZQUIERDA
           // System.out.println("1");
            if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
            Mapa.map[Pinky.w][Pinky.z]=ant;
            ant=Mapa.map[Pinky.w-1][Pinky.z];
            Mapa.map[Pinky.w-1][Pinky.z]=6;
            Pinky.w--;
            abajo=true;   
            arriba=false;
            izquierda=false;
            derecha=false;
            //System.out.println("Arriba");
            }
            else
                if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0 || (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3))){//MOVER IZQUIERDA
                    Mapa.map[Pinky.w][Pinky.z]=ant;
                    ant=Mapa.map[Pinky.w][Pinky.z-1];
                    Mapa.map[Pinky.w][Pinky.z-1]=6;
                    Pinky.z--;   
                    arriba=false;
                    abajo=false;
                    izquierda=false;
                    derecha=true;     
              //      System.out.println("Izquierda");
                }
                else
                            if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]==7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w][Pinky.z+1];
                                Mapa.map[Pinky.w][Pinky.z+1]=6;
                                Pinky.z+=1;  
                                arriba=false;
                                abajo=false;
                                izquierda=true;
                                derecha=false;
                  //              System.out.println("Derecha");
                            }
                else
                    if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]==7 || (Mapa.map[Pinky.w+1][Pinky.z]==3))){//MOVER ABAJO
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w+1][Pinky.z];
                        Mapa.map[Pinky.w+1][Pinky.z]=6;
                        Pinky.w++;   
                        arriba=true;
                        abajo=false;
                        izquierda=false;
                        derecha=false;
                //        System.out.println("Abajo");
                        }
                        
        }
        else
            if ((Pacman.w>w) && (Pacman.z>z)){//ABAJO Y A LA DERECHA
                //System.out.println("2");
                if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]== 7) || (Mapa.map[Pinky.w+1][Pinky.z]==3)){//MOVER ABAJO
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w+1][Pinky.z];
                        Mapa.map[Pinky.w+1][Pinky.z]=6;
                        Pinky.w++;   
                        arriba=true;
                        abajo=false;
                        izquierda=false;
                        derecha=false;
                  //      System.out.println("Abajo");
                    }
                else
                    if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]== 7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w][Pinky.z+1];
                        Mapa.map[Pinky.w][Pinky.z+1]=6;
                        Pinky.z+=1;  
                        arriba=false;
                        abajo=false;
                        izquierda=true;
                        derecha=false;
                    //    System.out.println("Derecha");
                    }
                    else
                       if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0)|| (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3)){//MOVER IZQUIERDA
                            Mapa.map[Pinky.w][Pinky.z]=ant; 
                            ant=Mapa.map[Pinky.w][Pinky.z-1];
                            Mapa.map[Pinky.w][Pinky.z-1]=6;
                            Pinky.z--;   
                            arriba=false;
                            abajo=false;
                            izquierda=false;
                            derecha=true;     
                      //      System.out.println("Izquierda");
                        }
                        else
                            if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w-1][Pinky.z];
                                Mapa.map[Pinky.w-1][Pinky.z]=6;
                                Pinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                        //        System.out.println("Arriba");
                            }
            }
            else
            if (Pacman.w<w && Pacman.z>z){//ARRIBA Y A LA DERECHA
                //System.out.println("3");
                if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]==7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                            Mapa.map[Pinky.w][Pinky.z]=ant;
                            ant=Mapa.map[Pinky.w][Pinky.z+1];
                            Mapa.map[Pinky.w][Pinky.z+1]=6;
                            Pinky.z+=1;  
                            arriba=false;
                            abajo=false;
                            izquierda=true;
                            derecha=false;
                    //        System.out.println("Derecha");
                        }
                        else
                if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
                    Mapa.map[Pinky.w][Pinky.z]=ant;
                    ant=Mapa.map[Pinky.w-1][Pinky.z];
                    Mapa.map[Pinky.w-1][Pinky.z]=6;
                    Pinky.w--;
                    abajo=true;   
                    arriba=false;
                    izquierda=false;
                    derecha=false;
                  //  System.out.println("Arriba");
                    }
                    else
                        
                        if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0) || (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3)){//MOVER IZQUIERDA
                            Mapa.map[Pinky.w][Pinky.z]=ant;
                            ant=Mapa.map[Pinky.w][Pinky.z-1];
                            Mapa.map[Pinky.w][Pinky.z-1]=6;
                            Pinky.z--;   
                            arriba=false;
                            abajo=false;
                            izquierda=false;
                            derecha=true;     
                      //      System.out.println("Izquierda");
                        }
                        else
                            if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]==7) || (Mapa.map[Pinky.w+1][Pinky.z]==3)){//MOVER ABAJO
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w+1][Pinky.z];
                                Mapa.map[Pinky.w+1][Pinky.z]=6;
                                Pinky.w++;   
                                arriba=true;
                                abajo=false;
                                izquierda=false;
                                derecha=false;
                        //        System.out.println("Abajo");
                            }   
            }
            else
                if((Pacman.w>w && Pacman.z<z)){//ABAJO Y A LA IZQUIERDA
                    //System.out.println("4");
                    if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0) || (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w][Pinky.z-1];
                        Mapa.map[Pinky.w][Pinky.z-1]=6;
                        Pinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
                    else
                        if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]==7) || (Mapa.map[Pinky.w+1][Pinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Pinky.w][Pinky.z]=ant;
                            ant=Mapa.map[Pinky.w+1][Pinky.z];
                            Mapa.map[Pinky.w+1][Pinky.z]=6;
                            Pinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }   
                        else
                            if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w-1][Pinky.z];
                                Mapa.map[Pinky.w-1][Pinky.z]=6;
                                Pinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                            else
                                if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]==7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Pinky.w][Pinky.z]=ant;
                                    ant=Mapa.map[Pinky.w][Pinky.z+1];
                                    Mapa.map[Pinky.w][Pinky.z+1]=6;
                                    Pinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                                    
                } 
        else
                    if((Pacman.w==w && Pacman.z<z)){ //IGUAL FILA Y A LA IZQUIERDA
                         if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0) || (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w][Pinky.z-1];
                        Mapa.map[Pinky.w][Pinky.z-1]=6;
                        Pinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
                         else
                              if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]==7) || (Mapa.map[Pinky.w+1][Pinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Pinky.w][Pinky.z]=ant;
                            ant=Mapa.map[Pinky.w+1][Pinky.z];
                            Mapa.map[Pinky.w+1][Pinky.z]=6;
                            Pinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }   
                        else
                            if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w-1][Pinky.z];
                                Mapa.map[Pinky.w-1][Pinky.z]=6;
                                Pinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                            else
                                if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]==7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Pinky.w][Pinky.z]=ant;
                                    ant=Mapa.map[Pinky.w][Pinky.z+1];
                                    Mapa.map[Pinky.w][Pinky.z+1]=6;
                                    Pinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                   
                    
                    }
        else
                    if((Pacman.w==w && Pacman.z>z)){ //IGUAL FILA Y A LA DERECHA
                    if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]==7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Pinky.w][Pinky.z]=ant;
                                    ant=Mapa.map[Pinky.w][Pinky.z+1];
                                    Mapa.map[Pinky.w][Pinky.z+1]=6;
                                    Pinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
                         if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w-1][Pinky.z];
                                Mapa.map[Pinky.w-1][Pinky.z]=6;
                                Pinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                    else
                             if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]==7) || (Mapa.map[Pinky.w+1][Pinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Pinky.w][Pinky.z]=ant;
                            ant=Mapa.map[Pinky.w+1][Pinky.z];
                            Mapa.map[Pinky.w+1][Pinky.z]=6;
                            Pinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }
                    else
                         if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0) || (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w][Pinky.z-1];
                        Mapa.map[Pinky.w][Pinky.z-1]=6;
                        Pinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
                    }
        else
            if((Pacman.w<w && Pacman.z==z)){ //IGUAL COLUMNA Y ARRIBA
              if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w-1][Pinky.z];
                                Mapa.map[Pinky.w-1][Pinky.z]=6;
                                Pinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                    else
                  if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]==7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Pinky.w][Pinky.z]=ant;
                                    ant=Mapa.map[Pinky.w][Pinky.z+1];
                                    Mapa.map[Pinky.w][Pinky.z+1]=6;
                                    Pinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
                       if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0) || (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w][Pinky.z-1];
                        Mapa.map[Pinky.w][Pinky.z-1]=6;
                        Pinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
              else
                            if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]==7) || (Mapa.map[Pinky.w+1][Pinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Pinky.w][Pinky.z]=ant;
                            ant=Mapa.map[Pinky.w+1][Pinky.z];
                            Mapa.map[Pinky.w+1][Pinky.z]=6;
                            Pinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }
                  
            }
        else
            if((Pacman.w>w && Pacman.z==z)){ //IGUAL COLUMNA Y ABAJO
                if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]==7) || (Mapa.map[Pinky.w+1][Pinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Pinky.w][Pinky.z]=ant;
                            ant=Mapa.map[Pinky.w+1][Pinky.z];
                            Mapa.map[Pinky.w+1][Pinky.z]=6;
                            Pinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                }
                else
                    if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0) || (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w][Pinky.z-1];
                        Mapa.map[Pinky.w][Pinky.z-1]=6;
                        Pinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
              else
                        if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]==7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Pinky.w][Pinky.z]=ant;
                                    ant=Mapa.map[Pinky.w][Pinky.z+1];
                                    Mapa.map[Pinky.w][Pinky.z+1]=6;
                                    Pinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
              if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w-1][Pinky.z];
                                Mapa.map[Pinky.w-1][Pinky.z]=6;
                                Pinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
            }//FIN SI ESTA EN IGUAL COLUMNA O FILA
      /*  }
            });//FIN HILO MOVER
        mover_Bhilo.start();*/
                        
        }// FIN DE MOVEEEEER
        
        
        
        
        
        public void correr(){
            /*try {
            Thread.sleep(1500);
        } catch (InterruptedException ex) {
            Logger.getLogger(Blinky.class.getName()).log(Level.SEVERE, null, ex);
        }
       Thread mover_Bhilo = new Thread(new Runnable() {//HILO BLINKY
                
        @Override
        public void run() {*/
        
                    if ((Pacman.w>w) && (Pacman.z>z)){//ABAJO A LA DERECHA
           // System.out.println("1");
            if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
            Mapa.map[Pinky.w][Pinky.z]=ant;
            ant=Mapa.map[Pinky.w-1][Pinky.z];
            Mapa.map[Pinky.w-1][Pinky.z]=6;
            Pinky.w--;
            abajo=true;   
            arriba=false;
            izquierda=false;
            derecha=false;
            //System.out.println("Arriba");
            }
            else
                if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0 || (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3))){//MOVER IZQUIERDA
                    Mapa.map[Pinky.w][Pinky.z]=ant;
                    ant=Mapa.map[Pinky.w][Pinky.z-1];
                    Mapa.map[Pinky.w][Pinky.z-1]=6;
                    Pinky.z--;   
                    arriba=false;
                    abajo=false;
                    izquierda=false;
                    derecha=true;     
              //      System.out.println("Izquierda");
                }
                else
                            if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]==7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w][Pinky.z+1];
                                Mapa.map[Pinky.w][Pinky.z+1]=6;
                                Pinky.z+=1;  
                                arriba=false;
                                abajo=false;
                                izquierda=true;
                                derecha=false;
                  //              System.out.println("Derecha");
                            }
                else
                    if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]==7 || (Mapa.map[Pinky.w+1][Pinky.z]==3))){//MOVER ABAJO
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w+1][Pinky.z];
                        Mapa.map[Pinky.w+1][Pinky.z]=6;
                        Pinky.w++;   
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
                if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]== 7) || (Mapa.map[Pinky.w+1][Pinky.z]==3)){//MOVER ABAJO
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w+1][Pinky.z];
                        Mapa.map[Pinky.w+1][Pinky.z]=6;
                        Pinky.w++;   
                        arriba=true;
                        abajo=false;
                        izquierda=false;
                        derecha=false;
                  //      System.out.println("Abajo");
                    }
                else
                    if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]== 7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w][Pinky.z+1];
                        Mapa.map[Pinky.w][Pinky.z+1]=6;
                        Pinky.z+=1;  
                        arriba=false;
                        abajo=false;
                        izquierda=true;
                        derecha=false;
                    //    System.out.println("Derecha");
                    }
                    else
                       if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0)|| (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3)){//MOVER IZQUIERDA
                            Mapa.map[Pinky.w][Pinky.z]=ant; 
                            ant=Mapa.map[Pinky.w][Pinky.z-1];
                            Mapa.map[Pinky.w][Pinky.z-1]=6;
                            Pinky.z--;   
                            arriba=false;
                            abajo=false;
                            izquierda=false;
                            derecha=true;     
                      //      System.out.println("Izquierda");
                        }
                        else
                            if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w-1][Pinky.z];
                                Mapa.map[Pinky.w-1][Pinky.z]=6;
                                Pinky.w--;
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
                if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]==7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                            Mapa.map[Pinky.w][Pinky.z]=ant;
                            ant=Mapa.map[Pinky.w][Pinky.z+1];
                            Mapa.map[Pinky.w][Pinky.z+1]=6;
                            Pinky.z+=1;  
                            arriba=false;
                            abajo=false;
                            izquierda=true;
                            derecha=false;
                    //        System.out.println("Derecha");
                        }
                        else
                if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
                    Mapa.map[Pinky.w][Pinky.z]=ant;
                    ant=Mapa.map[Pinky.w-1][Pinky.z];
                    Mapa.map[Pinky.w-1][Pinky.z]=6;
                    Pinky.w--;
                    abajo=true;   
                    arriba=false;
                    izquierda=false;
                    derecha=false;
                  //  System.out.println("Arriba");
                    }
                    else
                        
                        if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0) || (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3)){//MOVER IZQUIERDA
                            Mapa.map[Pinky.w][Pinky.z]=ant;
                            ant=Mapa.map[Pinky.w][Pinky.z-1];
                            Mapa.map[Pinky.w][Pinky.z-1]=6;
                            Pinky.z--;   
                            arriba=false;
                            abajo=false;
                            izquierda=false;
                            derecha=true;     
                      //      System.out.println("Izquierda");
                        }
                        else
                            if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]==7) || (Mapa.map[Pinky.w+1][Pinky.z]==3)){//MOVER ABAJO
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w+1][Pinky.z];
                                Mapa.map[Pinky.w+1][Pinky.z]=6;
                                Pinky.w++;   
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
                    if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0) || (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w][Pinky.z-1];
                        Mapa.map[Pinky.w][Pinky.z-1]=6;
                        Pinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
                    else
                        if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]==7) || (Mapa.map[Pinky.w+1][Pinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Pinky.w][Pinky.z]=ant;
                            ant=Mapa.map[Pinky.w+1][Pinky.z];
                            Mapa.map[Pinky.w+1][Pinky.z]=6;
                            Pinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }   
                        else
                            if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w-1][Pinky.z];
                                Mapa.map[Pinky.w-1][Pinky.z]=6;
                                Pinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                            else
                                if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]==7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Pinky.w][Pinky.z]=ant;
                                    ant=Mapa.map[Pinky.w][Pinky.z+1];
                                    Mapa.map[Pinky.w][Pinky.z+1]=6;
                                    Pinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                                    
                } 
        else
                    if((Pacman.w==w && Pacman.z>z)){ //IGUAL FILA Y A LA DERECHA
                         if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0) || (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w][Pinky.z-1];
                        Mapa.map[Pinky.w][Pinky.z-1]=6;
                        Pinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
                         else
                              if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]==7) || (Mapa.map[Pinky.w+1][Pinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Pinky.w][Pinky.z]=ant;
                            ant=Mapa.map[Pinky.w+1][Pinky.z];
                            Mapa.map[Pinky.w+1][Pinky.z]=6;
                            Pinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }   
                        else
                            if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w-1][Pinky.z];
                                Mapa.map[Pinky.w-1][Pinky.z]=6;
                                Pinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                            else
                                if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]==7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Pinky.w][Pinky.z]=ant;
                                    ant=Mapa.map[Pinky.w][Pinky.z+1];
                                    Mapa.map[Pinky.w][Pinky.z+1]=6;
                                    Pinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                   
                    
                    }
        else
                    if((Pacman.w==w && Pacman.z<z)){ //IGUAL FILA Y A LA IZQUIERDA
                    if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]==7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Pinky.w][Pinky.z]=ant;
                                    ant=Mapa.map[Pinky.w][Pinky.z+1];
                                    Mapa.map[Pinky.w][Pinky.z+1]=6;
                                    Pinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
                         if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w-1][Pinky.z];
                                Mapa.map[Pinky.w-1][Pinky.z]=6;
                                Pinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                    else
                             if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]==7) || (Mapa.map[Pinky.w+1][Pinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Pinky.w][Pinky.z]=ant;
                            ant=Mapa.map[Pinky.w+1][Pinky.z];
                            Mapa.map[Pinky.w+1][Pinky.z]=6;
                            Pinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }
                    else
                         if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0) || (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w][Pinky.z-1];
                        Mapa.map[Pinky.w][Pinky.z-1]=6;
                        Pinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
                    }
        else
            if((Pacman.w>w && Pacman.z==z)){ //IGUAL COLUMNA Y ABAJO
              if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w-1][Pinky.z];
                                Mapa.map[Pinky.w-1][Pinky.z]=6;
                                Pinky.w--;
                                abajo=true;   
                                arriba=false;
                                izquierda=false;
                                derecha=false;
                          //      System.out.println("Arriba");
                            }
                    else
                  if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]==7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Pinky.w][Pinky.z]=ant;
                                    ant=Mapa.map[Pinky.w][Pinky.z+1];
                                    Mapa.map[Pinky.w][Pinky.z+1]=6;
                                    Pinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
                       if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0) || (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w][Pinky.z-1];
                        Mapa.map[Pinky.w][Pinky.z-1]=6;
                        Pinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
              else
                            if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]==7) || (Mapa.map[Pinky.w+1][Pinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Pinky.w][Pinky.z]=ant;
                            ant=Mapa.map[Pinky.w+1][Pinky.z];
                            Mapa.map[Pinky.w+1][Pinky.z]=6;
                            Pinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                        //    System.out.println("Abajo");
                        }
                  
            }
        else
            if((Pacman.w<w && Pacman.z==z)){ //IGUAL COLUMNA Y ARRIBA
                if((abajo==false) && (Mapa.map[Pinky.w+1][Pinky.z]==0) || (Mapa.map[Pinky.w+1][Pinky.z]==7) || (Mapa.map[Pinky.w+1][Pinky.z]==3)){//MOVER ABAJO
                            Mapa.map[Pinky.w][Pinky.z]=ant;
                            ant=Mapa.map[Pinky.w+1][Pinky.z];
                            Mapa.map[Pinky.w+1][Pinky.z]=6;
                            Pinky.w++;   
                            arriba=true;
                            abajo=false;
                            izquierda=false;
                            derecha=false;
                }
                else
                    if((izquierda==false) && (Mapa.map[Pinky.w][Pinky.z-1]==0) || (Mapa.map[Pinky.w][Pinky.z-1]==7) || (Mapa.map[Pinky.w][Pinky.z-1]==3)){//MOVER IZQUIERDA
                        Mapa.map[Pinky.w][Pinky.z]=ant;
                        ant=Mapa.map[Pinky.w][Pinky.z-1];
                        Mapa.map[Pinky.w][Pinky.z-1]=6;
                        Pinky.z--;   
                        arriba=false;
                        abajo=false;
                        izquierda=false;
                        derecha=true;     
                      //  System.out.println("Izquierda");
                    }
              else
                        if((derecha==false) && (Mapa.map[Pinky.w][Pinky.z+1]==0) || (Mapa.map[Pinky.w][Pinky.z+1]==7) || (Mapa.map[Pinky.w][Pinky.z+1]==3)){//MOVER DERECHA
                                    Mapa.map[Pinky.w][Pinky.z]=ant;
                                    ant=Mapa.map[Pinky.w][Pinky.z+1];
                                    Mapa.map[Pinky.w][Pinky.z+1]=6;
                                    Pinky.z+=1;  
                                    arriba=false;
                                    abajo=false;
                                    izquierda=true;
                                    derecha=false;
                            //        System.out.println("Derecha");
                                }
                    else
              if((arriba==false) && (Mapa.map[Pinky.w-1][Pinky.z]==0) || (Mapa.map[Pinky.w-1][Pinky.z]==7) || (Mapa.map[Pinky.w-1][Pinky.z]==3)){//MOVER ARRIBA
                                Mapa.map[Pinky.w][Pinky.z]=ant;
                                ant=Mapa.map[Pinky.w-1][Pinky.z];
                                Mapa.map[Pinky.w-1][Pinky.z]=6;
                                Pinky.w--;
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
    
    
}//FIN DE CLASE PINKY

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Grafica;

import Logica.Mapa;
import java.io.FileNotFoundException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import Logica.*;
import Prueba.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

/**
 *
 * @author Alexis
 */
public class VPrueba extends javax.swing.JFrame {
    private  Mapa LaberintoVirtual = new Mapa();
    private JLabel[][] LaberintoGrafico = new JLabel[33][57];
    public Pacman pac = new Pacman();
    public Blinky b = new Blinky();
    public Pinky p = new Pinky();
    public Inky yy = new Inky();
    public Clyde c = new Clyde();
   /* public GeneradorEntorno() throws FileNotFoundException
    {
        this.LaberintoVirtual = new Mapa();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600,600);
        setVisible(true);
        //Genera el laberinto grafico a partir del Laberinto virtual
        
        GenerarLaberintoGrafico();
    */
    
    private void GenerarLaberintoGrafico()
    {
                        //System.out.println(pac.isPuedes_comer());
        for(int j = 0; j <32/*LaberintoVirtual.DevolverCantidadFilasLaberinto()*/; j++)
        {
            for(int i = 0; i < 56/*LaberintoVirtual.DevolverCantidadColumnasLaberinto()*/; i++)
            {
                LaberintoGrafico[j][i] = new JLabel();
                add(LaberintoGrafico[j][i]);
                if(pac.isPuedes_comer()==false){    
            	LaberintoGrafico[j][i].setIcon(new ImageIcon("C:\\Users\\Alexis\\Documents\\NetBeansProjects\\Pacman_AUFAO\\src\\imagenes\\"+  
                        Integer.toString(LaberintoVirtual.DeolverCodigoImagenMatriz(j, i)) + ".gif"));
                }
                else{
                    if((j==Blinky.w) && (i==Blinky.z))
                        LaberintoGrafico[j][i].setIcon(new ImageIcon("C:\\Users\\Alexis\\Documents\\NetBeansProjects\\Pacman_AUFAO\\src\\imagenes\\"+"9.gif"));
                    else
                        if((j==Pinky.w) && (i==Pinky.z))
                            LaberintoGrafico[j][i].setIcon(new ImageIcon("C:\\Users\\Alexis\\Documents\\NetBeansProjects\\Pacman_AUFAO\\src\\imagenes\\"+"9.gif"));
                        else
                            if((j==Clyde.w) && (i==Clyde.z))
                                LaberintoGrafico[j][i].setIcon(new ImageIcon("C:\\Users\\Alexis\\Documents\\NetBeansProjects\\Pacman_AUFAO\\src\\imagenes\\"+"9.gif"));
                            else
                                if((j==Inky.w) && (i==Inky.z))
                                    LaberintoGrafico[j][i].setIcon(new ImageIcon("C:\\Users\\Alexis\\Documents\\NetBeansProjects\\Pacman_AUFAO\\src\\imagenes\\"+"9.gif"));
                                else{
                                    LaberintoGrafico[j][i].setIcon(new ImageIcon("C:\\Users\\Alexis\\Documents\\NetBeansProjects\\Pacman_AUFAO\\src\\imagenes\\"+  
                                    Integer.toString(LaberintoVirtual.DeolverCodigoImagenMatriz(j, i)) + ".gif"));
                                }
                    
                    
                }
                    
            }
        }
        
                for(int j = 0; j <32 /*LaberintoVirtual.DevolverCantidadFilasLaberinto()*/; j++)
        {
            for(int i = 0; i <56 /*LaberintoVirtual.DevolverCantidadColumnasLaberinto()*/; i++)
            {
            	LaberintoGrafico[j][i].setBounds(i*LaberintoVirtual.DevolverLargoImagenes(), j*LaberintoVirtual.DevolverAlturaImagenes(), LaberintoVirtual.DevolverLargoImagenes(), LaberintoVirtual.DevolverAlturaImagenes());
                LaberintoGrafico[j][i].validate();
                // LaberintoGrafico[j][i].repaint();

            }
        }
        
    }
    /**
     * Creates new form VPrueba
     */
    public VPrueba() throws FileNotFoundException, InterruptedException {
        initComponents();
        this.LaberintoVirtual.map = Mapa.map;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600,600);
        setVisible(true);
        b.setPosicionI(Blinky.w, Blinky.z);
        yy.setPosicionI(Inky.w, Inky.z);
        c.setPosicionI(Clyde.w, Clyde.z);
        p.setPosicionI(Pinky.w, Pinky.z);
        pac.setPosicionI(Pacman.w, Pacman.z);
        //Genera el laberinto grafico a partir del Laberinto virtual
        GenerarLaberintoGrafico();
        Thread.sleep(2000);
        
        Thread principal = new Thread(new Runnable(){
                public void run(){
                    try{
                        while(true){
                        Thread.sleep(1000);
                        b.mover();


                        for (int j=0;j<32;j++){ // BORRAR TODO
                        for (int i=0;i<56;i++)
                        remove(LaberintoGrafico[j][i]);
                        }
                        repaint();
                        GenerarLaberintoGrafico();
                        repaint();
                        }
                        
                    }catch(Exception ex){
                    ex.printStackTrace();
                    }
                }
            });
            principal.start();

            
    }



    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                formKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_formKeyPressed
        // TODO add your handling code here:
        int i;
        int j;
        if (evt.getKeyCode()==38){//MOVIMIENTO HACIA ARRIBA
            if(Pacman.w==0&&Pacman.z==29){
                if(Mapa.map[31][29]==0){
                    Pacman.puntuacion+=50;
                    LaberintoVirtual.setCantPacDots(LaberintoVirtual.getCantPacDots()-1);
                }
                Mapa.map[31][29]=3;
                Mapa.map[Pacman.w][Pacman.z]=7;
                Pacman.w=31;
                Pacman.z=29;
            }
            else
                if(Pacman.w==0&&Pacman.z==28){
                    if(Mapa.map[31][28]==0){
                        Pacman.puntuacion+=50;
                        LaberintoVirtual.setCantPacDots(LaberintoVirtual.getCantPacDots()-1);
                    }
                    Mapa.map[31][28]=3;
                    Mapa.map[Pacman.w][Pacman.z]=7;
                    Pacman.w=31;
                    Pacman.z=28;
                }
                else
                    if(Mapa.map[Pacman.w-1][Pacman.z]!=1){
                        if(Mapa.map[Pacman.w-1][Pacman.z]==0){
                            Pacman.puntuacion+=50;
                            LaberintoVirtual.setCantPacDots(LaberintoVirtual.getCantPacDots()-1);
                        }
                        if(Mapa.map[Pacman.w-1][Pacman.z]==2){
                            LaberintoVirtual.setCantPowerPellets(LaberintoVirtual.getCantPowerPellets()-1);
                            //System.out.println("wioo");
                            pac.setPuedes_comer(true);
                            pac.setContador(15);
                        }
                        Mapa.map[Pacman.w-1][Pacman.z]=3;
                        Mapa.map[Pacman.w][Pacman.z]=7;
                        Pacman.w--;
                    }
        }
        if (evt.getKeyCode()==40){//MOVIMIENTO HACIA ABAJO
            if(Pacman.w==31&&Pacman.z==29){
                if(Mapa.map[0][29]==0){
                    Pacman.puntuacion+=50;
                    LaberintoVirtual.setCantPacDots(LaberintoVirtual.getCantPacDots()-1);
                }
                Mapa.map[0][29]=3;
                Mapa.map[Pacman.w][Pacman.z]=7;
                Pacman.w=0;
                Pacman.z=29;
            }
            else
                if(Pacman.w==31&&Pacman.z==28){
                    if(Mapa.map[0][28]==0){
                        Pacman.puntuacion+=50;
                        LaberintoVirtual.setCantPacDots(LaberintoVirtual.getCantPacDots()-1);
                    }
                    Mapa.map[0][28]=3;
                    Mapa.map[Pacman.w][Pacman.z]=7;
                    Pacman.w=0;
                    Pacman.z=28;
                }
                else
                    if(Mapa.map[Pacman.w+1][Pacman.z]!=1){
                        if(Mapa.map[Pacman.w+1][Pacman.z]==0){
                            Pacman.puntuacion+=50;
                            LaberintoVirtual.setCantPacDots(LaberintoVirtual.getCantPacDots()-1);
                        }
                        if(Mapa.map[Pacman.w+1][Pacman.z]==2){
                            LaberintoVirtual.setCantPowerPellets(LaberintoVirtual.getCantPowerPellets()-1);
                            //System.out.println("wioo");
                            pac.setContador(15);
                        pac.setPuedes_comer(true);
                        }
                        Mapa.map[Pacman.w+1][Pacman.z]=3;
                        Mapa.map[Pacman.w][Pacman.z]=7;
                        Pacman.w++;
                    }
        }
        if (evt.getKeyCode()==37){//MOVIMIENTO HACIA IZQUIERDA
            if(Pacman.w==16&&Pacman.z==0){
                if(Mapa.map[16][55]==0){
                    Pacman.puntuacion+=50;
                    LaberintoVirtual.setCantPacDots(LaberintoVirtual.getCantPacDots()-1);
                }
                Mapa.map[16][55]=3;
                Mapa.map[Pacman.w][Pacman.z]=7;
                Pacman.w=16;
                Pacman.z=55;
            }
            else
                if(Mapa.map[Pacman.w][Pacman.z-1]!=1){
                    if(Mapa.map[Pacman.w][Pacman.z-1]==0){
                        Pacman.puntuacion+=50;
                        LaberintoVirtual.setCantPacDots(LaberintoVirtual.getCantPacDots()-1);
                    }
                    if(Mapa.map[Pacman.w][Pacman.z-1]==2){
                            LaberintoVirtual.setCantPowerPellets(LaberintoVirtual.getCantPowerPellets()-1);
                            //System.out.println("wioo");
                            pac.setPuedes_comer(true);
                            pac.setContador(15);
                        }
                    Mapa.map[Pacman.w][Pacman.z-1]=3;
                    Mapa.map[Pacman.w][Pacman.z]=7;
                    Pacman.z--;
                }
            
        }
        if (evt.getKeyCode()==39){//MOVIMIENTO HACIA DERECHA
            if(Pacman.w==16&&Pacman.z==55){
                if(Mapa.map[16][0]==0){
                    Pacman.puntuacion+=50;
                    LaberintoVirtual.setCantPacDots(LaberintoVirtual.getCantPacDots()-1);
                }
                Mapa.map[16][0]=3;
                Mapa.map[Pacman.w][Pacman.z]=7;
                Pacman.w=16;
                Pacman.z=0;
            }
            else
                if(Mapa.map[Pacman.w][Pacman.z+1]!=1){
                    if(Mapa.map[Pacman.w][Pacman.z+1]==0){
                        Pacman.puntuacion+=50;
                        LaberintoVirtual.setCantPacDots(LaberintoVirtual.getCantPacDots()-1);
                    }
                    if(Mapa.map[Pacman.w][Pacman.z+1]==2){
                            LaberintoVirtual.setCantPowerPellets(LaberintoVirtual.getCantPowerPellets()-1);
                            //System.out.println("wioo");
                            pac.setPuedes_comer(true);
                            pac.setContador(15);
                        }
                    Mapa.map[Pacman.w][Pacman.z+1]=3;
                    Mapa.map[Pacman.w][Pacman.z]=7;
                    Pacman.z++;
                }
        }
        
        if(pac.isPuedes_comer()==true){
            pac.comer(b);
            pac.comer(p);
            pac.comer(yy);
            pac.comer(c);
            pac.setContador(pac.getContador()-1);
            if(pac.getContador()==0){
                pac.setPuedes_comer(false);
        
            }
          //  System.out.println("wioo");
        }
        else{
          //  b.mover();
            yy.mover();
            c.mover();
            p.mover();
        }
            
        if ((LaberintoVirtual.getCantPacDots()==0) && LaberintoVirtual.getCantPowerPellets()==0){
            try {
                Thread.sleep(5000);
            } catch (InterruptedException ex) {
                Logger.getLogger(VPrueba.class.getName()).log(Level.SEVERE, null, ex);
            }
            this.setVisible(false);
            new Inicio().setVisible(true);
        }
            
        if(pac.getVida()==0){
            try {
                Thread.sleep(5000);
            } catch (InterruptedException ex) {
                Logger.getLogger(VPrueba.class.getName()).log(Level.SEVERE, null, ex);
            }
            this.setVisible(false);
            new Inicio().setVisible(true);
        }
         
        
        for ( j=0;j<32;j++){ // BORRAR TODO
            for ( i=0;i<56;i++)
                remove(LaberintoGrafico[j][i]);
            }
        repaint();//REPINTA TODO

        GenerarLaberintoGrafico();
        repaint();//REPINTA TODO
    }//GEN-LAST:event_formKeyPressed

    
    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VPrueba.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VPrueba.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VPrueba.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VPrueba.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {

                        new VPrueba().setVisible(true);

                } catch (FileNotFoundException ex) {
                    Logger.getLogger(VPrueba.class.getName()).log(Level.SEVERE, null, ex);
                } catch (InterruptedException ex) {
                    Logger.getLogger(VPrueba.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

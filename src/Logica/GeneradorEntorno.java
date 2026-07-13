/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Logica;

import java.io.FileNotFoundException;
import javax.swing.*;

/**
 *
 * @author Alexis
 */
public class GeneradorEntorno extends JFrame {
    
    private Mapa LaberintoVirtual;
    private JLabel[][] LaberintoGrafico = new JLabel[33][57];
    
    
    public GeneradorEntorno() throws FileNotFoundException
    {
        this.LaberintoVirtual = new Mapa();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600,600);
        setVisible(true);
        //Genera el laberinto grafico a partir del Laberinto virtual
        
        GenerarLaberintoGrafico();
    }
    
    private void GenerarLaberintoGrafico()
    {
        for(int j = 0; j <32/*LaberintoVirtual.DevolverCantidadFilasLaberinto()*/; j++)
        {
            for(int i = 0; i < 56/*LaberintoVirtual.DevolverCantidadColumnasLaberinto()*/; i++)
            {
                
                LaberintoGrafico[j][i] = new JLabel();
                add(LaberintoGrafico[j][i]);
            	
                LaberintoGrafico[j][i].setIcon(new ImageIcon("/home/meganiu/NetBeansProjects/Pacman_AUFAO/src/Imagenes/"+  
                        Integer.toString(LaberintoVirtual.DeolverCodigoImagenMatriz(j, i)) + ".gif"));
            }
        }
        for(int j = 0; j <32 /*LaberintoVirtual.DevolverCantidadFilasLaberinto()*/; j++)
        {
            for(int i = 0; i <56 /*LaberintoVirtual.DevolverCantidadColumnasLaberinto()*/; i++)
            {
            	LaberintoGrafico[j][i].setBounds(i*LaberintoVirtual.DevolverLargoImagenes(), j*LaberintoVirtual.DevolverAlturaImagenes(), LaberintoVirtual.DevolverLargoImagenes(), LaberintoVirtual.DevolverAlturaImagenes());
                LaberintoGrafico[j][i].validate();
            }
        }
    }
}

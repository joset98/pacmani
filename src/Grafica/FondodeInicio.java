
package Grafica;

import java.net.URL;
import javax.swing.ImageIcon;

public class FondodeInicio extends javax.swing.JPanel {
    private String rutaImagen;
    //private URL urlImagen;
    private ImageIcon fondo;
    private int x;
    private int y;

    public FondodeInicio() {
        initComponents();
    }
    
    public FondodeInicio (String rutaImagen) {  //CONSTRUCTOR QUE RECIBE LA RUTA DE LA IMAGEN
        this.rutaImagen = rutaImagen;
        fondo = new ImageIcon(getClass().getResource(rutaImagen));
        this.x = fondo.getIconWidth();
        this.y = fondo.getIconHeight();
        this.setSize(x, y);    
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();

        setMinimumSize(new java.awt.Dimension(1020, 720));
        setPreferredSize(new java.awt.Dimension(1020, 720));
        setRequestFocusEnabled(false);
        setVerifyInputWhenFocusTarget(false);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Titulo.png"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1)
        );
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}

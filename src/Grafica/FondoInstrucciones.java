
package Grafica;
import javax.swing.ImageIcon;

public class FondoInstrucciones extends javax.swing.JPanel {

    private String rutaImagen;
    //private URL urlImagen;
    private ImageIcon fondo;
    private int x;
    private int y;
        
    public FondoInstrucciones() {
        initComponents();
    }
    
    public FondoInstrucciones (String rutaImagen) {  //CONSTRUCTOR QUE RECIBE LA RUTA DE LA IMAGEN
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

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Intrucciones.png"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}

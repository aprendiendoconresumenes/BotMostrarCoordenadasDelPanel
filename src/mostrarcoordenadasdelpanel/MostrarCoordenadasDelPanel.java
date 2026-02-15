package mostrarcoordenadasdelpanel;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MostrarCoordenadasDelPanel extends JFrame{

    private JLabel coordenadas;
    private JLabel tamaño;
    private JPanel panel;

    public MostrarCoordenadasDelPanel() {
        ventanaDelPrograma ();
    }

    
    public void ventanaDelPrograma (){
        setTitle("Mostrar coordenadas Panel");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);
        setLocationRelativeTo(null);

        // Crear el JLabel para mostrar las coordenadas
        coordenadas = new JLabel();
        coordenadas.setHorizontalAlignment(JLabel.CENTER);
        panel = new JPanel(new GridLayout(2, 1));
        panel.add(coordenadas);
        tamaño = new JLabel();
        tamaño.setHorizontalAlignment(JLabel.CENTER);
        panel.add(tamaño);
        add(panel);

        // Crear un Timer que ejecute un ActionListener cada segundo
        Timer timer = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Obtener las coordenadas del JFrame
                int x = getX();
                int y = getY();
                int tamañoAncho = getWidth();
                int tamañoAlto = getHeight();

                // Actualizar el texto del JLabel con las coordenadas y tamaño
                coordenadas.setText("X: " + x + ", Y: " + y);
                tamaño.setText(" Ancho: " + tamañoAncho + ", Alto: " + tamañoAlto);

            }
        });
        
        timer.start(); // Iniciar el Timer
    }
    
    
    public static void main(String[] args) {
        
        MostrarCoordenadasDelPanel ejecutar = new MostrarCoordenadasDelPanel();
        ejecutar.setVisible(true);
        
    }
    
}

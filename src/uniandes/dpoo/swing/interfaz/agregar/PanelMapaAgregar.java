package uniandes.dpoo.swing.interfaz.agregar;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

@SuppressWarnings("serial")
public class PanelMapaAgregar extends JPanel implements MouseListener
{
    /**
     * La etiqueta donde se muestra el mapa y donde se debe marcar la ubicación del nuevo restaurante
     */
    private JLabel labMapa;

    /**
     * La coordenada X del nuevo restaurante (en coordenadas del mapa)
     */
    private int x;

    /**
     * La coordenada Y del nuevo restaurante (en coordenadas del mapa)
     */
    private int y;

    public PanelMapaAgregar( )
    {
        // Usamos BorderLayout para que el JLabel ocupe todo el panel
        setLayout( new BorderLayout( ) );

        labMapa = new JLabel( new ImageIcon( "./imagenes/mapa.png" ) );
        labMapa.setBorder( new LineBorder( Color.DARK_GRAY ) );
        labMapa.addMouseListener( this );

        add( labMapa, BorderLayout.CENTER );

        // Valor inicial: sin punto marcado
        x = -1;
        y = -1;
    }

    /**
     * Retorna las coordenadas del restaurante
     * @return Arreglo [x, y] con las coordenadas
     */
    public int[] getCoordenadas( )
    {
        return new int[]{ x, y };
    }

    @Override
    public void paint( Graphics g )
    {
        super.paint( g );

        // Pinta un círculo rojo en la posición designada para el restaurante (si ya se hizo clic)
        if( x >= 0 && y >= 0 )
        {
            Graphics2D g2d = ( Graphics2D )g;
            g2d.setColor( Color.RED );
            g2d.fillOval( x - 3, y - 3, 7, 7 );
        }
    }

    @Override
    public void mouseClicked( MouseEvent e )
    {
        // Coordenadas relativas al JLabel. Como el JLabel ocupa todo el panel (BorderLayout.CENTER),
        // coinciden con el sistema de coordenadas del panel.
        this.x = e.getX( );
        this.y = e.getY( );
        repaint( );
    }

    @Override
    public void mousePressed( MouseEvent e )
    {
        // No se necesita
    }

    @Override
    public void mouseReleased( MouseEvent e )
    {
        // No se necesita
    }

    @Override
    public void mouseEntered( MouseEvent e )
    {
        // No se necesita
    }

    @Override
    public void mouseExited( MouseEvent e )
    {
        // No se necesita
    }

}

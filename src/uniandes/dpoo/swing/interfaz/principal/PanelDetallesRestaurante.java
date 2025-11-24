package uniandes.dpoo.swing.interfaz.principal;

import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelDetallesRestaurante extends JPanel
{
    /**
     * La etiqueta donde se muestra el nombre de un restaurante
     */
    private JLabel labNombre;

    /**
     * La etiqueta donde se muestra la calificación de un restaurante, usando imágenes de estrellas
     */
    private JLabel labCalificacion;

    /**
     * Un checkbox en el que se muestra si un restaurante fue visitado o no
     */
    private JCheckBox chkVisitado;

    public PanelDetallesRestaurante( )
    {
        // GridLayout (3x1) como en el enunciado
        setLayout( new GridLayout( 3, 1 ) );

        // Fila nombre
        JPanel pNombre = new JPanel( new FlowLayout( FlowLayout.LEFT ) );
        JLabel labTituloNombre = new JLabel( "Nombre: " );
        labNombre = new JLabel( " " );
        pNombre.add( labTituloNombre );
        pNombre.add( labNombre );

        // Fila calificación
        JPanel pCalificacion = new JPanel( new FlowLayout( FlowLayout.LEFT ) );
        JLabel labTituloCalificacion = new JLabel( "Calificación: " );
        labCalificacion = new JLabel( );
        pCalificacion.add( labTituloCalificacion );
        pCalificacion.add( labCalificacion );

        // Fila visitado
        JPanel pVisitado = new JPanel( new FlowLayout( FlowLayout.LEFT ) );
        JLabel labTituloVisitado = new JLabel( "Visitado: " );
        chkVisitado = new JCheckBox( );
        chkVisitado.setEnabled( false ); // Sólo se muestra, no se edita
        pVisitado.add( labTituloVisitado );
        pVisitado.add( chkVisitado );

        // Organiza los elementos en el panel
        add( pNombre );
        add( pCalificacion );
        add( pVisitado );
    }

    /**
     * Actualiza los datos mostrados del restaurante, indicando los valores por separado.
     * @param nombre
     * @param calificacion
     * @param visitado
     */
    private void actualizarRestaurante( String nombre, int calificacion, boolean visitado )
    {
        labNombre.setText( nombre );
        labCalificacion.setIcon( buscarIconoCalificacion( calificacion ) );
        chkVisitado.setSelected( visitado );
    }

    /**
     * Actualiza los datos que se muestran de un restaurante
     * @param r El restaurante que se debe mostrar
     */
    public void actualizarRestaurante( Restaurante r )
    {
        if( r != null )
        {
            this.actualizarRestaurante( r.getNombre( ), r.getCalificacion( ), r.isVisitado( ) );
        }
    }

    /**
     * Dada una calificación, retorna una imagen para utilizar en la etiqueta que muestra la calificación
     * @param calificacion La calificación del restaurante, que debe ser un numero entre 1 y 5.
     * @return Una imagen a la que corresponde la calificación
     */
    private ImageIcon buscarIconoCalificacion( int calificacion )
    {
        String imagen = "./imagenes/stars" + calificacion + ".png";
        return new ImageIcon( imagen );
    }
}

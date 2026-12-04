package interfazgrafica.componentes;

import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JLabel;
import javax.swing.border.EmptyBorder;

public class TarjetaOpcion extends Tarjeta {

	private String titulo;
	private String descripcion;

	public TarjetaOpcion(String titulo, String descripcion, Runnable accion) {
		super();
		this.titulo = titulo;
		this.descripcion = descripcion;
		JLabel etiqueta = new JLabel(this.titulo);
		etiqueta.putClientProperty("estilo", Boolean.TRUE);
		etiqueta.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
		etiqueta.setForeground(Colores.TEXTO);
		etiqueta.setBorder(new EmptyBorder(30, 2, 4, 0));
		add(etiqueta);
		if (this.descripcion != null && !this.descripcion.isEmpty()) {
			setToolTipText(this.descripcion);
		}
		setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				accion.run();
			}
		});
	}
}

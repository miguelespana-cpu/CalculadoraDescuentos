
package view;

import javax.swing.*;
import java.awt.*;
import service.DescuentoService;
import service.BaseDatosService;

public class VentanaPrincipal extends JFrame {

    private JTextField campoMonto;
    private JTextArea areaResultado;
    private JButton botonCalcular;

    private DescuentoService descuentoService;
    private BaseDatosService baseDatosService;

    public VentanaPrincipal() {

        descuentoService = new DescuentoService(
        total -> total > 10 ? total * 0.15 : 0
);
        baseDatosService = new BaseDatosService();

        setTitle("Calculadora de Descuentos");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel etiqueta = new JLabel("Ingrese el monto de la compra:");

        campoMonto = new JTextField();

        botonCalcular = new JButton("Calcular Descuento");

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setLineWrap(true);
        areaResultado.setWrapStyleWord(true);

        JPanel panelSuperior = new JPanel(new GridLayout(3, 1, 5, 5));

        panelSuperior.add(etiqueta);
        panelSuperior.add(campoMonto);
        panelSuperior.add(botonCalcular);

        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        add(panel);

        botonCalcular.addActionListener(e -> calcularDescuento());

        areaResultado.setText(
        "Bienvenido a la Calculadora de Descuentos.\n\n"
        + baseDatosService.probarConexion()
);
    }

    private void calcularDescuento() {

        try {

            double monto = Double.parseDouble(campoMonto.getText());

            if (monto < 0) {
                areaResultado.setText("Error: el monto no puede ser negativo.");
                return;
            }

            double descuento =
                    descuentoService.obtenerDescuento(monto);

            double totalFinal =
                    descuentoService.calcularTotalFinal(monto);

            areaResultado.setText(
                    "Monto de compra: $" + monto +
                    "\nDescuento aplicado: $" + descuento +
                    "\nTotal a pagar: $" + totalFinal
            );

            try {

    baseDatosService.guardarDescuento(
            monto,
            descuento,
            totalFinal
    );

} catch (java.sql.SQLException ex) {

    areaResultado.setText(
            "El calculo se realizo, pero no se pudo guardar: "
            + ex.getMessage()
    );

    return;
}

        } catch (NumberFormatException ex) {

            areaResultado.setText(
                    "Error: ingrese un monto numerico valido."
            );

        }
    }
}

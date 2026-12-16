
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Locale;

public class ConversorDivisas extends JFrame {

    // Tipos de cambio de ejemplo
    private static final double TIPO_USD = 18.00;
    private static final double TIPO_EUR = 20.00;

    // Componentes de la interfaz
    private JTextField txtMonto;
    private JComboBox<String> cmbDivisa;
    private JLabel lblResultado;
    private JButton btnConvertir;
    private JButton btnLimpiar;

    public ConversorDivisas() {

        // Configuración de la ventana
        setTitle(" <3 Conversor de Divisas <3");
        setSize(480, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Layout principal
        setLayout(new BorderLayout(10, 10));

        // Título superior
        JLabel lblTitulo = new JLabel(
            "CONVERSOR DE DIVISAS MXN",
            SwingConstants.CENTER
        );

        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));

        add(lblTitulo, BorderLayout.NORTH);

        // Panel central: 4 filas y 2 columnas
        JPanel panelCentral = new JPanel(
            new GridLayout(4, 2, 10, 10)
        );

        panelCentral.setBorder(
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        // Fila 1: Monto
        JLabel lblMonto = new JLabel("Monto en MXN:");

        txtMonto = new JTextField();

        panelCentral.add(lblMonto);
        panelCentral.add(txtMonto);

        // Fila 2: Divisa
        JLabel lblDivisa = new JLabel("Convertir a:");

        String[] divisas = {"USD", "EUR"};

        cmbDivisa = new JComboBox<>(divisas);

        panelCentral.add(lblDivisa);
        panelCentral.add(cmbDivisa);

        // Fila 3: Resultado
        JLabel lblTextoResultado = new JLabel("Resultado:");

        lblResultado = new JLabel("Pendiente");

        panelCentral.add(lblTextoResultado);
        panelCentral.add(lblResultado);

        // Fila 4: Botones
        btnConvertir = new JButton("Convertir");

        btnLimpiar = new JButton("Limpiar");

        panelCentral.add(btnConvertir);
        panelCentral.add(btnLimpiar);

        // Agregar panel a la ventana
        add(panelCentral, BorderLayout.CENTER);

        // Evento del botón Convertir
        btnConvertir.addActionListener(e -> convertir());

        // Evento del botón Limpiar
        btnLimpiar.addActionListener(e -> limpiar());

        // Evento del teclado en el campo de monto
        txtMonto.addKeyListener(new KeyListener() {

            @Override
            public void keyTyped(KeyEvent e) {

                char caracter = e.getKeyChar();

                // Permitir teclas de control, como borrar
                if (Character.isISOControl(caracter)) {
                    return;
                }

                // Permitir solamente números
                if (Character.isDigit(caracter)) {
                    return;
                }

                // Permitir un solo punto decimal
                if (caracter == '.' &&
                    !txtMonto.getText().contains(".")) {
                    return;
                }

                // Bloquear cualquier otro carácter
                e.consume();
            }

            @Override
            public void keyPressed(KeyEvent e) {

                // Convertir automáticamente al presionar Enter
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    convertir();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                // No necesitamos acciones adicionales aquí
            }
        });

        // Mostrar ventana
        setVisible(true);
    }

    // Método para realizar la conversión
    private void convertir() {

        try {

            // Obtener el monto ingresado
            String textoMonto = txtMonto.getText().trim();

            // Validar campo vacío
            if (textoMonto.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Por favor, ingresa un monto en MXN.",
                    "Campo vacío",
                    JOptionPane.WARNING_MESSAGE
                );

                txtMonto.requestFocus();
                return;
            }

            // Convertir texto a número
            double monto = Double.parseDouble(textoMonto);

            // Validar número negativo
            if (monto < 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "No se permiten cantidades negativas.",
                    "Monto inválido",
                    JOptionPane.WARNING_MESSAGE
                );

                txtMonto.requestFocus();
                return;
            }

            // Validar números no finitos
            if (!Double.isFinite(monto)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Ingresa una cantidad numérica válida.",
                    "Monto inválido",
                    JOptionPane.WARNING_MESSAGE
                );

                txtMonto.requestFocus();
                return;
            }

            // Obtener la divisa seleccionada
            String divisa = (String) cmbDivisa.getSelectedItem();

            double resultado;
            double tipoCambio;

            // Realizar la conversión
            if ("USD".equals(divisa)) {

                tipoCambio = TIPO_USD;
                resultado = monto / tipoCambio;

            } else {

                tipoCambio = TIPO_EUR;
                resultado = monto / tipoCambio;
            }

            // Mostrar el resultado
            lblResultado.setText(
                String.format(
                    Locale.US,
                    "%.2f %s",
                    resultado,
                    divisa
                )
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "El monto ingresado no es válido.",
                "Error de formato",
                JOptionPane.WARNING_MESSAGE
            );

            txtMonto.requestFocus();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                "Ocurrió un error al realizar la conversión.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Método para limpiar los campos
    private void limpiar() {

        txtMonto.setText("");

        cmbDivisa.setSelectedIndex(0);

        lblResultado.setText("Pendiente");

        txtMonto.requestFocus();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ConversorDivisas();
        });

    }
}


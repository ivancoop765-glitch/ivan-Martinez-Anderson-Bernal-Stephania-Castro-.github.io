import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().crearInterfaz());
    }

    private void crearInterfaz() {
        JFrame frame = new JFrame("GREENFOOT - Calculadora de Carbono");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 600);
        frame.setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField txtNombre = new JTextField();
        JTextField txtLuz = new JTextField();
        JTextField txtGas = new JTextField();
        JTextField txtAgua = new JTextField();
        JTextField txtAuto = new JTextField();
        JTextField txtCarne = new JTextField();
        JTextField txtAvion = new JTextField();

        panel.add(new JLabel("Nombre:")); panel.add(txtNombre);
        panel.add(new JLabel("Electricidad (kWh/mes):")); panel.add(txtLuz);
        panel.add(new JLabel("Gas (m3/mes):")); panel.add(txtGas);
        panel.add(new JLabel("Agua (m3/mes):")); panel.add(txtAgua);
        panel.add(new JLabel("Km en coche por semana:")); panel.add(txtAuto);
        panel.add(new JLabel("Carne (kg/semana):")); panel.add(txtCarne);
        panel.add(new JLabel("Vuelos por año:")); panel.add(txtAvion);

        JTextArea resultados = new JTextArea();
        resultados.setEditable(false);
        resultados.setLineWrap(true);
        resultados.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(resultados);

        JButton btnCalcular = new JButton("Calcular CO2");
        btnCalcular.addActionListener(e -> {
            try {
                double luz = Double.parseDouble(txtLuz.getText());
                double gas = Double.parseDouble(txtGas.getText());
                double agua = Double.parseDouble(txtAgua.getText());
                double auto = Double.parseDouble(txtAuto.getText());
                double carne = Double.parseDouble(txtCarne.getText());
                int avion = Integer.parseInt(txtAvion.getText());

                double emisionLuz = luz * 0.5 * 12;
                double emisionGas = gas * 2 * 12;
                double emisionAgua = agua * 0.3 * 12;
                double emisionAuto = (auto / 10) * 2.3 * 52;
                double emisionCarne = carne * 27 * 52;
                double emisionAvion = avion * 800 * 0.09;

                double total = emisionLuz + emisionGas + emisionAgua + emisionAuto + emisionCarne + emisionAvion;

                StringBuilder sb = new StringBuilder();
                sb.append("RESULTADOS PARA: ").append(txtNombre.getText()).append("\n\n");
                sb.append("Electricidad: ").append(String.format("%.1f", emisionLuz)).append(" kg CO2\n");
                sb.append("Gas: ").append(String.format("%.1f", emisionGas)).append(" kg CO2\n");
                sb.append("Agua: ").append(String.format("%.1f", emisionAgua)).append(" kg CO2\n");
                sb.append("Transporte: ").append(String.format("%.1f", emisionAuto)).append(" kg CO2\n");
                sb.append("Alimentación: ").append(String.format("%.1f", emisionCarne)).append(" kg CO2\n");
                sb.append("Viajes: ").append(String.format("%.1f", emisionAvion)).append(" kg CO2\n");
                sb.append("TOTAL ANUAL: ").append(String.format("%.1f", total)).append(" kg CO2\n\n");

                sb.append("RECOMENDACIONES:\n");
                if (emisionLuz > total * 0.2) sb.append("- Reducir consumo eléctrico.\n");
                if (emisionGas > total * 0.15) sb.append("- Optimizar uso de gas.\n");
                if (emisionAgua > total * 0.1) sb.append("- Ahorrar agua.\n");
                if (emisionAuto > total * 0.2) sb.append("- Mejorar hábitos de transporte.\n");
                if (emisionCarne > total * 0.15) sb.append("- Reducir consumo de carne.\n");
                if (emisionAvion > total * 0.1) sb.append("- Evitar vuelos innecesarios.\n");

                resultados.setText(sb.toString());

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Ingrese valores numéricos válidos.");
            }
        });

        frame.add(panel, BorderLayout.NORTH);
        frame.add(btnCalcular, BorderLayout.CENTER);
        frame.add(scroll, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
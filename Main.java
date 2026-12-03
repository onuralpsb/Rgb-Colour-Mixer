import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;

class ColourMixerFrame extends JFrame {

    JSlider red, green, blue;
    JLabel rValue, gValue, bValue, hexLabel;
    JPanel preview;
    JComboBox<String> presets;
    JTextField hexField;

    ColourMixerFrame() {
        setTitle("RGB Colour Mixer");
        setSize(700, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // SLIDERS
        red = makeSlider();
        green = makeSlider();
        blue = makeSlider();

        // Initial colour: Red
        red.setValue(255);

        rValue = new JLabel("255");
        gValue = new JLabel("0");
        bValue = new JLabel("0");

        JPanel left = new JPanel(new GridLayout(3, 1));
        left.add(makeRow("R", red, rValue));
        left.add(makeRow("G", green, gValue));
        left.add(makeRow("B", blue, bValue));
        add(left, BorderLayout.WEST);

        // PREVIEW
        preview = new JPanel();
        preview.setBackground(Color.RED);
        add(preview, BorderLayout.CENTER);

        // BOTTOM
        JPanel bottom = new JPanel();
        hexLabel = new JLabel();

        String[] colors = {
            "Red", "Green", "Blue",
            "Orange", "Purple", "White", "Black"
        };

        presets = new JComboBox<>(colors);
        hexField = new JTextField(8);

        bottom.add(hexLabel);
        bottom.add(new JLabel("Preset:"));
        bottom.add(presets);
        bottom.add(new JLabel("Hex code:"));
        bottom.add(hexField);
        add(bottom, BorderLayout.SOUTH);

        // One shared ChangeListener for all three sliders
        ChangeListener listener = e -> updateColour();

        red.addChangeListener(listener);
        green.addChangeListener(listener);
        blue.addChangeListener(listener);

        // PRESETS
        presets.addActionListener(e -> {
            String color = (String) presets.getSelectedItem();

            if (color.equals("Red")) {
                red.setValue(255);
                green.setValue(0);
                blue.setValue(0);
            } else if (color.equals("Green")) {
                red.setValue(0);
                green.setValue(255);
                blue.setValue(0);
            } else if (color.equals("Blue")) {
                red.setValue(0);
                green.setValue(0);
                blue.setValue(255);
            } else if (color.equals("Orange")) {
                red.setValue(255);
                green.setValue(128);
                blue.setValue(0);
            } else if (color.equals("Purple")) {
                red.setValue(128);
                green.setValue(0);
                blue.setValue(128);
            } else if (color.equals("White")) {
                red.setValue(255);
                green.setValue(255);
                blue.setValue(255);
            } else {
                red.setValue(0);
                green.setValue(0);
                blue.setValue(0);
            }
        });

        // HEX CODE: press Enter to apply
        hexField.addActionListener(e -> {
            try {
                String text = hexField.getText().trim();

                // Require the exact #RRGGBB format
                if (!text.matches("#[0-9A-Fa-f]{6}")) {
                    throw new NumberFormatException();
                }

                Color c = Color.decode(text);

                red.setValue(c.getRed());
                green.setValue(c.getGreen());
                blue.setValue(c.getBlue());

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Invalid hex code. Use #RRGGBB"
                );
            }
        });

        updateColour();
        setVisible(true);
    }

    // SLIDER
    JSlider makeSlider() {
        JSlider s = new JSlider(0, 255, 0);

        s.setMajorTickSpacing(64);
        s.setMinorTickSpacing(16);
        s.setPaintTicks(true);
        s.setPaintLabels(true);

        return s;
    }

    // ROW
    JPanel makeRow(String name, JSlider s, JLabel value) {
        JPanel p = new JPanel(new BorderLayout());

        p.add(new JLabel(name), BorderLayout.WEST);
        p.add(s, BorderLayout.CENTER);
        p.add(value, BorderLayout.EAST);

        return p;
    }

    // UPDATE COLOUR
    void updateColour() {
        int r = red.getValue();
        int g = green.getValue();
        int b = blue.getValue();

        rValue.setText("" + r);
        gValue.setText("" + g);
        bValue.setText("" + b);

        Color c = new Color(r, g, b);
        preview.setBackground(c);

        String hex = String.format("#%02X%02X%02X", r, g, b);
        hexLabel.setText("Hex: " + hex);
    }
}

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(ColourMixerFrame::new);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClassesAParte;

/**
 *
 * @author Guto
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class HoverImageLabel extends JLabel {
    private Image image;
    private float scale = 1.0f; // escala inicial
    private Timer timer;
    private boolean growing = false;

    public HoverImageLabel(ImageIcon icon) {
        this.image = icon.getImage();
        setPreferredSize(new Dimension(icon.getIconWidth(), icon.getIconHeight()));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                growing = true;
                startAnimation();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                growing = false;
                startAnimation();
            }
        });
    }

    private void startAnimation() {
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }

        timer = new Timer(20, e -> {
            if (growing && scale < 1.1f) {
                scale += 0.02f; // cresce suavemente
            } else if (!growing && scale > 1.0f) {
                scale -= 0.02f; // volta ao normal
            } else {
                ((Timer) e.getSource()).stop();
            }
            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image != null) {
            Graphics2D g2 = (Graphics2D) g.create();
            int width = (int) (image.getWidth(this) * scale);
            int height = (int) (image.getHeight(this) * scale);
            int x = (getWidth() - width) / 2;
            int y = (getHeight() - height) / 2;

            // Desenha a imagem escalada
            g2.drawImage(image, x, y, width, height, this);
            g2.dispose();
        }
    }
}


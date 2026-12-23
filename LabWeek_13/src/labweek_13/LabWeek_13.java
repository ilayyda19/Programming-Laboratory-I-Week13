package labweek_13;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class BallToClickedPoint extends JPanel {

    int ballX;
    int ballY;

    int targetX;
    int targetY;

    int speed = 5;

    boolean initialized = false;
    boolean clicked = false;

    Timer timer;

    public BallToClickedPoint() {

        setBackground(Color.WHITE);

        timer = new Timer(16, e -> {

            int dx = targetX - ballX;
            int dy = targetY - ballY;

            if (Math.abs(dx) > speed) {
                ballX += (dx > 0) ? speed : -speed;
            } else {
                ballX = targetX;
            }

            if (Math.abs(dy) > speed) {
                ballY += (dy > 0) ? speed : -speed;
            } else {
                ballY = targetY;
            }

            if (ballX == targetX && ballY == targetY) {
                timer.stop();
            }

            repaint();
        });

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                targetX = e.getX();
                targetY = e.getY();

                clicked = true;

                timer.start();

                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        if (!initialized) {

            ballX = getWidth() / 2;
            ballY = getHeight() / 2;

            targetX = ballX;
            targetY = ballY;

            initialized = true;
        }
        
        if (clicked) {

            g.setColor(Color.RED);
            g.fillOval(targetX - 5, targetY - 5, 10, 10);
        }

      
        g.setColor(Color.BLUE);
        g.fillOval(ballX - 10, ballY - 10, 20, 20);

       
    }
}

public class LabWeek_13 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Move a Ball to the Clicked Point");

        BallToClickedPoint panel = new BallToClickedPoint();

        frame.add(panel);

        frame.setSize(600, 450);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }
}
import javax.swing.*;
import java.awt.*;

class GamePanel extends JPanel {
    private Ball ball = new Ball(10);
    private Bar bar = new Bar(200,22);
    public GamePanel() {

        Timer timer = new Timer(16, e -> {
            ball.updateBallPos(getWidth(), getHeight());
            repaint();
        });

        timer.start();
    }



    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.fillOval(ball.getxPosition(),ball.getyPosition(), ball.getRadius()*2, ball.getRadius()*2);

        g.setColor(Color.BLACK);
        g.fillRect(bar.getxPosition(), bar.getyPosition(), bar.getWidth(), bar.getHeight());

    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

class GamePanel extends JPanel implements KeyListener {
    private Ball ball = new Ball(10);
    private Bar bar = new Bar(200,22);

    private boolean leftPressed = false;
    private boolean rightPressed = false;

    public GamePanel() {
        setFocusable(true);
        addKeyListener(this);
        Timer timer = new Timer(16, e -> {
            bar.checkBorderCollision(getWidth());
            if(leftPressed){
                bar.moveLeft();
            }
            if(rightPressed){
                bar.moveRight();
            }

            //ball.checkTileCollision();
            ball.checkBarCollision(bar);
            ball.checkBorderCollision(getWidth(), getHeight());
            ball.move();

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

    @Override
    public void keyPressed(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            leftPressed = true;
        }

        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            leftPressed = false;
        }

        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}

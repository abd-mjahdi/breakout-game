import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
class GamePanel extends JPanel implements KeyListener {
    private List<Tile> activeTiles = new ArrayList<>();
    private Ball ball = new Ball(10);
    private Bar bar = new Bar(200,22);

    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private Timer gameTimer;

    public GamePanel() {

        setFocusable(true);
        addKeyListener(this);
        initializeTiles();
        gameTimer = new Timer(8, e -> {
            bar.checkBorderCollision(getWidth());
            if(leftPressed){
                bar.moveLeft();
            }
            if(rightPressed){
                bar.moveRight();
            }

            ball.checkTileCollision(activeTiles);
            activeTiles.removeIf(Tile::isDestructed);
            ball.checkBarCollision(bar);
            ball.checkBorderCollision(getWidth(), getHeight());
            ball.move();

            if (ball.isGameOver(getHeight())) {
                gameTimer.stop();
                System.exit(0);
            }

            repaint();
        });

        gameTimer.start();
    }



    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.fillOval(ball.getxPosition(),ball.getyPosition(), ball.getRadius()*2, ball.getRadius()*2);

        g.setColor(Color.BLACK);
        g.fillRect(bar.getxPosition(), bar.getyPosition(), bar.getWidth(), bar.getHeight());

        drawTiles(g);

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

    private void initializeTiles() {
        int x = 0;
        int y = 0;
        for (int i = 0; i < 63; i++) {
            if (x >= 600) {
                x = 0;
                y += 31;
            }
            activeTiles.add(new Tile(1, 90, 30, x, y));
            x += 91;
        }
    }

    private void drawTiles(Graphics g) {
        g.setColor(Color.BLUE);
        for (Tile tile : activeTiles) {
            g.fillRect(tile.getxPosition(), tile.getyPosition(), tile.getWidth(), tile.getHeight());
        }
    }




}

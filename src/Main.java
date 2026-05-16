import javax.swing.JFrame;

public class Main {
    public static int width = 600;
    public static int height = 1000;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Breakout");
        frame.setSize(width , height);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(new GamePanel());
        frame.setVisible(true);
    }
}
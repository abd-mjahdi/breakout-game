public class Bar {
    private static int x_spawn_pos=200;
    private static int y_spawn_pos=900;
    private int width;
    private int height;
    private int xPosition;
    private int yPosition;

    public Bar(int width , int height){
        this.width = width;
        this.height = height;
        this.xPosition = x_spawn_pos;
        this.yPosition = y_spawn_pos;

    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getxPosition() {
        return xPosition;
    }

    public void setxPosition(int xPosition) {
        this.xPosition = xPosition;
    }

    public int getyPosition() {
        return yPosition;
    }

    public void setyPosition(int yPosition) {
        this.yPosition = yPosition;
    }
}

public class Bar {
    private static int x_spawn_pos=200;
    private static int y_spawn_pos=900;
    private static int xPaddle=20;
    private int width;
    private int height;
    private int xPosition;
    private int yPosition;
    private int vx;

    public Bar(int width , int height){
        this.width = width;
        this.height = height;
        this.xPosition = x_spawn_pos;
        this.yPosition = y_spawn_pos;
        this.vx = xPaddle;
    }

    public void checkBorderCollision(int panelWidth){
        if(xPosition<=0){
            xPosition=0;
        }
        if(xPosition>=panelWidth-width){
            xPosition=panelWidth-width;
        }
    }



    public void moveLeft(){
        xPosition-=xPaddle;
    }

    public void moveRight(){
        xPosition+=xPaddle;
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

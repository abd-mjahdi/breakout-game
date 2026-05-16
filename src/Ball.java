import java.util.List;

public class Ball {
    private static int x_spawn_pos=50;
    private static int y_spawn_pos=50;
    private static int initial_vx=10;
    private static int initial_vy=-10;
    //private static double velocityMultiplier=1;
    private int radius;
    private int xPosition;
    private int yPosition;
    private int vx;
    private int vy;

    public Ball(int radius){
        this.radius = radius;
        this.xPosition = x_spawn_pos;
        this.yPosition = y_spawn_pos;
        this.vx = initial_vx;
        this.vy = initial_vy;
    }

    public void move(){
        xPosition+=vx;
        yPosition+=vy;
    }

    public void invertVertical(){
        vy*=-1;
    }

    public void invertHorizontal(){
        vx*=-1;
    }

    public void checkTileCollision(List<Tile> activeComponents){}

    public void checkBorderCollision(int width, int height){
        if(xPosition<=0 || xPosition>=width-radius*2){
            invertHorizontal();
        }
        if(yPosition<=0 || yPosition>=height-radius*2){
            invertVertical();
        }

    }

    public void checkBarCollision(Bar bar){
        if (
                yPosition + radius * 2 >= bar.getyPosition() &&
                xPosition + radius * 2 >= bar.getxPosition() &&
                xPosition <= bar.getxPosition() + bar.getWidth()
        ) {
            invertVertical();
        }
    }

    public int getVy() {
        return vy;
    }

    public void setVy(int vy) {
        this.vy = vy;
    }

    public int getVx() {
        return vx;
    }

    public void setVx(int vx) {
        this.vx = vx;
    }

    public int getyPosition() {
        return yPosition;
    }

    public void setyPosition(int yPosition) {
        this.yPosition = yPosition;
    }

    public int getxPosition() {
        return xPosition;
    }

    public void setxPosition(int xPosition) {
        this.xPosition = xPosition;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }
}

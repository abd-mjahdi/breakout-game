import exceptions.TileAlreadyDestructed;

public class Tile {
    private int baseHardness;
    private int width;
    private int height;
    private int remainingHardness;
    private int xPosition;
    private int yPosition;
    private boolean isDestructed;
    public Tile(int baseHardness, int width, int height, int xPosition, int yPosition){
        this.baseHardness = baseHardness;
        this.width = width;
        this.height = height;
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.remainingHardness = baseHardness;
        this.isDestructed = false;
    }

    public void reduceHardness(){
        if(remainingHardness<=0){
            throw new TileAlreadyDestructed("tile is already destroyed");
        }
        remainingHardness--;
        if(remainingHardness==0){
            isDestructed=true;
        }
    }

    public int getBaseHardness() {
        return baseHardness;
    }

    public void setBaseHardness(int baseHardness) {
        this.baseHardness = baseHardness;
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

    public int getRemainingHardness() {
        return remainingHardness;
    }

    public void setRemainingHardness(int remainingHardness) {
        this.remainingHardness = remainingHardness;
    }

    public boolean isDestructed() {
        return isDestructed;
    }

    public void setDestructed(boolean destructed) {
        isDestructed = destructed;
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

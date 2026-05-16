import exceptions.TileAlreadyDestructed;

public class Tile {
    private int baseHardness;
    private int length;
    private int height;
    private int remainingHardness;
    private boolean isDestructed;
    public Tile(int baseHardness, int length, int height){
        this.baseHardness = baseHardness;
        this.length = length;
        this.height = height;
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


}

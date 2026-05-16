package exceptions;

public class TileAlreadyDestructed extends RuntimeException {
    public TileAlreadyDestructed(String message) {
        super(message);
    }
}

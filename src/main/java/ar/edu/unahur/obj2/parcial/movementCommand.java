package ar.edu.unahur.obj2.parcial;

public abstract class MovementCommand {
    protected Player player;
    
    public MovementCommand(Player player) {
        this.player = player;
    }

    public abstract move(){};
}

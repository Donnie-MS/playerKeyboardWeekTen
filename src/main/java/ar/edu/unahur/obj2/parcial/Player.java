package ar.edu.unahur.obj2.parcial;

public class Player {
    private Integer posX;
    private Integer posY;
    private Integer numberOfMoves = 0;
    public Player(Integer posX, Integer posY) {
        this.posX = posX;
        this.posY = posY;
    }

    public void moveForward() {
        this.posX++;
    }

    public void moveBackward() {
        this.posX--;
    }

    public void moveDown() {
        this.posY--;
    }

    public void moveUp() {
        this.posY++;
    }

    public Integer getNumberOfMoves() {
        return numberOfMoves;
    }
    public void setNumberOfMoves(Integer numberOfMoves) {
        this.numberOfMoves = numberOfMoves;
    }
    public Integer getPosX() {
        return posX;
    }
    public Integer getPosY() {
        return posY;
    }
}

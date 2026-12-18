public class Food {
    private int x;
    private int y;
    private int boardWidth;
    private int boardHeight;


    public Food(int boardWidth, int boardHeight) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        relocate();
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void relocate() {
        this.x = (int) (Math.random() * boardWidth);
        this.y = (int) (Math.random() * boardHeight);
    }

    public void draw() {
        PennDraw.setPenColor(PennDraw.RED);
        PennDraw.filledSquare(x + 0.5, y + 0.5, 0.5);
    }
}


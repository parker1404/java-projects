public class SnakeGame {
    public static void main(String[] args) {

        PennDraw.setCanvasSize(500, 500);
        PennDraw.setScale(0, 20);
        PennDraw.enableAnimation(5);

        int boardWidth = 20; 
        int boardHeight = 20;

        Board board = new Board(boardWidth, boardHeight); 
        while (true) {
            PennDraw.clear();
            board.playerInput();
            board.update();
            board.draw();
            PennDraw.advance();
        }
    }
}
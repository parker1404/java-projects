public class Board {
    private Snake snake;
    private Food food;
    private boolean gameOver = false;
    private int score = 0;
    private final int boardWidth = 20;  // Fixed board size
    private final int boardHeight = 20;

    public Board(int boardWidth, int boardHeight) {
        this.snake = new Snake(10, 10);
        this.food = new Food(boardWidth, boardHeight);
    }

    public void update() {
        if (gameOver) {
            return;
        }

        
        snake.update();

        
        if (snake.checkOutOfBounds(boardWidth, boardHeight) || snake.checkCollisionWithSelf()) {
            gameOver = true;
        }

        if (snake.checkCollisionWithFood(food)) {
            score++;
            food.relocate();
            snake.setGrow(true);
        }
    }

    public void draw() {

        
        snake.draw();
        food.draw();

        
        if (gameOver) {
            PennDraw.setPenColor(PennDraw.RED);
            PennDraw.text(10, 10, "Game Over! Final Score: " + score);
            PennDraw.text(10, 8, "Press 'R' to Restart");
        } else {
            PennDraw.setPenColor(PennDraw.BLACK);
            PennDraw.text(1, 19, "Score: " + score);
        }

        PennDraw.advance();
    }

    public void playerInput() {
        if (PennDraw.hasNextKeyTyped()) {
            char key = PennDraw.nextKeyTyped();

            
            if (gameOver && key == 'r') {
                reset();
            }

            
            if (!gameOver) {
                if (key == 'w') {
                    snake.changeDirection("UP");
                } else if (key == 's') {
                    snake.changeDirection("DOWN");
                } else if (key == 'd') {
                    snake.changeDirection("RIGHT");
                } else if (key == 'a') {
                    snake.changeDirection("LEFT");
                }
            }
        }
    }

    private void reset() {
        snake = new Snake(10, 10);
        food.relocate();
        score = 0;
        gameOver = false;
    }
}


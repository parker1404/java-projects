public class Snake {
    public class Node {
        public int x, y;
        public Node next;

        public Node(int x, int y, Node next) {
            this.x = x;
            this.y = y;
            this.next = next;
        }
    }

    private Node head;
    private String direction = "NONE";
    private boolean grow = false;

    public Snake(int x, int y) {
        head = new Node(x, y, null);
    }

    public void changeDirection(String newDirection) {
        
        if ((direction.equals("UP") && newDirection.equals("DOWN")) ||
            (direction.equals("DOWN") && newDirection.equals("UP")) ||
            (direction.equals("LEFT") && newDirection.equals("RIGHT")) ||
            (direction.equals("RIGHT") && newDirection.equals("LEFT"))) {
            return;
        }
        this.direction = newDirection;
    }

    public void update() {
        if (direction.equals("NONE")) {
            return; 
        }

        int newX = head.x;
        int newY = head.y;

        if (direction.equals("UP")) {
            newY += 1;
        } else if (direction.equals("DOWN")) {
            newY -= 1;
        } else if (direction.equals("RIGHT")) {
            newX += 1;
        } else if (direction.equals("LEFT")) {
            newX -= 1;
        }

        Node newHead = new Node(newX, newY, head);

        if (!grow) {
            removeTail();
        } else {
            grow = false;
        }

        head = newHead; 
    }

    public void draw() {
        PennDraw.setPenColor(119,154,117);
        PennDraw.filledSquare(head.x, head.y, 0.5);

        Node current = head.next;
        PennDraw.setPenColor(PennDraw.GREEN);
        while (current != null) {
            PennDraw.filledSquare(current.x, current.y, 0.5);
            current = current.next;
        }
    }

    public void setGrow(boolean grow) {
        this.grow = grow;
    }

    public boolean checkCollisionWithFood(Food food) {
        return head.x == food.getX() && head.y == food.getY();
    }

    public boolean checkCollisionWithSelf() {
        Node current = head.next;
        while (current != null) {
            if (current.x == head.x && current.y == head.y) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public Node getHead() {
        return head;
    }

    private void removeTail() {
        if (head.next == null) return; 
        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
    }

    public boolean checkOutOfBounds(int width, int height) {
        return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
    }
}

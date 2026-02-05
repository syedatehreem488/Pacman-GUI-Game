import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

// ===== Walker (Abstract Class) =====
abstract class Walker {
    protected int x, y;
    protected final char symbol;

    public Walker(int x, int y, char symbol) {
        this.x = x;
        this.y = y;
        this.symbol = symbol;
    }

    public abstract void move(char[][] maze);
    public int[] getPosition() { return new int[]{x, y}; }
    public char getSymbol() { return symbol; }
}

// ===== Pacman (Directed Walker) =====
class DirectedWalker extends Walker {
    private int dx = 0, dy = 0;

    public DirectedWalker(int x, int y, char symbol) {
        super(x, y, symbol);
    }

    public void setDirection(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    @Override
    public void move(char[][] maze) {
        int nx = x + dx, ny = y + dy;
        if (isWalkable(maze, nx, ny)) {
            x = nx; y = ny;
        }
    }

    private boolean isWalkable(char[][] maze, int nx, int ny) {
        return ny >= 0 && ny < maze.length && nx >= 0 && nx < maze[0].length && maze[ny][nx] != '#';
    }
}

 // ===== Ghosts (Random Walker) =====
 class RandomWalker extends Walker {
     private final Random rand = new Random();

     public RandomWalker(int x, int y, char symbol) {
         super(x, y, symbol);
     }

     @Override
     public void move(char[][] maze) {
         int move = rand.nextInt(4);
         int nx = x, ny = y;
         switch (move) {
             case 0: ny++; break;
             case 1: ny--; break;
             case 2: nx--; break;
             case 3: nx++; break;
         }
         if (isWalkable(maze, nx, ny)) {
             x = nx; y = ny;
         }
     }

     private boolean isWalkable(char[][] maze, int nx, int ny) {
         return ny >= 0 && ny < maze.length && nx >= 0 && nx < maze[0].length && maze[ny][nx] != '#';
     }
 }

// ===== World (Composition) ===== //
class World {
    char[][] maze;
    DirectedWalker pacman;
    RandomWalker[] ghosts;
    int score = 0, lives = 3;
    int foodCount = 176;  

    public World() {
        maze = new char[][]{
            "############################".toCharArray(),
            "#............##............#".toCharArray(),
            "#.####.#####.##.#####.####.#".toCharArray(),
            "#..##..................##..#".toCharArray(),
            "#.####.#####.##.#####.####.#".toCharArray(),
            "#..##....######....######..#".toCharArray(),
            "#............##...........##".toCharArray(),
            "##########.#.##...#####..###".toCharArray(),
            "#............#.............#".toCharArray(),
            "#.####.#.....##.#####....#.#".toCharArray(),
            "#..##....##.###....######..#".toCharArray(),
            "#.......#..................#".toCharArray(),
            "############################".toCharArray()
        };

         // Count initial food
         for (int y = 0; y < maze.length; y++) {
             for (int x = 0; x < maze[0].length; x++) {
                 if (maze[y][x] == '.')
                     foodCount++;
             }
         }

        pacman = new DirectedWalker(1, 1, 'P');
         ghosts = new RandomWalker[]{
             new RandomWalker(maze[0].length - 2, maze.length - 2, 'G'),
             new RandomWalker(maze[0].length - 9, maze.length - 2, 'H'),
             new RandomWalker(maze[0].length - 4, maze.length - 3, 'R'),
             new RandomWalker(maze[0].length - 7, maze.length - 5, 'I')
         };
    }

    public void updateGame() {
        pacman.move(maze);
        if (maze[pacman.y][pacman.x] == '.') {
            maze[pacman.y][pacman.x] = ' ';
            score += 10;
            foodCount--;   
        }
         for (RandomWalker g : ghosts) {
             g.move(maze);
             if (pacman.x == g.x && pacman.y == g.y) {
                 lives--;
                 resetPacman();
                 if (lives <= 0) break;
             }
         }
    }

    public boolean hasFoodRemaining() {
        return foodCount == 0;
    }

    public boolean isGameOver() { return lives <= 0; }


    private void resetPacman() {
        pacman.x = 1; pacman.y = 1;
    }
}


// ===== Game Panel (Swing GUI) ===== //
class GamePanel extends JPanel implements KeyListener, ActionListener {
    private final World world;
    private final Timer timer;
    private final int CELL_SIZE = 20;

    public GamePanel(World world) {
        this.world = world;
        setPreferredSize(new Dimension(world.maze[0].length * CELL_SIZE, world.maze.length * CELL_SIZE + 40 ));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(200, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        char[][] maze = world.maze;

        for (int y = 0; y < maze.length; y++) {
            for (int x = 0; x < maze[0].length; x++) {
                char cell = maze[y][x];
                if (cell == '#') {
                    g.setColor(Color.BLUE);
                    g.fillRect(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                } else if (cell == '.') {
                    g.setColor(Color.WHITE);
                    g.fillOval(x * CELL_SIZE + 10, y * CELL_SIZE + 10, 5, 5);
                }
            }
        }

        // Draw Pacman
        g.setColor(Color.YELLOW);
        g.fillOval(world.pacman.x * CELL_SIZE, world.pacman.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);

         // Draw Ghosts
         Color[] ghostColors = {Color.RED, Color.PINK, Color.CYAN, Color.ORANGE};
         for (int i = 0; i < world.ghosts.length; i++) {
             g.setColor(ghostColors[i % ghostColors.length]);
             g.fillOval(world.ghosts[i].x * CELL_SIZE, world.ghosts[i].y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
         }

        g.setColor(Color.WHITE);
        g.drawString("Score: " + world.score + "   Lives: " + world.lives + "  Food Remaing: " +world.foodCount, 10, maze.length * CELL_SIZE + 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        world.updateGame();

        if (world.isGameOver()) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "Game Over! Final Score: " + world.score);
            System.exit(0);
        } else if (world.hasFoodRemaining()) {  // WIN CONDITION
            timer.stop();
            JOptionPane.showMessageDialog(this, "You Win! Final Score: " + world.score);
            System.exit(0);
        }

        repaint();
    }

    @Override public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP: world.pacman.setDirection(0, -1); break;
            case KeyEvent.VK_DOWN: world.pacman.setDirection(0, 1); break;
            case KeyEvent.VK_LEFT: world.pacman.setDirection(-1, 0); break;
            case KeyEvent.VK_RIGHT: world.pacman.setDirection(1, 0); break;
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}

// ===== Main Game Frame ===== //
public class PacmanGUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("PacMan Swing Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new GamePanel(new World()));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

public class Game extends JFrame {
    private static Game game_instance;
    private static long last_time;
    private static Image star;      
    private static Image coin;      
    private static Image fail;    
    private static float object_left = 200;
    private static float object_top = -100;
    private static float object_speed = 200;
    private static int points = 0;
    
    
    private static final int COIN_WIDTH = 60;
    private static final int COIN_HEIGHT = 60;
    
    public static void main(String[] args) throws IOException {
        
        star = ImageIO.read(Game.class.getResourceAsStream("resources/orange.png"));
        coin = ImageIO.read(Game.class.getResourceAsStream("resources/coin.png"));
        fail = ImageIO.read(Game.class.getResourceAsStream("resources/gameover.png"));
        
        game_instance = new Game();
        game_instance.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        game_instance.setLocation(300, 100);
        game_instance.setSize(1000, 700);
        game_instance.setResizable(false);
        
        last_time = System.nanoTime();
        
        GameCanvas game_canvas = new GameCanvas();
        game_canvas.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int mouseX = e.getX();
                int mouseY = e.getY();
                
                
                float object_right = object_left + COIN_WIDTH;
                float object_bottom = object_top + COIN_HEIGHT;
                boolean is_hit = mouseX >= object_left && mouseX <= object_right && 
                                 mouseY >= object_top && mouseY <= object_bottom;
                
                if (is_hit) {
                    object_top = -100;
                    object_left = (int) (Math.random() * (game_canvas.getWidth() - COIN_WIDTH));
                    object_speed = object_speed + 10;
                    points++;
                    game_instance.setTitle("Милионов долларов: " + points);
                }
            }
        });
        
        game_instance.add(game_canvas);
        game_instance.setVisible(true);
    }
    
    private static void updateAndDraw(Graphics g) {
        long current_time = System.nanoTime();
        float delta_time = (current_time - last_time) * 0.000000001f;
        last_time = current_time;
        
        object_top = object_top + object_speed * delta_time;
        
        
        g.drawImage(star, 0, 0, game_instance.getWidth(), game_instance.getHeight(), null);
        
        
        g.drawImage(coin, (int) object_left, (int) object_top, COIN_WIDTH, COIN_HEIGHT, null);
        
        // Если объект упал за границу - показываем картинку промаха
        if (object_top > game_instance.getHeight()) {
            g.drawImage(fail, 250, 180, null);
        }
    }
    
    private static class GameCanvas extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            updateAndDraw(g);
            repaint();
        }
    }
}
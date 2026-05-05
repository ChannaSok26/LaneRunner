import javax.swing.*;
import java.awt.*;

public class GameView extends JPanel {
    private static final int PLAYER_WIDTH = 60;
    private static final int PLAYER_HEIGHT = 20;
    private static final int PLAYER_Y = 420;

    private final GameModel model;

    public GameView(GameModel model) {
        this.model = model;
        setPreferredSize(new Dimension(300, 500));
        setBackground(Color.BLACK);
        setFocusable(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        g.drawString("Score: " + model.getScore(), 10, 20);

        g.setColor(Color.RED);
        for (GameModel.Obstacle obstacle : model.getObstacles()) {
            int obstacleX = obstacle.lane * 100 + (100 - PLAYER_WIDTH) / 2;
            g.fillRect(obstacleX, obstacle.y, PLAYER_WIDTH, 20);
        }

        g.setColor(Color.GREEN);
        g.fillRect(model.getPlayerX(), PLAYER_Y, PLAYER_WIDTH, PLAYER_HEIGHT);

        if (model.getGameState() == GameModel.GameState.GAME_OVER) {
            g.setFont(g.getFont().deriveFont(Font.BOLD, 32f));
            g.drawString("Game Over", 80, getHeight() / 2);
        }
    }
}

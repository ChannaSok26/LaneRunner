import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class GameModel {
    public enum GameState {
        PLAYING,
        GAME_OVER
    }

    private static final int MIN_LANE = 0;
    private static final int MAX_LANE = 2;
    private static final int LANE_WIDTH = 100;
    private static final int PLAYER_WIDTH = 60;
    private static final int PLAYER_HEIGHT = 20;
    private static final int PLAYER_Y = 420;
    private static final int SCREEN_HEIGHT = 500;
    private static final int OBSTACLE_WIDTH = 60;
    private static final int OBSTACLE_HEIGHT = 20;
    private static final int OBSTACLE_SPEED = 10;
    private static final int SPAWN_INTERVAL = 10;

    private int playerLane;
    private int score;
    private int tickCount;
    private GameState gameState;
    private final List<Obstacle> obstacles;
    private final Random random;

    public GameModel() {
        obstacles = new ArrayList<>();
        random = new Random();
        reset();
    }

    public void reset() {
        playerLane = 1;
        score = 0;
        tickCount = 0;
        gameState = GameState.PLAYING;
        obstacles.clear();
    }

    public void moveLeft() {
        if (playerLane > MIN_LANE) {
            playerLane--;
        }
    }

    public void moveRight() {
        if (playerLane < MAX_LANE) {
            playerLane++;
        }
    }

    public void updateGame() {
        if (gameState != GameState.PLAYING) {
            return;
        }

        tickCount++;
        score++;

        if (tickCount % SPAWN_INTERVAL == 0) {
            spawnObstacle();
        }

        moveObstacles();
        checkCollision();
    }

    private void spawnObstacle() {
        int lane = random.nextInt(MAX_LANE + 1);
        obstacles.add(new Obstacle(lane, 0));
    }

    private void moveObstacles() {
        for (Obstacle obstacle : obstacles) {
            obstacle.y += OBSTACLE_SPEED;
        }
        obstacles.removeIf(obstacle -> obstacle.y > SCREEN_HEIGHT);
    }

    private void checkCollision() {
        for (Obstacle obstacle : obstacles) {
            if (obstacle.lane == playerLane && obstacle.y + OBSTACLE_HEIGHT >= PLAYER_Y && obstacle.y <= PLAYER_Y + PLAYER_HEIGHT) {
                gameState = GameState.GAME_OVER;
                return;
            }
        }
    }

    public int getPlayerLane() {
        return playerLane;
    }

    public int getPlayerX() {
        return playerLane * LANE_WIDTH + (LANE_WIDTH - PLAYER_WIDTH) / 2;
    }

    public int getScore() {
        return score;
    }

    public GameState getGameState() {
        return gameState;
    }

    public List<Obstacle> getObstacles() {
        return Collections.unmodifiableList(obstacles);
    }

    public void setGameOver() {
        gameState = GameState.GAME_OVER;
    }

    public static class Obstacle {
        public final int lane;
        public int y;

        public Obstacle(int lane, int y) {
            this.lane = lane;
            this.y = y;
        }
    }
}

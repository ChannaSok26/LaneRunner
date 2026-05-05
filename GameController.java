import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class GameController extends JFrame implements ActionListener, KeyListener {
    private final GameModel model;
    private final GameView view;
    private final Timer timer;

    public GameController() {
        model = new GameModel();
        view = new GameView(model);

        setTitle("Lane Runner");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(view);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);

        view.setFocusable(true);
        view.addKeyListener(this);

        timer = new Timer(100, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        model.updateGame();
        view.repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if (keyCode == KeyEvent.VK_LEFT) {
            model.moveLeft();
        } else if (keyCode == KeyEvent.VK_RIGHT) {
            model.moveRight();
        } else if (keyCode == KeyEvent.VK_R) {
            model.reset();
        }
        view.repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // not used
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // not used
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameController controller = new GameController();
            controller.setVisible(true);
            SwingUtilities.invokeLater(() -> controller.view.requestFocusInWindow());
        });
    }
}

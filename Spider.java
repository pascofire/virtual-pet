import java.awt.*;
import javax.swing.*;

public class Spider {
    private JWindow window;
    private JLabel label;
    private int frame = 0;
    private String[] frames = {
        "sprite_00.png", "sprite_01.png", "sprite_02.png",
        "sprite_03.png", "sprite_04.png", "sprite_05.png",
        "sprite_06.png", "sprite_07.png", "sprite_08.png", "sprite_09.png"
    };

    public Spider() {
        // Create transparent always-on-top window
        window = new JWindow();
        window.setAlwaysOnTop(true);
        window.setBackground(new Color(0, 0, 0, 0)); // Fully transparent
        window.setSize(128, 128);
        window.setLocation(1400, 690);

        // Load first frame of animation
        ImageIcon icon = new ImageIcon("pet_idle.png");
        label = new JLabel(icon);
        window.add(label);

        window.setVisible(true);

        // Start animation timer
        Timer timer = new Timer(100, e -> updateFrame());
        timer.start();
    }

    private void updateFrame() {
        // Update image icon to next frame
        label.setIcon(new ImageIcon(frames[frame]));
        frame = (frame + 1) % frames.length;
    }

    public static void main(String[] args) {
        // Launch on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> new Spider());
    }
}

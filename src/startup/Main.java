package startup;

import container.TaskContainer;
import UI.MainScreen.MainFrame;
import container.TaskContainer;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static TaskContainer ProjectTasks;

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new MainFrame();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frame.setMinimumSize(new Dimension(MainFrame.DEFAULT_WIDTH, MainFrame.DEFAULT_HEIGHT));
            frame.setVisible(true);
        });

        //TODO find nice icon
    }
}

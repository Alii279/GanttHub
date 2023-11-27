package startup;

import UI.Components.AddResourcePanel;
import UI.Components.MainToolBar;
import UI.Components.TaskManagerGUI;
import container.TaskContainer;
import UI.MainScreen.MainFrame;
import container.TaskContainer;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new MainFrame();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frame.setMinimumSize(new Dimension(MainFrame.DEFAULT_WIDTH, MainFrame.DEFAULT_HEIGHT));
            JPanel taskManagerPanel = new JPanel();

            JPanel headerPanel = new JPanel();
            MainToolBar toolBar = new MainToolBar();
            headerPanel.add(toolBar);

            JLabel mainMenuLabel = new JLabel("Welcome to the Project Management Software System");
            taskManagerPanel.add(mainMenuLabel);
            JButton project = new JButton("Projects");
            project.addActionListener(e -> {
                TaskManagerGUI taskManagerGUI = new TaskManagerGUI();
            });

            JButton resources = new JButton("Resources");
            resources.addActionListener(e -> {
                AddResourcePanel addResourcePanel = new AddResourcePanel();
                JFrame resourceFrame = new JFrame("Resources");
                resourceFrame.add(addResourcePanel);
                resourceFrame.pack();
                resourceFrame.setVisible(true);
            });

            taskManagerPanel.add(project);
            taskManagerPanel.add(resources);
            frame.add(headerPanel);
            frame.add(taskManagerPanel);
            frame.setVisible(true);
        });

        //TODO find nice icon
    }
}
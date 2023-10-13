package UI.MainScreen;

import UI.UIComponent;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame implements UIComponent {


    /**
     * The standard width for the frame.
     */
    public static final int DEFAULT_WIDTH = 500;

    /**
     * The standard height for the frame.
     */
    public static final int DEFAULT_HEIGHT = 350;

    @Override
    public void Initialize()
    {
        setLayout(new BorderLayout());
    }

    public void MainFrame()
    {
        this.Initialize();
    }

}

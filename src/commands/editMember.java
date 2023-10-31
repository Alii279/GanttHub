package commands;

import UI.Components.TaskManagerGUI;
import entities.Task;
import javax.swing.*;
import java.awt.*;

public class editMember {
    public void execute(TaskManagerGUI taskManagerGUI, Task t) {
        JFrame frame = new JFrame("Edit Members");
        JPanel memberOptions = new JPanel();
        //Area for adding a member
        JLabel addLabel = new JLabel("Add a Member:");
        memberOptions.add(addLabel);
        JTextField addMembers = new JTextField(20);
        addMembers.addActionListener(e -> {
            t.setAssignees(addMembers.getText());
            taskManagerGUI.updateTextDisplay();
        });
        memberOptions.add(addMembers);

        frame.add(memberOptions, BorderLayout.SOUTH);
        frame.pack();
        frame.setVisible(true);

    }
}


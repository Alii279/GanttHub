package UI.Components;
import UI.Charts.GanttChartDemo;
import UI.Charts.GanttChartFrame;
import commands.*;
import container.ResourceContainer;
import container.TaskContainer;
import entities.Resource;
import entities.Task;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;

public class TaskManagerGUI {
    //Instance Variables
    private ArrayList<Task> taskList;
    private JTextArea taskTextArea;
    private JPanel taskOptionsArea;
    private JFrame frame;
    private JTextField titleField;
    private JTextField priorityField;
    private JTextArea descriptionArea;
    private JTextArea memberTextArea;
    private int option;
    private JButton openResourceFrameBtn;
    private JButton openGanttChart;

    /**
     * Constructor for the task manager
     * Creates areas for showing tasks and adding them
     */
    public TaskManagerGUI() {
        taskList = TaskContainer.getInstance().getTasks();
        taskOptionsArea = new JPanel();

        frame = new JFrame("Task Manager");
        frame.setLayout(new BorderLayout());

        taskTextArea = new JTextArea(30, 40);
        taskTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(taskTextArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel();
        titleField = new JTextField(18);
        inputPanel.add(new JLabel("Title:"));
        inputPanel.add(titleField);

        priorityField = new JTextField(5);
        inputPanel.add(new JLabel("Priority:"));
        inputPanel.add(priorityField);

        descriptionArea = new JTextArea(5, 18);
        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(descriptionArea);

        memberTextArea = new JTextArea(5, 18);
        inputPanel.add(new JLabel("Members:"));
        inputPanel.add(memberTextArea);;

        JButton addButton = new JButton("Add Task");
        addButton.addActionListener(e -> executeCommand(0));
        inputPanel.add(addButton);

        frame.add(inputPanel, BorderLayout.SOUTH);
        frame.add(taskOptionsArea, BorderLayout.NORTH);
        taskOptions();
        frame.pack();
        frame.setVisible(true);
    }

    /**
     * Adds a menu to the right of the tasks for selecting a task and modifying it
     */
    private void taskOptions() {
        //Area for selecting a task
        taskOptionsArea.add(new JLabel("Select Task ID number(Press enter to confirm):"));
        JTextField optionField = new JTextField(5);
        optionField.addActionListener(e -> {
            try {
                option = Integer.parseInt(optionField.getText());
                if (option >= taskList.size()) {
                    option = taskList.size() - 1;
                }
            } catch (NumberFormatException n) {
                option = 0;
            }
        });
        taskOptionsArea.add(optionField);
        //buttons for completing a task, editing members, and removing a task
        JCheckBox checkBox = new JCheckBox("Complete This Task");
        checkBox.addActionListener(e -> executeCommand(2));
        taskOptionsArea.add(checkBox);

        JButton editMemberButton = new JButton("Members");
        editMemberButton.addActionListener(e -> executeCommand(3));
        taskOptionsArea.add(editMemberButton);

        JButton dependencyButton = new JButton("Dependencies");
        dependencyButton.addActionListener(e -> executeCommand(4));
        taskOptionsArea.add(dependencyButton);

        JButton editDateButton = new JButton("Date");
        editDateButton.addActionListener(e -> executeCommand(9));
        taskOptionsArea.add(editDateButton);

        JButton removeButton = new JButton("Remove Task");
        removeButton.addActionListener(e -> executeCommand(1));
        taskOptionsArea.add(removeButton);

        openGanttChart = new JButton("Create Project Gantt Chart");
        openGanttChart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SwingUtilities.invokeLater(() -> {
                    GanttChartFrame gant = new GanttChartFrame("Gantt Chart");
                    gant.setSize(800, 400);
                    gant.setLocationRelativeTo(null);
                    gant.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
                    gant.setVisible(true);
                });
            }
        });
        taskOptionsArea.add(openGanttChart);

        openResourceFrameBtn = new JButton("Add Resource to Project");
        openResourceFrameBtn.addActionListener( e ->
        {
            javax.swing.SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    AddResourcePanel.createAndShowGUI().addWindowListener(
                            new java.awt.event.WindowAdapter()
                            {
                                @Override
                                public void windowClosing(java.awt.event.WindowEvent windowEvent)
                                {
                                    updateTextDisplay(); //update display on frame close
                                }
                            }
                    );
                }
            });
        });
        
        taskOptionsArea.add(openResourceFrameBtn);
    }

    /**
     * prints a complete list of all tasks. Make sure to use this every time a task is updated
     */
    public void updateTaskList() {
        taskTextArea.setText("");
        for (Task t:taskList) {
            taskTextArea.append("Is task completed: " + t.status() + "\nTask: " + t.getTitle()
                    + "\nID: " + t.getTaskID() + "\nDescription: " + t.getDescription() + "\nMembers: " +
                    t.getAssignees() + "\nPriority: " + t.getPriority() + "\nSubtasks: " + t.getSubTasks()
                    + "\nEstimated start and end dates: " + t.getStartDate() + " to " + t.getEndDate()
                    + "\nActual start and end dates: " + t.getActualStartDate() + " to " + t.getActualEndDate()
                    + "\nDependencies: " + t.getDependencies() + "\n\n");
        }
    }


    private void updateResourcesTextDisplay()
    {
        taskTextArea.append("Project Resources\n");
        ArrayList<Resource> resources = ResourceContainer.getInstance().getAllProjectResource();

        for ( Resource r : resources )
        {
            taskTextArea.append( "Resource Title: " + r.getTitle() + "\n"
                                +"ID: "             + r.getId() + "\n"
                                +"Cost: "           + r.getCost() + "\n"
                                +"Run Cost: "       + r.getHourlyRuntimeCost() + "\n"
                                                    + r.getDescription() + "\n"
            );
        }

        taskTextArea.append("\n");

    }

    public void updateTextDisplay()
    {
        taskTextArea.setText("");
        updateResourcesTextDisplay();
        updateTaskList();
        frame.pack();
    }

    /**
     * Marks a task as completed, checking if all dependencies are done first
     * @param t task to be completed
     */
    public void checkTask(Task t) {
        if (checkDependencies(t)) {
            t.setCompleted(!t.status());
        }
        if(t.status()) {
            t.setActualEndDate(LocalDate.now());
        }
        else {
            t.setActualEndDate(null);
        }
        updateTaskList();
    }

    /**
     * Helper method for checkTask
     */
    private boolean checkDependencies(Task t) {
        for (int i:t.getDependencies()) {
            if(!TaskContainer.getInstance().getTask(i).status()) {
                return false;
            }
        }
        return true;
    }
    /**
     * Executes a certain command specified by command number
     * @param commandNumber index of command to execute
     */
    private void executeCommand(int commandNumber) {
        Command c = new Command() {
            @Override
            public void execute(TaskManagerGUI taskManagerGUI, Task t) {
                if(commandNumber == 0) {
                    addTask a = new addTask();
                    a.execute(taskManagerGUI, null);
                }
                else if (commandNumber == 1) {
                    removeTask r = new removeTask();
                    r.execute(taskManagerGUI, t);
                }
                else if (commandNumber == 2) {
                    checkTask(t);
                }
                else if (commandNumber == 3) {
                    editMember e = new editMember();
                    e.execute(taskManagerGUI, t);
                }
                else if (commandNumber == 4) {
                    editDependencies e = new editDependencies();
                    e.execute(taskManagerGUI, t);
                }
                else {
                    editDate e = new editDate();
                    e.execute(taskManagerGUI, t);
                }
            }
        };
        try {
            c.execute(this, (Task) taskList.get(option));
        } catch (IndexOutOfBoundsException e) {
            c.execute(this, null);
        }
    }

    //Getter methods for the task fields
    public JTextField getTitleField() {
        return titleField;
    }

    public JTextField getPriorityField() {
        return priorityField;
    }

    public JTextArea getDescriptionArea() {
        return descriptionArea;
    }

    public JTextArea getMemberTextArea() {
        return memberTextArea;
    }

    public void addTaskToContainer(Task t){
        TaskContainer.getInstance().addTask(t);
        taskList.add(t);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TaskManagerGUI());
    }
}

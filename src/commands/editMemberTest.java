package commands;
import javax.swing.*;
import java.awt.*;
import UI.Components.TaskManagerGUI;
import entities.Task;
import commands.editMember;

public class editMemberTest {
    public static void main(String[] args) {
        // Run the test cases
        testExecute();
    }

    public static void testExecute(){
        // create a sample TaskManagerGUI and Task
        TaskManagerGUI mockTaskManagerGUI = new mockTaskManagerGUI;
        Task mockTask = new Task();

        // instance for editMemeber:
        editMember mockEditMember = new editMember();

        /*
        editMember.execute(mockTaskManagerGUI, mockTask);

        // Verify that setAssignees and updateTaskList were called on the mockTaskManagerGUI and mockTask
        assert ((MockTaskManagerGUI) mockTaskManagerGUI).isUpdateTaskListCalled();
        assert "John Doe".equals(mockTask.getAssignees().get(0));
        */

    }

    // Mock TaskManagerGUI
    private static class MockTaskManagerGUI extends TaskManagerGUI {
        private boolean updateTaskListCalled = false;

        @Override
        public void updateTaskList() {
            updateTaskListCalled = true;
        }

        // to check if updateTaskList() was called.
        public boolean isUpdateTaskListCalled() {
            return updateTaskListCalled;
        }
    }
}
package UI.Components;

import entities.Member;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class addMember {
    private ArrayList<Member> memberList;
    private JTextField addNameField;
    private JTextArea addRoleArea;
    private JTextArea memberTextArea;
    public void setFrame() {
        memberList = new ArrayList<>();
        Member member = new Member();
        JFrame frame = new JFrame("Add members");
        frame.setLayout(new BorderLayout());

        memberTextArea = new JTextArea(15, 40);
        memberTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(memberTextArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel();

        addNameField = new JTextField(20);
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(addNameField);

        addRoleArea = new JTextArea(5, 20);
        inputPanel.add(new JLabel("Role:"));
        inputPanel.add(addRoleArea);

        JButton addNewMember = new JButton("Add This Member");
        addNewMember.addActionListener(new AddNewMemberListener());
        inputPanel.add(addNewMember);

        frame.add(inputPanel, BorderLayout.SOUTH);
        frame.pack();
        frame.setVisible(true);
    }
    private class AddNewMemberListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            memberTextArea.append("Member:" + addNameField.getText() + "\nRole:" + addRoleArea.getText() + "\n");
            memberList.add(new Member(addNameField.getText(), addRoleArea.getText()));
        }
    }

    public ArrayList<Member> getMembers() {
        return memberList;
    }
}

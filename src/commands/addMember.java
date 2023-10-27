package commands;

import entities.Member;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class addMember {
    private ArrayList<Member> memberList;
    public ArrayList<Member> setFrame() {
        memberList = new ArrayList<>();
        JFrame frame = new JFrame("Add Member");
        frame.setLayout(new BorderLayout());
        JTextArea enterNameField = new JTextArea(15, 40);
        frame.add(enterNameField);
        JTextArea enterRoleField = new JTextArea(15, 40);
        frame.add(enterRoleField);
        frame.pack();
        frame.setVisible(true);

        memberList.add(new Member(enterNameField.getName(), enterRoleField.getName()));
        return memberList;
    }
    public ArrayList<Member> getMembers() {
        return memberList;
    }
}

package com.example.comp2005.GUI;

import com.example.comp2005.client.Api.client;
import com.example.comp2005.service.PatientService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GUI {

    public static void main(String[] args) {

        PatientService service = new PatientService(new client());

        JFrame frame = new JFrame("Room Lookup");
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        frame.setLayout(new GridBagLayout());
        frame.add(mainPanel);

        JPanel rowPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        JTextField text = new JTextField(10);
        JLabel label = new JLabel("Enter Room ID");

        rowPanel.add(text);
        rowPanel.add(label);

        JButton button = new JButton("Find Patients in a Specific Room");

        mainPanel.add(rowPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(button);

        frame.setVisible(true);

        JTextArea outputArea = new JTextArea(10, 30);
        outputArea.setEditable(false);
        mainPanel.add(outputArea);

        button.addActionListener(e -> {
            try {
                String input = text.getText();
                int roomID = Integer.parseInt(input);

                List <String> output = service.getPatientsInRoom(roomID);
                outputArea.setText("");
                if (output.isEmpty()) {
                    outputArea.setText("No patients found");
                } else {
                    for (String name : output) {
                        outputArea.append(name + "\n");
                    }
                }



            } catch (Exception ex) {
                System.out.println("Error occurred: " + ex.getMessage());
            }


        });
    }


}
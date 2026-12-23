package main;

import javax.swing.SwingUtilities;
import ui.FoodOrderGUI;

// Student Name: Lamiya Akter | Student ID: 252-35-249
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FoodOrderGUI().setVisible(true);
        });
    }
}
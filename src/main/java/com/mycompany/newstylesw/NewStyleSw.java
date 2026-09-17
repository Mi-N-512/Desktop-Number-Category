/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.newstylesw;
import javax.swing.JOptionPane;
/**
 *
 * @author Contributor
 */
public class NewStyleSw {

    public static void main(String[] args) {
              String input = JOptionPane.showInputDialog("Enter a number:");
        int number = Integer.parseInt(input);

        String result = switch (number) {
            case 1, 2, 3 -> "Low";
            case 4, 5, 6 -> "Medium";
            case 7, 8, 9 -> "High";
            case 10 -> "Great";
            default -> "Invalid";
        };

        JOptionPane.showMessageDialog(null, "Result: " + result);
    }
    
    }
package com.calculator;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

public class Calculator {
    Color customLightgray = new Color(212, 212, 210);
    Color customDarkgray = new Color(80, 80, 80);
    Color customOrange = new Color(255, 149, 0);
    Color customBlack = new Color(28, 28, 28);

    ImageIcon icon = new ImageIcon("src/com/calculator/Calculator.png");

    String[] buttonValues = {
            "AC", "+/-", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "√", "="
    };
    String[] rightSymbol = { "÷", "×", "-", "+", "=" };
    String[] topSymbol = { "AC", "+/-", "%" };

    String A = "0";
    String operator = null;
    String B = null;

    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonPanel = new JPanel();

    Calculator() {
        frame.setSize(360, 540);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setIconImage(icon.getImage());
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.white);
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 80));
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);

        buttonPanel.setBackground(customBlack);
        buttonPanel.setLayout(new GridLayout(5, 4));

        for (int i = 0; i < buttonValues.length; i++) {
            JButton button = new JButton();
            button.setText(buttonValues[i]);
            button.setFocusable(false);
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setBorder(new LineBorder(customBlack));

            if (Arrays.asList(topSymbol).contains(buttonValues[i])) {
                button.setBackground(customLightgray);
                button.setForeground(customBlack);
            } else if (Arrays.asList(rightSymbol).contains(buttonValues[i])) {
                button.setBackground(customOrange);
                button.setForeground(Color.white);
            } else {
                button.setBackground(customDarkgray);
                button.setForeground(Color.white);
            }
            buttonPanel.add(button);

            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    String buttonValue = button.getText();

                    if (Arrays.asList(topSymbol).contains(buttonValue)) {
                        if (buttonValue == "AC") {
                            clearAll();
                            displayLabel.setText("0");
                        } else if (buttonValue == "+/-") {
                            double getNum = Double.parseDouble(displayLabel.getText());
                            getNum = getNum * -1;
                            displayLabel.setText(removeZeroDecimal(getNum));
                        } else if (buttonValue == "%") {
                            double getNum = Double.parseDouble(displayLabel.getText());
                            getNum = getNum / 100;
                            displayLabel.setText(removeZeroDecimal(getNum));
                        }
                    } else if (Arrays.asList(rightSymbol).contains(buttonValue)) {
                        if (buttonValue == "=") {
                            if (A != null) {
                                double numA = Double.parseDouble(A);
                                double numB = Double.parseDouble(displayLabel.getText());

                                if (operator == "+") {
                                    displayLabel.setText(removeZeroDecimal(numA + numB));
                                } else if (operator == "-") {
                                    displayLabel.setText(removeZeroDecimal(numA - numB));
                                } else if (operator == "÷") {
                                    displayLabel.setText(removeZeroDecimal(numA / numB));
                                } else if (operator == "×") {
                                    displayLabel.setText(removeZeroDecimal(numA * numB));
                                }
                                clearAll();
                            }
                        } else if ("=-+×÷".contains(buttonValue)) {
                            if (operator == null) {
                                A = displayLabel.getText();
                                displayLabel.setText("0");
                                B = "0";
                            }
                            operator = buttonValue;
                        }
                    } else {
                        if (buttonValue == ".") {
                            if (!displayLabel.getText().contains(".")) {
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                            }
                        } else if ("0123456789".contains(buttonValue)) {
                            if (displayLabel.getText() == "0") {
                                displayLabel.setText(buttonValue);
                            } else {
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                            }
                        }
                    }
                }
            });
        }

        frame.add(displayPanel, BorderLayout.NORTH);
        frame.add(buttonPanel);
        frame.setVisible(true);
    }

    void clearAll() {
        A = "0";
        operator = null;
        B = null;
    }

    String removeZeroDecimal(double num) {
        if (num % 1 == 0) {
            return Integer.toString((int) num);
        }
        return Double.toString(num);

    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class NumberGuess extends JFrame {
    private int numberToGuess;
    private int numberOfTries;

    private JLabel messageLabel;
    private JTextField guessInput;
    private JButton guessButton;
    private JLabel statusLabel;

    public NumberGuess() {
        // Initialize game variables
        numberToGuess = (int) (Math.random() * 100) + 1;
        numberOfTries = 0;

        // Window Setup
        setTitle("Number Guessing Game");
        setSize(400, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        setLayout(new GridLayout(4, 1, 10, 10));

        // Components
        messageLabel = new JLabel("I have selected a number between 1 and 100.", SwingConstants.CENTER);
        statusLabel = new JLabel("Enter your guess below!", SwingConstants.CENTER);
        
        guessInput = new JTextField();
        guessInput.setHorizontalAlignment(JTextField.CENTER);

        guessButton = new JButton("Guess");

        // Layout assembly
        add(messageLabel);
        add(statusLabel);
        add(guessInput);
        add(guessButton);

        // Button Action Logic
        guessButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkGuess();
            }
        });
    }

    private void checkGuess() {
        try {
            int guess = Integer.parseInt(guessInput.getText().trim());
            numberOfTries++;

            if (guess < 1 || guess > 100) {
                statusLabel.setText("Please enter a number between 1 and 100.");
            } else if (guess < numberToGuess) {
                statusLabel.setText("Too low! Try again.");
            } else if (guess > numberToGuess) {
                statusLabel.setText("Too high! Try again.");
            } else {
                statusLabel.setText("Congratulations! You guessed it in " + numberOfTries + " tries!");
                guessButton.setEnabled(false);
                guessInput.setEditable(false);
            }
        } catch (NumberFormatException ex) {
            statusLabel.setText("Please enter a valid number!");
        }
        
        guessInput.setText(""); // Clear input after guess
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new NumberGuess().setVisible(true);
        });
    }
}
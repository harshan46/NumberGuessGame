import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class NumberGuessGame extends JFrame {
    private int randomNumber;
    private int attempts;
    private JTextField guessField;
    private JLabel messageLabel;

    public NumberGuessGame() {
        setTitle("Number Guessing Game");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Initialize game
        Random rand = new Random();
        randomNumber = rand.nextInt(100) + 1; // 1–100
        attempts = 0;

        // Components
        JLabel titleLabel = new JLabel("Guess a number between 1 and 100", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));

        guessField = new JTextField(10);
        JButton guessButton = new JButton("Guess");
        messageLabel = new JLabel("Enter your guess and click Guess!", SwingConstants.CENTER);

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Your Guess:"));
        inputPanel.add(guessField);
        inputPanel.add(guessButton);

        // Add components
        add(titleLabel, BorderLayout.NORTH);
        add(inputPanel, BorderLayout.CENTER);
        add(messageLabel, BorderLayout.SOUTH);

        // Action listener
        guessButton.addActionListener(e -> checkGuess());
    }

    private void checkGuess() {
        try {
            int guess = Integer.parseInt(guessField.getText());
            attempts++;

            if (guess < 1 || guess > 100) {
                messageLabel.setText("Please guess between 1 and 100!");
            } else if (guess < randomNumber) {
                messageLabel.setText("Too low! Try again.");
            } else if (guess > randomNumber) {
                messageLabel.setText("Too high! Try again.");
            } else {
                messageLabel.setText("🎉 Correct! You guessed it in " + attempts + " attempts.");
                int option = JOptionPane.showConfirmDialog(this, 
                        "Play again?", "Game Over", JOptionPane.YES_NO_OPTION);
                if (option == JOptionPane.YES_OPTION) {
                    resetGame();
                } else {
                    System.exit(0);
                }
            }

            guessField.setText("");
        } catch (NumberFormatException ex) {
            messageLabel.setText("⚠️ Enter a valid number!");
        }
    }

    private void resetGame() {
        randomNumber = new Random().nextInt(100) + 1;
        attempts = 0;
        messageLabel.setText("New game started! Enter your guess.");
        guessField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new NumberGuessGame().setVisible(true);
        });
    }
}

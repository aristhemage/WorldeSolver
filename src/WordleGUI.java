import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.security.Key;
import java.util.List;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class WordleGUI extends JFrame {

    // Shows suggested possible words
    private JTextArea suggestions;

    // Stores every valid wordle word
    private final List<String> words;

    // Set the current row and col of the letter
    private int currentRow = 0;
    private int currentCol = 0;

    // The tiles (Letter Tile class defined in LetterTile.java)
    private LetterTile[][] tiles;

    public WordleGUI() throws IOException {

        // Load the dictionary
        words = WordleDictionary.getFiveLetterWords();

        // Define the window
        setTitle("Wordle Solver");
        setSize(600,700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Main board pannel
        JPanel board = new JPanel();

        // Make it so it focuses upon click
        board.setFocusable(true);

        //6 by 5 board with 5px gaps
        board.setLayout(new GridLayout(6,5,5,5));

        // The tiles (Letter Tile class defined in LetterTile.java)
        tiles = new LetterTile[6][5];

        // Create an empty tile in every row
        for (int row = 0; row < 6; row ++){
            for(int col = 0; col < 5; col++){
                tiles[row][col] = new LetterTile();
                board.add(tiles[row][col]);
            }
        }

        // The button that will run the solver
        JButton solveButton = new JButton("Solve!");

        solveButton.addActionListener(e -> {
            // Clear the previous suggested text
            suggestions.setText("");

            //Display possible words
            for(String word : words){
                boolean valid = true;

                // Walk through all 30 tiles
                for(int row = 0; row < 6; row++) {

                    for(int col = 0; col < 5; col++) {
                        // Get the letter we are looking at
                        LetterTile tile = tiles[row][col];
                        char letter = Character.toLowerCase(tile.getLetter());
                        // Ignore blank tiles
                        if(letter == ' ') {
                            continue;
                        }

                        // Grab the letter's state
                        LetterState state = tile.getState();

                        // Grab the green tiles
                        if(state == LetterState.GREEN && valid) {
                            if(word.charAt(col) != letter) {
                                valid = false;
                                break;
                            }
                        }

                        // Grab the yellow tiles
                        if(state == LetterState.YELLOW && valid){
                            if(!word.contains(String.valueOf(letter))){
                                valid = false;
                            }

                            if(word.charAt(col) == letter){
                                valid = false;
                            }
                        }
                        // Grey tiles
                        if(state == LetterState.GREY && valid) {

                            if(word.contains(String.valueOf(letter))) {
                                valid = false;
                            }
                        }


                    }

                }
                if(valid){
                    suggestions.append(word + "\n");
                }

            }

            // Give focus back to the board
            board.requestFocusInWindow();
        });

        JButton clearButton = new JButton("Clear Board");

        clearButton.addActionListener(e -> {
            // Reset all tiles
            for (int row = 0; row < 6; row++) {
                for (int col = 0; col < 5; col++) {
                    tiles[row][col].clearLetter();
                    tiles[row][col].state = LetterState.GREY;
                }
            }

            // Reset the positions
            currentRow = 0;
            currentCol = 0;

            // Clear the suggestions
            suggestions.setText("");

            // Give focus back to the board
            board.requestFocusInWindow();
        });



        //Add the suggestion area
        suggestions = new JTextArea();
        suggestions.setEditable(false);

        // Allow scrolling
        JScrollPane scrollPane = new JScrollPane(suggestions);

        //Place them in the actual game room
        add(solveButton,BorderLayout.NORTH);

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                board,
                scrollPane);

        splitPane.setResizeWeight(0.8);

        add(splitPane, BorderLayout.CENTER);

        add(clearButton, BorderLayout.SOUTH);

        // Listener for the keys
        board.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {

                // Backspace, yeet the letter
                if(e.getKeyCode() == KeyEvent.VK_BACK_SPACE){
                    deleteLetter();
                    return;
                }

                // Enter, go to next row
                if(e.getKeyCode() == KeyEvent.VK_ENTER || e.getKeyCode() == KeyEvent.VK_DOWN){

                    // Don't go below the board
                    if(currentRow < 5){
                        currentRow++;
                        currentCol = 0;
                    }

                    return;
                }

                if(e.getKeyCode() == KeyEvent.VK_UP) {
                    if(currentRow > 0){
                        currentRow--;
                        // User usally means the one right above, so subtract 1
                        if(currentCol > 0)
                            currentCol--;
                    }
                    return;
                }

                // Push the letter
                char c = e.getKeyChar();

                if(Character.isLetter(c)){
                    addLetter(Character.toUpperCase(c));
                }
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);

        // Request focus after the window is visible
        SwingUtilities.invokeLater(board::requestFocusInWindow);
    }

    // Add a letter
    private void addLetter(char letter){

        // Don't go further than max rows
        if(currentRow >= 6){
            return;
        }

        // Don't go further than max columns
        if(currentCol >= 5){
            return;
        }

        tiles[currentRow][currentCol].setLetter(letter);
        currentCol++;
    }

    // Delete a letter
    private void deleteLetter(){

        // Don't go below 0
        if(currentCol <= 0){
            return;
        }

        currentCol--;

        tiles[currentRow][currentCol].clearLetter();
    }
}
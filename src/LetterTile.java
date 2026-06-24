import javax.swing.*;
import java.awt.*;

/// The tile of each letter
public class LetterTile extends JButton{
    public LetterState state;

    public LetterTile(){
        // Dont eat up focus
        setFocusable(false);

        // Default of grey
        state = LetterState.GREY;

        // Set the font
        setFont(new Font("Arial", Font.BOLD, 24));
        setFocusPainted(false); // No dotted outline

        updateColour();

        // When clicked, cycle the state
        addActionListener(e -> cycleState());

    }

/// Cycle through the states
    private void cycleState() {
        // Only cycle if the tile is NOT empty
        if (getLetter() == ' ') {
            return;
        }

        switch (state) {

            case GREY:
                state = LetterState.YELLOW;
                break;

            case YELLOW:
                state = LetterState.GREEN;
                break;

            case GREEN:
                state = LetterState.GREY;
                break;
        }

        updateColour();
    }


    /// Set the background of each colour
    private void updateColour() {

        // If no letter is present, force background to black
        if (getLetter() == ' ') {
            setBackground(Color.BLACK);
            setForeground(Color.WHITE); // Make text visible on black
            return;
        }

        // Otherwise use specific state colours
        setForeground(Color.BLACK); // Reset text colour
        switch (state) {

            case GREY:
                setBackground(Color.GRAY); // Grr has to be american spelling
                break;

            case YELLOW:
                setBackground(Color.YELLOW);
                break;

            case GREEN:
                setBackground(Color.GREEN);
                break;
        }
    }
    // Returns the state of the object.
    public LetterState getState() {
        return state;
    }

    /// Letter time
    public char getLetter(){
        // Empty tile
        if(getText().isEmpty()){
            return ' ';
        }
        return getText().charAt(0);
    }

    // Set the letter
    public void setLetter(char letter){
        setText(String.valueOf(Character.toUpperCase(letter)));
        updateColour();
    }

    // Delete the letter
    public void clearLetter(){
        setText("");
        updateColour();
    }
}

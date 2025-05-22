package seng201.team86.services;

import javafx.scene.input.KeyEvent;

import java.util.HashMap;


/**
 * Converts various keyboard inputs into usable information for easy coding
 * E.g Ypressed = "Y"
 */

public class UserKeyboardInputService {
    HashMap<String, Boolean> keysPressed;

    public UserKeyboardInputService(){
        keysPressed = new HashMap<String, Boolean>();
    }

    public UserKeyboardInputService keyDown(String keyPressed){
        keysPressed.put(keyPressed.toUpperCase(), true);
        return this;
    }
    public UserKeyboardInputService keyDown(KeyEvent keyEventPressed){
        String keyPressed = keyEventPressed.getCode().toString().toUpperCase();
        keyDown(keyPressed);
        return this;
    }


    public UserKeyboardInputService keyUp(String keyPressed){
        keysPressed.put(keyPressed.toUpperCase(), false);
        return this;
    }
    public UserKeyboardInputService keyUp(KeyEvent keyEventPressed){
        String keyPressed = keyEventPressed.getCode().toString().toUpperCase();
        keyUp(keyPressed);
        return this;
    }

    /**
     * Check if a key is being pressed
     * @param key The key(board key) to use as a key to check for.
     * @return True or False if that key is currently being pressed.
     * @throws RuntimeException If the key being queried is not stored..
     */
    public boolean isKeyPressed(String key) throws RuntimeException{
        if (!keysPressed.containsKey(key)){
            return false;
        }
        return keysPressed.get(key);
    }
}

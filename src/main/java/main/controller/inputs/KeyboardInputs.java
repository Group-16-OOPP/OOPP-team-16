package main.controller.inputs;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import main.controller.GameStateManager;


public class KeyboardInputs implements KeyListener {
 
    private final GameStateManager gameStateManager;
    
    public KeyboardInputs(GameStateManager gameStateManager) {
       
        this.gameStateManager = gameStateManager;
       
    }

    

    @Override
    public void keyTyped(KeyEvent e) {
        gameStateManager.getCurrentState().keyTyped(e);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        gameStateManager.getCurrentState().keyPressed(e);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        gameStateManager.getCurrentState().keyReleased(e);
    }
}

package main.view.interfaces;

import java.awt.Graphics;

import audio.controller.AudioController;
import main.view.states.LevelSelect;
import java.awt.event.KeyEvent;
import java.util.function.Consumer;
import main.controller.GameStateManager;

//level selection screen
public class LevelSelectState extends GameBaseState {

    private final LevelSelect levelSelect;
    private final Consumer <GameStateManager.GameState> stateChangeAction;

    public LevelSelectState(LevelSelect levelSelect, Consumer <GameStateManager.GameState> stateChangeAction) {
        this.levelSelect = levelSelect;
        this.stateChangeAction = stateChangeAction;
    }

    @Override
    public void update() {
        levelSelect.update();
    }

    @Override
    public void render(Graphics g) {
        levelSelect.draw(g);
    }

    @Override
    public void onEnter() {
        AudioController.getInstance().playJump();
    }

    @Override
    public void mouseMoved(int x, int y) {
        levelSelect.mouseMoved(x, y);
    }

    @Override
    public void mousePressed(int x, int y) {
        levelSelect.mousePressed(x, y);
    }

    @Override
    public void mouseReleased(int x, int y) {
        levelSelect.mouseReleased(x, y);
    }

    @Override
    public void mouseClicked(int x, int y) {
        levelSelect.mouseClicked(x, y);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            stateChangeAction.accept(GameStateManager.GameState.MENU);
        }
    }
}

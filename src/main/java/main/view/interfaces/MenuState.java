package main.view.interfaces;

import java.awt.Graphics;

import audio.controller.AudioController;
import main.view.states.MainMenu;
import java.awt.event.KeyEvent;

// rendering and updating the main menu
public class MenuState extends GameBaseState {

    private final MainMenu mainMenu;

    public MenuState(MainMenu mainMenu) {
        this.mainMenu = mainMenu;
    }

    @Override
    public void update() {
        mainMenu.update();
    }

    @Override
    public void render(Graphics g) {
        mainMenu.draw(g);
    }

    @Override
    public void onEnter() {
        AudioController controller = AudioController.getInstance();
        controller.playMenuMusic();
    }

    @Override
    public void onExit() {
    }

    @Override
    public void mouseMoved(int x, int y) {
        mainMenu.mouseMoved(x, y);
    }

    @Override
    public void mousePressed(int x, int y) {
        mainMenu.mousePressed(x, y);
    }

    @Override
    public void mouseReleased(int x, int y) {
        mainMenu.mouseReleased(x, y);
    }

    @Override
    public void mouseClicked(int x, int y) {
        mainMenu.mouseClicked(x, y);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        if (mainMenu.isEditingName()) {
            mainMenu.handleNameKeyPressed(0, e.getKeyChar());
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (mainMenu.isEditingName()
                && (code == KeyEvent.VK_ENTER || code == KeyEvent.VK_ESCAPE || code == KeyEvent.VK_BACK_SPACE)) {
            mainMenu.handleNameKeyPressed(code, '\0');
        }
    }
}

package main.view.interfaces;
import java.awt.Graphics;
import java.awt.event.KeyEvent;

public abstract class GameBaseState {

    //Called every update tick.
    public void update() {
    }

    //Called every frame to render "this" state.
    public void render(Graphics g) {
    }

    //Go when this state becomes active.
    public void onEnter() {
    }

    //Go when this state is deactivated.
    public void onExit() {
    }

    public void mouseMoved(int x, int y) {
    }

    public void mousePressed(int x, int y) {
    }

    public void mouseReleased(int x, int y) {
    }

    public void mouseClicked(int x, int y) {
    }

    public void keyPressed(KeyEvent e) {
    }

    public void keyReleased(KeyEvent e) {
    }

    public void keyTyped(KeyEvent e) {
    }
}

package main.view.interfaces;

import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.util.function.Consumer;

import audio.controller.AudioController;
import main.controller.GameStateManager;
import main.view.states.Leaderboard;

///rendering and updating the leaderboard screen
public class LeaderboardState extends GameBaseState {

    private final Leaderboard leaderboard;
    private final Consumer<GameStateManager.GameState> stateChangeAction;

    public LeaderboardState(Leaderboard leaderboard,
        Consumer<GameStateManager.GameState> stateChangeAction) {
        this.leaderboard = leaderboard;
        this.stateChangeAction = stateChangeAction;
    }

    @Override
    public void update() {
        leaderboard.update();
    }

    @Override
    public void render(Graphics g) {
        leaderboard.draw(g);
    }

    @Override
    public void onEnter() {
        AudioController.getInstance().playRespawn();
    }
    @Override 
    public void keyPressed(KeyEvent e){
        int keyCode = e.getKeyCode();
        if(keyCode == KeyEvent.VK_LEFT){
            leaderboard.previousLevel();
        }
        else if(keyCode == KeyEvent.VK_RIGHT){
            leaderboard.nextLevel();
        }
        else if(keyCode == KeyEvent.VK_ESCAPE){
            stateChangeAction.accept(GameStateManager.GameState.MENU);
        }
    }
}


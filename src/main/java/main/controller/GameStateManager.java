package main.controller;

import main.view.interfaces.GameBaseState;
import java.util.EnumMap;
import java.util.Map;

public class GameStateManager {

    public enum GameState {MENU, PLAYING, LEADERBOARD, LEVEL_SELECT}

    private final Map<GameState, GameBaseState> states = new EnumMap<>(GameState.class);

    private GameState gameState = GameState.MENU;
    private GameBaseState currentState;

    public void register(GameState state, GameBaseState screen){
        states.put(state, screen);
        if (state == gameState) {
            currentState = screen;
        }
    }

    public GameState getGameState() {
        return gameState;
    }

    public GameBaseState getCurrentState() {
        return currentState;
    }

    public void setGameState(GameState newState) {
        if (gameState == newState) {
            return;
        }

        GameBaseState previousState = currentState;
        gameState = newState;

        currentState = states.get(newState);

        if (previousState != null && previousState != currentState) {
            previousState.onExit();
        }
        if (currentState != null && previousState != currentState) {
            currentState.onEnter();
        }
    }
}

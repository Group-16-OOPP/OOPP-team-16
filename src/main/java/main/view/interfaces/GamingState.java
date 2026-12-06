package main.view.interfaces;

import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

import audio.controller.AudioController;
import main.controller.GameController;
import main.controller.GameStateManager;
import main.controller.inputs.commands.Command;
import main.controller.inputs.commands.GoToMenuCommand;
import main.controller.inputs.commands.JumpPressCommand;
import main.controller.inputs.commands.JumpReleaseCommand;
import main.controller.inputs.commands.MoveLeftPressCommand;
import main.controller.inputs.commands.MoveLeftReleaseCommand;
import main.controller.inputs.commands.MoveRightPressCommand;
import main.controller.inputs.commands.MoveRightReleaseCommand;
import main.controller.inputs.commands.TogglePauseCommand;
import main.model.GameModel;
import main.model.entities.Player;
import main.view.GameView;


//State responsible for gameplay (levels, player, HUD, pause, transitions)
public class GamingState extends GameBaseState {

    private final GameController controller;
    private final GameView view;
    private final Player player;
    private final AudioController audioController;
    private final GameModel model;
    private boolean keyDown = false;
    private final Consumer<GameStateManager.GameState> stateChangeAction;
    private final Map<Integer, Command> pressedCommands = new HashMap<>();
    private final Map<Integer, Command> releasedCommands = new HashMap<>();

    public GamingState(GameController controller, GameView view, Player player,
        AudioController audioController,GameModel model,
        Consumer<GameStateManager.GameState> stateChangeAction) {
        
        this.controller = controller;
        this.view = view;
        this.player = player;
        this.audioController = audioController;
        this.model = model;
        this.stateChangeAction = stateChangeAction;
        initCommands();
    }
    private void initCommands() {
        // movement
        Command moveLeftPress = new MoveLeftPressCommand(player);
        Command moveLeftRelease = new MoveLeftReleaseCommand(player);
        Command moveRightPress = new MoveRightPressCommand(player);
        Command moveRightRelease = new MoveRightReleaseCommand(player);

        // jump
        Command jumpPress = new JumpPressCommand(player);
        Command jumpRelease = new JumpReleaseCommand(player);

        // control
        Command togglePause = new TogglePauseCommand(model);
        Command goToMenu = new GoToMenuCommand(stateChangeAction); // game stays for menu interactions ONLY(for now)

        // map keys to commands (press)
        pressedCommands.put(KeyEvent.VK_A, moveLeftPress);
        pressedCommands.put(KeyEvent.VK_LEFT, moveLeftPress);
        pressedCommands.put(KeyEvent.VK_D, moveRightPress);
        pressedCommands.put(KeyEvent.VK_RIGHT, moveRightPress);

        pressedCommands.put(KeyEvent.VK_SPACE, jumpPress);
        pressedCommands.put(KeyEvent.VK_W, jumpPress);
        pressedCommands.put(KeyEvent.VK_UP, jumpPress);

        pressedCommands.put(KeyEvent.VK_P, togglePause);
        pressedCommands.put(KeyEvent.VK_ESCAPE, goToMenu);

        // map keys to commands (release)
        releasedCommands.put(KeyEvent.VK_A, moveLeftRelease);
        releasedCommands.put(KeyEvent.VK_LEFT, moveLeftRelease);
        releasedCommands.put(KeyEvent.VK_D, moveRightRelease);
        releasedCommands.put(KeyEvent.VK_RIGHT, moveRightRelease);

        releasedCommands.put(KeyEvent.VK_SPACE, jumpRelease);
        releasedCommands.put(KeyEvent.VK_W, jumpRelease);
        releasedCommands.put(KeyEvent.VK_UP, jumpRelease);
    }

    private boolean isJumpKey(int keyCode) {
        return keyCode == KeyEvent.VK_SPACE ||
               keyCode == KeyEvent.VK_W ||
               keyCode == KeyEvent.VK_UP;
    }
    @Override
    public void update() {
        controller.updateGameplay();
    }

    @Override
    public void render(Graphics g) {
        view.renderGame(g);
    }

    @Override
    public void onEnter() {
        AudioController controller = AudioController.getInstance();
        AudioController.getInstance().stopAll();
        AudioController.getInstance().playRespawn();
        controller.playGameMusic();
    }

    @Override
    public void onExit() {
        keyDown = false;
        AudioController.getInstance().stopAll();
    }
    @Override
    public void keyPressed(KeyEvent e){
        int keycode = e.getKeyCode();

        if(isJumpKey(keycode) && !keyDown){
            audioController.playJump();
            keyDown = true;
        }

        Command cmd = pressedCommands.get(keycode);
        if(cmd != null){
            cmd.execute();
        }
    }
    @Override 
    public  void keyReleased(KeyEvent e){
        int keyCode = e.getKeyCode();
        if (isJumpKey(keyCode)) {
            keyDown = false;
        }

        Command cmd = releasedCommands.get(keyCode);
        if (cmd != null) {
            cmd.execute();
        }
    }
}

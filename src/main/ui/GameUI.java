package ui;

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.List;
import java.util.Random;

/**
 * Class GameUI
 * Represents the graphical user interface of the Dragon Tamer Game.
 * Manages the game logic, user interactions, and map display.
 * Uses Java Swing for rendering UI components.
 */
public class GameUI extends JFrame {
    private static final String SAVE_FILE = "./data/gameSave.json";
    private static final int GRID_SIZE = 10;
    private GameMap gameMap;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private JPanel gamePanel;
    private JTextArea gameStatus;

    /**
     * Constructs the main game UI.
     * Requires: None
     * Modifies: this
     * Effects: Initializes the game components and UI elements.
     */
    public GameUI() {
        super("Dragon Tamer Game");
        initializeGame();
        initializeUIComponents();
        initializeButtons();
        initializeKeyboardListener();

        updateDisplay();
        setVisible(true);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                gameMap.printEventLog();
                System.exit(0);
            }
        });
    }

    /**
     * Initializes the game state and essential components.
     * Requires: None
     * Modifies: gameMap, jsonWriter, jsonReader
     * Effects: Sets up the game map and game entities.
     */
    private void initializeGame() {
        this.gameMap = new GameMap();
        this.jsonWriter = new JsonWriter(SAVE_FILE);
        this.jsonReader = new JsonReader(SAVE_FILE);

        gameMap.getTamer().setPosition(0, GRID_SIZE - 1);
        gameMap.getEmpire().setBattlePower(75);
    }

    /**
     * Initializes the UI components.
     * Requires: None
     * Modifies: this
     * Effects: Sets up the main game window and game map panel.
     */
    private void initializeUIComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLayout(new BorderLayout());

        gamePanel = new JPanel(new GridLayout(GRID_SIZE, GRID_SIZE));
        gamePanel.setBorder(BorderFactory.createTitledBorder("Game Map"));
        add(gamePanel, BorderLayout.CENTER);

        gameStatus = new JTextArea();
        gameStatus.setEditable(false);
        add(new JScrollPane(gameStatus), BorderLayout.SOUTH);

        setFocusable(true);
        requestFocus();
    }

    /**
     * Initializes the game control buttons.
     * Requires: None
     * Modifies: this
     * Effects: Creates and adds control buttons to the UI.
     */
    private void initializeButtons() {
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton addDragonButton = new JButton("Add Dragon");
        JButton removeDragonButton = new JButton("Remove Dragon");
        JButton viewCollectedButton = new JButton("View Collected Dragons");
        JButton viewRemainingButton = new JButton("View Remaining Dragons");
        JButton saveButton = new JButton("Save Game");
        JButton loadButton = new JButton("Load Game");

        addDragonButton.addActionListener(e -> addDragon());
        removeDragonButton.addActionListener(e -> removeDragon());
        viewCollectedButton.addActionListener(e -> viewCollectedDragons());
        viewRemainingButton.addActionListener(e -> viewRemainingDragons());
        saveButton.addActionListener(e -> saveGame());
        loadButton.addActionListener(e -> loadGame());

        buttonPanel.add(addDragonButton);
        buttonPanel.add(removeDragonButton);
        buttonPanel.add(viewCollectedButton);
        buttonPanel.add(viewRemainingButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
        add(buttonPanel, BorderLayout.NORTH);
    }

    /**
     * Initializes the keyboard listener for game controls.
     * Requires: None
     * Modifies: this
     * Effects: Registers key press events for movement and actions.
     */
    private void initializeKeyboardListener() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleMovement(e.getKeyCode());
            }
        });
    }

    /**
     * Handles the movement of the Tamer character.
     * Requires: keyCode is a valid KeyEvent code.
     * Modifies: gameMap
     * Effects: Updates Tamer's position and checks for interactions.
     */
    private void handleMovement(int keyCode) {
        int dx = 0;
        int dy = 0;
        switch (keyCode) {
            case KeyEvent.VK_UP:
                dy = -1;
                break;
            case KeyEvent.VK_DOWN:
                dy = 1;
                break;
            case KeyEvent.VK_LEFT:
                dx = -1;
                break;
            case KeyEvent.VK_RIGHT:
                dx = 1;
                break;
            default:
                return;
        }

        gameMap.getTamer().move(dx, dy);
        checkInteractions();
        updateDisplay();
    }

    /**
     * Checks for interactions between the Tamer and game entities.
     * Requires: None
     * Modifies: gameMap
     * Effects: Detects interactions with dragons, soldiers, and the empire.
     */
    private void checkInteractions() {
        int tamerX = gameMap.getTamer().getPosX();
        int tamerY = gameMap.getTamer().getPosY();

        checkDragonInteraction(tamerX, tamerY);
        checkSoldierInteraction(tamerX, tamerY);
        checkEmpireInteraction(tamerX, tamerY);
    }

    /**
     * Checks for interactions with dragons at the specified position.
     * Requires: tamerX and tamerY are within map bounds.
     * Modifies: gameMap
     * Effects: Summons the dragon if the Tamer interacts with one.
     */
    private boolean checkDragonInteraction(int tamerX, int tamerY) {
        for (Dragon dragon : gameMap.getDragons()) {
            if (!dragon.isSummoned() && dragon.getPosX() == tamerX && dragon.getPosY() == tamerY) {
                gameMap.getTamer().summonDragon(dragon);
                dragon.summon();
                showDragonInfo(dragon);
                updateDisplay();
                return true; // A dragon was collected
            }
        }
        return false; // No dragon was collected
    }

    /**
     * Displays information about a collected dragon.
     * Requires: dragon is not null.
     * Modifies: None
     * Effects: Shows a message dialog with the dragon's details.
     */
    private void showDragonInfo(Dragon dragon) {
        JOptionPane.showMessageDialog(this,
                "🔥 You collected a Dragon:\n"
                        + "Type: " + dragon.getType() + "\n"
                        + "Power: " + dragon.getPower() + "\n"
                        + "Position: (" + dragon.getPosX() + ", " + dragon.getPosY() + ")");
    }

    /**
     * Checks for interactions with soldiers at the specified position.
     * Requires: tamerX and tamerY are within map bounds.
     * Modifies: gameMap
     * Effects: Engages in battle if a soldier is encountered.
     */
    private void checkSoldierInteraction(int tamerX, int tamerY) {
        for (Soldier soldier : gameMap.getSoldiers()) {
            if (soldier.getPosX() == tamerX && soldier.getPosY() == tamerY) {
                handleSoldierEncounter(soldier);
            }
        }
    }

    /**
     * Handles the interaction when the Tamer encounters a soldier.
     * Requires: soldier is not null.
     * Modifies: gameMap
     * Effects: Determines the battle outcome and may end the game.
     */
    private void handleSoldierEncounter(Soldier soldier) {
        int tamerPower = gameMap.getTamer().getTotalPower();
        int soldierPower = soldier.getPower();

        JOptionPane.showMessageDialog(this, "⚔️ Encountered a Soldier! Power: " + soldierPower);

        if (tamerPower < soldierPower) {
            JOptionPane.showMessageDialog(this, "💀 Captured by the soldier! Game Over.");
            System.exit(0);
        } else {
            JOptionPane.showMessageDialog(this, "⚔️ You defeated the soldier!");
        }
    }

    /**
     * Checks for interactions with the empire at the specified position.
     * Requires: tamerX and tamerY are within map bounds.
     * Modifies: gameMap
     * Effects: Determines if the Tamer reaches the empire and checks win condition.
     */
    private void checkEmpireInteraction(int tamerX, int tamerY) {
        int empireX = GRID_SIZE - 1;
        int empireY = 0;

        if (tamerX == empireX && tamerY == empireY) {
            handleEmpireInteraction();
        }
    }

    /**
     * Handles the interaction when the Tamer reaches the empire.
     * Requires: None
     * Modifies: gameMap
     * Effects: Determines the game outcome based on power comparison.
     */
    private void handleEmpireInteraction() {
        int empirePower = gameMap.getEmpire().getBattlePower();
        int tamerPower = gameMap.getTamer().getTotalPower();

        if (tamerPower > empirePower) {
            JOptionPane.showMessageDialog(this, "🎉 You have conquered the Empire! You win!");
        } else {
            JOptionPane.showMessageDialog(this, "💀 Your power is too weak! Game Over.");
        }
        System.exit(0);
    }

    /**
     * Updates the visual representation of the game map.
     * Requires: None
     * Modifies: gamePanel, gameStatus
     * Effects: Refreshes the game map with current entity positions.
     */
    private void updateDisplay() {
        gamePanel.removeAll();
        gameStatus.setText("Tamer Power: " + gameMap.getTamer().getTotalPower() + "\n");

        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                JLabel cellLabel = createCellLabel();
                boolean occupied = updateCellContent(col, row, cellLabel);

                if (!occupied) {
                    cellLabel.setText("");
                }
                gamePanel.add(cellLabel);
            }
        }
        gamePanel.revalidate();
        gamePanel.repaint();
    }

    /**
     * Creates a label for a map cell.
     * Requires: None
     * Modifies: None
     * Effects: Returns a JLabel configured for map display.
     */
    private JLabel createCellLabel() {
        JLabel cellLabel = new JLabel("", SwingConstants.CENTER);
        cellLabel.setOpaque(true);
        cellLabel.setPreferredSize(new Dimension(50, 50));
        cellLabel.setBackground(Color.WHITE);
        cellLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        return cellLabel;
    }

    /**
     * Updates the content of a specific map cell.
     * Requires: col and row are within map bounds.
     * Modifies: cellLabel
     * Effects: Sets the cell's content and appearance.
     */
    private boolean updateCellContent(int col, int row, JLabel cellLabel) {
        if (updateTamerCell(col, row, cellLabel)) {
            return true;
        }
        if (updateEmpireCell(col, row, cellLabel)) {
            return true;
        }
        if (updateDragonCell(col, row, cellLabel)) {
            return true;
        }
        return updateSoldierCell(col, row, cellLabel);
    }

    /**
     * Updates the cell to represent the Tamer.
     * Requires: col and row are within map bounds.
     * Modifies: cellLabel
     * Effects: Sets the cell's appearance for the Tamer.
     */
    private boolean updateTamerCell(int col, int row, JLabel cellLabel) {
        if (col == gameMap.getTamer().getPosX() && row == gameMap.getTamer().getPosY()) {
            cellLabel.setText("T (" + gameMap.getTamer().getTotalPower() + ")");
            cellLabel.setBackground(Color.CYAN);
            return true;
        }
        return false;
    }

    /**
     * Updates the cell to represent the Empire.
     * Requires: col and row are within map bounds.
     * Modifies: cellLabel
     * Effects: Sets the cell's appearance for the Empire.
     */
    private boolean updateEmpireCell(int col, int row, JLabel cellLabel) {
        if (col == GRID_SIZE - 1 && row == 0) {
            cellLabel.setText("E (" + gameMap.getEmpire().getBattlePower() + ")");
            cellLabel.setBackground(Color.ORANGE);
            return true;
        }
        return false;
    }

    /**
     * Updates the cell to represent a Dragon.
     * Requires: col and row are within map bounds.
     * Modifies: cellLabel
     * Effects: Sets the cell's appearance for a Dragon.
     */
    private boolean updateDragonCell(int col, int row, JLabel cellLabel) {
        for (Dragon dragon : gameMap.getDragons()) {
            if (dragon.getPosX() == col && dragon.getPosY() == row) {
                if (dragon.isSummoned()) {
                    cellLabel.setText("Collected");
                    cellLabel.setBackground(Color.LIGHT_GRAY);
                } else {
                    cellLabel.setText("D (" + dragon.getPower() + ")");
                    cellLabel.setBackground(Color.GREEN);
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Updates the cell to represent a Soldier.
     * Requires: col and row are within map bounds.
     * Modifies: cellLabel
     * Effects: Sets the cell's appearance for a Soldier.
     */
    private boolean updateSoldierCell(int col, int row, JLabel cellLabel) {
        for (Soldier soldier : gameMap.getSoldiers()) {
            if (soldier.getPosX() == col && soldier.getPosY() == row) {
                cellLabel.setText("S (" + soldier.getPower() + ")");
                cellLabel.setBackground(Color.RED);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a new dragon to a random available position.
     * Requires: None
     * Modifies: gameMap
     * Effects: Creates and adds a new dragon to the game.
     */
    private void addDragon() {
        Random rand = new Random();
        int x;
        int y;
        do {
            x = rand.nextInt(GRID_SIZE);
            y = rand.nextInt(GRID_SIZE);
        } while (!isPositionAvailable(x, y));

        Dragon newDragon = new Dragon("Dragon" + (gameMap.getDragons().size() + 1));
        newDragon.setPosition(x, y);
        gameMap.addDragon(newDragon);

        JOptionPane.showMessageDialog(this, "✅ Added a new Dragon at (" + x + ", " + y + ")");
        updateDisplay();
        this.requestFocusInWindow();
    }

    /**
     * Removes the most recently added dragon.
     * Requires: There is at least one dragon present.
     * Modifies: gameMap
     * Effects: Removes the last dragon from the list.
     */
    private void removeDragon() {
        List<Dragon> dragons = gameMap.getDragons();
        if (dragons.isEmpty()) {
            JOptionPane.showMessageDialog(this, "❌ No dragons to remove.");
            return;
        }

        // 移除最后一个添加的龙
        Dragon removedDragon = dragons.get(dragons.size() - 1);
        gameMap.removeDragon(removedDragon); 
        JOptionPane.showMessageDialog(this, "❌ Removed Dragon: " + removedDragon.getType());
        updateDisplay();
        this.requestFocusInWindow();
    }

    /**
     * Displays the list of collected dragons.
     * Requires: None
     * Modifies: None
     * Effects: Shows a message dialog with details of collected dragons.
     */
    private void viewCollectedDragons() {
        List<Dragon> collected = gameMap.getTamer().getCollectedDragons();
        if (collected.isEmpty()) {
            JOptionPane.showMessageDialog(this, "❌ You haven't collected any dragons yet.");
            return;
        }

        StringBuilder sb = new StringBuilder("🐉 Collected Dragons:\n");
        for (Dragon d : collected) {
            sb.append("- ").append(d.getType())
                    .append(" | Power: ").append(d.getPower())
                    .append(" | Position: (").append(d.getPosX()).append(", ").append(d.getPosY()).append(")\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
        this.requestFocusInWindow();
    }

    /**
     * Saves the current game state to a file.
     * Requires: None
     * Modifies: File system
     * Effects: Writes the game state to a JSON file.
     */
    private void saveGame() {
        try {
            jsonWriter.open();
            jsonWriter.writeGameMap(gameMap);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "💾 Game saved successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "❌ Error saving game.");
        }
        this.requestFocusInWindow();
    }

    /**
     * Loads the game state from a file.
     * Requires: None
     * Modifies: gameMap
     * Effects: Restores the game state from a saved file.
     */
    private void loadGame() {
        try {
            gameMap = jsonReader.readGameMap();
            JOptionPane.showMessageDialog(this, "📂 Game loaded successfully!");
            updateDisplay();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "❌ Error loading game. Starting a new game.");
            gameMap = new GameMap();
            updateDisplay();
        }
        this.requestFocusInWindow();
    }

    /**
     * Checks if the given position is available for placement.
     * Requires: x and y are within map bounds.
     * Modifies: None
     * Effects: Returns true if the position is not occupied by any entity.
     */
    private boolean isPositionAvailable(int x, int y) {
        if (x == gameMap.getTamer().getPosX() && y == gameMap.getTamer().getPosY()) {
            return false;
        }

        for (Dragon dragon : gameMap.getDragons()) {
            if (dragon.getPosX() == x && dragon.getPosY() == y) {
                return false;
            }
        }

        for (Soldier soldier : gameMap.getSoldiers()) {
            if (soldier.getPosX() == x && soldier.getPosY() == y) {
                return false;
            }
        }

        return true;
    }

    /**
     * Displays the list of remaining dragons.
     * Requires: None
     * Modifies: None
     * Effects: Shows a message dialog with details of all remaining dragons.
     */
    private void viewRemainingDragons() {
        List<Dragon> remainingDragons = gameMap.getDragons();
        StringBuilder sb = new StringBuilder("🐉 Remaining Dragons on the Map:\n");

        boolean hasRemaining = false;
        for (Dragon d : remainingDragons) {
            if (!d.isSummoned()) {
                hasRemaining = true;
                sb.append("- ").append(d.getType())
                        .append(" | Power: ").append(d.getPower())
                        .append(" | Position: (").append(d.getPosX()).append(", ").append(d.getPosY()).append(")\n");
            }
        }

        if (!hasRemaining) {
            sb.append("No remaining dragons to collect.");
        }

        JOptionPane.showMessageDialog(this, sb.toString());
        updateDisplay(); 
        this.requestFocusInWindow();
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameUI::new);
    }
}

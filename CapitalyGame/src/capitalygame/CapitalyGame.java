/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package capitalygame;

import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author Totu-vostro-5640
 */
public class CapitalyGame {

    /**
     * @param args 
     */
    public static void main(String[] args) {
    // You can hardcode which test you want to run
    String configFile = "game_config1.txt";
    String diceFile   = "dice_rolls1.txt"; // or null if no dice file

    Game g = new Game();
    try {
        g.loadConfig(configFile);
        if (diceFile != null) g.loadDice(diceFile);
        g.run();
    } catch (InvalidGameConfigException | IOException e) {
        System.err.println("Error reading configuration: " + e.getMessage());
        System.exit(2);
    }
}
    
}

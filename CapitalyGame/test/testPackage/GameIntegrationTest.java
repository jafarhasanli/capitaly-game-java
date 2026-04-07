/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testPackage;

/**
 *
 * @author Totu-vostro-5640
 */
import capitalygame.*;
import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import static org.junit.Assert.*;

import java.io.File;
import java.io.FileWriter;

public class GameIntegrationTest {

    @Rule
    public TemporaryFolder tempFolder = new TemporaryFolder();

    @Test
    public void testGameLoadsValidConfig() throws Exception {
        File configFile = tempFolder.newFile("valid_config.txt");
        try (FileWriter writer = new FileWriter(configFile)) {
            writer.write("3\n");
            writer.write("PROPERTY\n");
            writer.write("SERVICE 500\n");
            writer.write("LUCKY 1000\n");
            writer.write("2\n");
            writer.write("Player1 GREEDY\n");
            writer.write("Player2 CAREFUL\n");
        }

        Game game = new Game();
        game.loadConfig(configFile.getAbsolutePath());
        assertNotNull("Game should be created successfully", game);
    }

    @Test(expected = InvalidGameConfigException.class)
    public void testGameThrowsExceptionOnInvalidConfig() throws Exception {
        File configFile = tempFolder.newFile("invalid_config.txt");
        try (FileWriter writer = new FileWriter(configFile)) {
            writer.write("-5\n");
            writer.write("PROPERTY\n");
        }

        Game game = new Game();
        game.loadConfig(configFile.getAbsolutePath());
    }

    @Test
    public void testGameWithDiceFile() throws Exception {
        File configFile = tempFolder.newFile("config.txt");
        File diceFile = tempFolder.newFile("dice.txt");
        
        try (FileWriter writer = new FileWriter(configFile)) {
            writer.write("3\nPROPERTY\nSERVICE 500\nLUCKY 1000\n");
            writer.write("2\nPlayer1 GREEDY\nPlayer2 CAREFUL\n");
        }
        
        try (FileWriter writer = new FileWriter(diceFile)) {
            writer.write("1\n2\n3\n4\n5\n6\n");
        }

        Game game = new Game();
        game.loadConfig(configFile.getAbsolutePath());
        game.loadDice(diceFile.getAbsolutePath());
        assertNotNull("Game should load successfully with dice file", game);
    }
}

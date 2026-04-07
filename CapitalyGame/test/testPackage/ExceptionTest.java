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
import org.junit.rules.ExpectedException;
import static org.junit.Assert.*;

import java.io.File;
import java.io.FileWriter;

public class ExceptionTest {

    @Rule
    public ExpectedException thrown = ExpectedException.none();

    // Test invalid game configurations
    @Test
    public void testInvalidNumberOfFields() throws Exception {
        File configFile = File.createTempFile("invalid_fields", ".txt");
        try (FileWriter writer = new FileWriter(configFile)) {
            writer.write("-3\n");  // Negative number of fields
            writer.write("PROPERTY\n");
        }

        Game game = new Game();
        thrown.expect(InvalidGameConfigException.class);
        thrown.expectMessage("Number of fields must be positive");
        game.loadConfig(configFile.getAbsolutePath());
    }

    @Test
    public void testZeroFields() throws Exception {
        File configFile = File.createTempFile("zero_fields", ".txt");
        try (FileWriter writer = new FileWriter(configFile)) {
            writer.write("0\n");  // Zero fields
        }

        Game game = new Game();
        thrown.expect(InvalidGameConfigException.class);
        thrown.expectMessage("Number of fields must be positive");
        game.loadConfig(configFile.getAbsolutePath());
    }

    @Test
    public void testInvalidFieldType() throws Exception {
        File configFile = File.createTempFile("invalid_field", ".txt");
        try (FileWriter writer = new FileWriter(configFile)) {
            writer.write("1\n");
            writer.write("INVALID_FIELD_TYPE\n");  // Unknown field type
        }

        Game game = new Game();
        thrown.expect(InvalidGameConfigException.class);
        thrown.expectMessage("Unknown field type");
        game.loadConfig(configFile.getAbsolutePath());
    }

    @Test
    public void testServiceFieldMissingAmount() throws Exception {
        File configFile = File.createTempFile("service_missing", ".txt");
        try (FileWriter writer = new FileWriter(configFile)) {
            writer.write("1\n");
            writer.write("SERVICE\n");  // Missing amount
        }

        Game game = new Game();
        thrown.expect(InvalidGameConfigException.class);
        thrown.expectMessage("SERVICE missing amount");
        game.loadConfig(configFile.getAbsolutePath());
    }

    @Test
    public void testLuckyFieldMissingAmount() throws Exception {
        File configFile = File.createTempFile("lucky_missing", ".txt");
        try (FileWriter writer = new FileWriter(configFile)) {
            writer.write("1\n");
            writer.write("LUCKY\n");  // Missing amount
        }

        Game game = new Game();
        thrown.expect(InvalidGameConfigException.class);
        thrown.expectMessage("LUCKY missing amount");
        game.loadConfig(configFile.getAbsolutePath());
    }

    @Test
    public void testNegativeServiceAmount() throws Exception {
        File configFile = File.createTempFile("negative_service", ".txt");
        try (FileWriter writer = new FileWriter(configFile)) {
            writer.write("1\n");
            writer.write("SERVICE -100\n");  // Negative amount
        }

        Game game = new Game();
        thrown.expect(InvalidGameConfigException.class);
        thrown.expectMessage("SERVICE amount must be non-negative");
        game.loadConfig(configFile.getAbsolutePath());
    }

    @Test
    public void testInvalidNumberOfPlayers() throws Exception {
        File configFile = File.createTempFile("invalid_players", ".txt");
        try (FileWriter writer = new FileWriter(configFile)) {
            writer.write("1\n");
            writer.write("PROPERTY\n");
            writer.write("-2\n");  // Negative number of players
        }

        Game game = new Game();
        thrown.expect(InvalidGameConfigException.class);
        thrown.expectMessage("Number of players must be positive");
        game.loadConfig(configFile.getAbsolutePath());
    }

    @Test
    public void testInvalidPlayerStrategy() throws Exception {
        File configFile = File.createTempFile("invalid_strategy", ".txt");
        try (FileWriter writer = new FileWriter(configFile)) {
            writer.write("1\n");
            writer.write("PROPERTY\n");
            writer.write("1\n");
            writer.write("Player1 INVALID_STRATEGY\n");  // Unknown strategy
        }

        Game game = new Game();
        thrown.expect(InvalidGameConfigException.class);
        thrown.expectMessage("Unknown strategy");
        game.loadConfig(configFile.getAbsolutePath());
    }

    @Test
    public void testInvalidDiceValue() throws Exception {
        File diceFile = File.createTempFile("invalid_dice", ".txt");
        try (FileWriter writer = new FileWriter(diceFile)) {
            writer.write("7\n");  // Dice value out of range
            writer.write("0\n");  // Dice value out of range
            writer.write("-1\n"); // Negative dice value
        }

        Game game = new Game();
        thrown.expect(InvalidGameConfigException.class);
        thrown.expectMessage("Dice values must be 1..6");
        game.loadDice(diceFile.getAbsolutePath());
    }

    @Test
    public void testNonNumericDiceValue() throws Exception {
        File diceFile = File.createTempFile("non_numeric_dice", ".txt");
        try (FileWriter writer = new FileWriter(diceFile)) {
            writer.write("abc\n");  // Non-numeric value
        }

        Game game = new Game();
        thrown.expect(InvalidGameConfigException.class);
        thrown.expectMessage("Invalid dice value");
        game.loadDice(diceFile.getAbsolutePath());
    }

    @Test
    public void testBuyPropertyAlreadyOwnedException() {
        Board board = new Board();
        Player player1 = new GreedyPlayer("Player1");
        Player player2 = new GreedyPlayer("Player2");
        PropertyField property = new PropertyField(0);
        board.addField(property);
        
        // Player1 buys the property
        player1.receive(PropertyField.PROPERTY_PRICE, board);
        player1.buyProperty(property);
        
        // Player2 tries to buy the same property - should throw exception
        thrown.expect(IllegalStateException.class);
        thrown.expectMessage("Property already owned");
        player2.buyProperty(property);
    }

    @Test
    public void testBuyPropertyInsufficientFundsException() {
        Board board = new Board();
        Player player = new GreedyPlayer("Player");
        PropertyField property = new PropertyField(0);
        board.addField(property);
        
        // Player has insufficient funds
        player.payToBank(9500, board); // Balance now 500
        
        thrown.expect(IllegalStateException.class);
        thrown.expectMessage("Insufficient funds to buy property");
        player.buyProperty(property);
    }

    @Test
    public void testBuildHouseNotOwnerException() {
        Board board = new Board();
        Player player1 = new GreedyPlayer("Player1");
        Player player2 = new GreedyPlayer("Player2");
        PropertyField property = new PropertyField(0);
        board.addField(property);
        
        // Player1 owns the property
        player1.receive(PropertyField.PROPERTY_PRICE, board);
        player1.buyProperty(property);
        
        // Player2 tries to build house - should throw exception
        thrown.expect(IllegalStateException.class);
        thrown.expectMessage("Not owner");
        player2.buildHouse(property);
    }

    @Test
    public void testBuildHouseAlreadyHasHouseException() {
        Board board = new Board();
        Player player = new GreedyPlayer("Player");
        PropertyField property = new PropertyField(0);
        board.addField(property);
        
        // Player buys property and builds house
        player.receive(PropertyField.PROPERTY_PRICE + PropertyField.HOUSE_PRICE, board);
        player.buyProperty(property);
        player.buildHouse(property);
        
        // Try to build house again - should throw exception
        thrown.expect(IllegalStateException.class);
        thrown.expectMessage("House already present");
        player.buildHouse(property);
    }

    

    @Test
    public void testEmptyConfigFile() throws Exception {
        File configFile = File.createTempFile("empty", ".txt");
        // File is empty
        
        Game game = new Game();
        thrown.expect(InvalidGameConfigException.class);
        game.loadConfig(configFile.getAbsolutePath());
    }

    @Test
    public void testIncompletePlayerDefinition() throws Exception {
        File configFile = File.createTempFile("incomplete_player", ".txt");
        try (FileWriter writer = new FileWriter(configFile)) {
            writer.write("1\n");
            writer.write("PROPERTY\n");
            writer.write("1\n");
            writer.write("Player1OnlyName\n");  // Missing strategy
        }

        Game game = new Game();
        thrown.expect(InvalidGameConfigException.class);
        thrown.expectMessage("Player line must be: <Name> <Strategy>");
        game.loadConfig(configFile.getAbsolutePath());
    }
}

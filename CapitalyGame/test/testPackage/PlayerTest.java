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
import static org.junit.Assert.*;
import java.util.*;

public class PlayerTest {

    @Test
    public void testGreedyPlayerBuysPropertyWhenHasMoney() {
        Board board = new Board();
        Player player = new GreedyPlayer("Greedy");
        PropertyField property = new PropertyField(0);
        board.addField(property);
        
        player.receive(PropertyField.PROPERTY_PRICE, board);
        boolean wantsToBuy = player.chooseToBuy(property);
        
        assertTrue("Greedy player should buy when has enough money", wantsToBuy);
    }

    @Test
    public void testGreedyPlayerDoesNotBuyWhenInsufficientFunds() {
        Board board = new Board();
        Player player = new GreedyPlayer("Greedy");
        PropertyField property = new PropertyField(0);
        board.addField(property);
        
        player.payToBank(9500, board);
        boolean wantsToBuy = player.chooseToBuy(property);
        
        assertFalse("Greedy player should not buy when insufficient funds", wantsToBuy);
    }

    @Test
    public void testCarefulPlayerBuysWhenPriceIsHalfOrLessOfBalance() {
        Board board = new Board();
        Player player = new CarefulPlayer("Careful");
        PropertyField property = new PropertyField(0);
        board.addField(property);
        
        player.receive(PropertyField.PROPERTY_PRICE, board);
        boolean wantsToBuy = player.chooseToBuy(property);
        
        assertTrue("Careful player should buy when price <= half balance", wantsToBuy);
    }

    @Test
    public void testTacticalPlayerAlternatesBuyDecisions() {
        Board board = new Board();
        Player player = new TacticalPlayer("Tactical");
        PropertyField property = new PropertyField(0);
        board.addField(property);
        
        player.receive(PropertyField.PROPERTY_PRICE, board);
        boolean firstDecision = player.chooseToBuy(property);
        boolean secondDecision = player.chooseToBuy(property);
        
        assertTrue("First decision should be true", firstDecision);
        assertFalse("Second decision should be false", secondDecision);
    }

    @Test
    public void testPlayerBuyPropertySuccess() {
        Board board = new Board();
        Player player = new GreedyPlayer("Test");
        PropertyField property = new PropertyField(0);
        board.addField(property);
        
        player.receive(PropertyField.PROPERTY_PRICE, board);
        player.buyProperty(property);
        
        assertEquals("Property should be owned by player", player, property.getOwner());
        assertEquals("Balance should be reduced by property price", 10000, player.getBalance());
    }

    @Test
    public void testPlayerBuyPropertyThrowsExceptionWhenAlreadyOwned() {
        Board board = new Board();
        Player player = new GreedyPlayer("Test");
        Player anotherPlayer = new GreedyPlayer("Another");
        PropertyField property = new PropertyField(0);
        board.addField(property);
        
        property.setOwner(anotherPlayer);
        
        try {
            player.buyProperty(property);
            fail("Should throw exception when property already owned");
        } catch (IllegalStateException e) {
            // Expected
        }
    }

    @Test
    public void testPlayerBankruptcy() {
        Board board = new Board();
        Player player = new GreedyPlayer("Test");
        PropertyField property = new PropertyField(0);
        board.addField(property);
        
        player.payToBank(9500, board);
        player.payToBank(1000, board);
        
        assertTrue("Player should be bankrupt", player.isBankrupt());
        assertTrue("Owned properties should be cleared", player.getOwnedProperties().isEmpty());
    }
}
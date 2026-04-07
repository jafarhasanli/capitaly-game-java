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

public class FieldTest {

    @Test
    public void testPropertyFieldOwnedByOtherPlayerTriggersRentPayment() {
        Board board = new Board();
        Player player = new GreedyPlayer("Player");
        Player owner = new GreedyPlayer("Owner");
        PropertyField property = new PropertyField(0);
        board.addField(property);
        board.addPlayer(player);
        board.addPlayer(owner);
        
        property.setOwner(owner);
        int initialBalance = player.getBalance();
        int ownerInitialBalance = owner.getBalance();
        
        property.landOn(player, board);
        
        assertEquals("Player should pay 500 rent", initialBalance - 500, player.getBalance());
        assertEquals("Owner should receive 500 rent", ownerInitialBalance + 500, owner.getBalance());
    }

    @Test
    public void testServiceFieldDeductsAmountFromPlayer() {
        Board board = new Board();
        Player player = new GreedyPlayer("Player");
        ServiceField service = new ServiceField(0, 500);
        board.addField(service);
        board.addPlayer(player);
        
        int initialBalance = player.getBalance();
        service.landOn(player, board);
        
        assertEquals("Player balance should be reduced by service amount", 
                    initialBalance - 500, player.getBalance());
    }

    @Test
    public void testLuckyFieldAddsAmountToPlayer() {
        Board board = new Board();
        Player player = new GreedyPlayer("Player");
        LuckyField lucky = new LuckyField(0, 1000);
        board.addField(lucky);
        board.addPlayer(player);
        
        int initialBalance = player.getBalance();
        lucky.landOn(player, board);
        
        assertEquals("Player balance should be increased by lucky amount", 
                    initialBalance + 1000, player.getBalance());
    }

    @Test
    public void testPropertyFieldWithHouseRent() {
        Board board = new Board();
        Player player = new GreedyPlayer("Player");
        Player owner = new GreedyPlayer("Owner");
        PropertyField property = new PropertyField(0);
        board.addField(property);
        board.addPlayer(player);
        board.addPlayer(owner);
        
        property.setOwner(owner);
        property.setHasHouse(true);
        int initialBalance = player.getBalance();
        
        property.landOn(player, board);
        
        assertEquals("Player should pay 2000 rent for property with house", 
                    initialBalance - 2000, player.getBalance());
    }
}
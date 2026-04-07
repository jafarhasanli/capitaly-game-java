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

public class FieldExceptionTest {

    @Test
    public void testPropertyFieldIndexValidation() {
        // Test that field index is properly handled
        PropertyField property = new PropertyField(5);
        assertEquals("Field index should be set correctly", 5, property.getIndex());
        
        ServiceField service = new ServiceField(0, 100);
        assertEquals("Service field index should be set correctly", 0, service.getIndex());
        
        LuckyField lucky = new LuckyField(10, 200);
        assertEquals("Lucky field index should be set correctly", 10, lucky.getIndex());
    }

    @Test
    public void testServiceFieldAmountValidation() {
        // Test service field with zero amount (edge case)
        ServiceField service = new ServiceField(0, 0);
        Board board = new Board();
        Player player = new GreedyPlayer("Player");
        board.addPlayer(player);
        
        int initialBalance = player.getBalance();
        service.landOn(player, board);
        
        // Balance should remain the same (pay 0)
        assertEquals("Balance should not change when paying 0", 
                     initialBalance, player.getBalance());
    }

    @Test
    public void testLuckyFieldAmountValidation() {
        // Test lucky field with zero amount (edge case)
        LuckyField lucky = new LuckyField(0, 0);
        Board board = new Board();
        Player player = new GreedyPlayer("Player");
        board.addPlayer(player);
        
        int initialBalance = player.getBalance();
        lucky.landOn(player, board);
        
        // Balance should remain the same (receive 0)
        assertEquals("Balance should not change when receiving 0", 
                     initialBalance, player.getBalance());
    }
}

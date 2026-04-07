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

public class BoardTest {

    @Test
    public void testBoardInitialization() {
        Board board = new Board();
        board.addField(new PropertyField(0));
        board.addField(new ServiceField(1, 500));
        board.addField(new LuckyField(2, 1000));
        
        assertEquals("Board should have 3 fields", 3, board.getSize());
        
        Field field0 = board.getField(0);
        assertTrue("Field 0 should be PropertyField", field0 instanceof PropertyField);
        
        Field field1 = board.getField(1);
        assertTrue("Field 1 should be ServiceField", field1 instanceof ServiceField);
        
        Field field2 = board.getField(2);
        assertTrue("Field 2 should be LuckyField", field2 instanceof LuckyField);
    }

    @Test
    public void testPlayerMovement() {
        Board board = new Board();
        board.addField(new PropertyField(0));
        board.addField(new PropertyField(1));
        board.addField(new PropertyField(2));
        Player player = new GreedyPlayer("Player");
        board.addPlayer(player);
        
        assertEquals("Player should start at position 0", 0, player.getPosition());
        player.move(2, board);
        assertEquals("Player should move to position 2", 2, player.getPosition());
    }

    @Test
    public void testPlayerMovementWrapsAround() {
        Board board = new Board();
        board.addField(new PropertyField(0));
        board.addField(new PropertyField(1));
        board.addField(new PropertyField(2));
        Player player = new GreedyPlayer("Player");
        board.addPlayer(player);
        
        player.move(2, board); // position 2
        player.move(2, board); // position 4 -> wraps to 1 (4 % 3 = 1)
        
        assertEquals("Player should wrap around board", 1, player.getPosition());
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitalygame;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Totu-vostro-5640
 */
public class Board {
    private final List<Field> fields = new ArrayList<>();
    private final List<Player> players = new ArrayList<>();
    private boolean verbose = true;

    public Board() {}

    /**
     * Add a field to the board.
     * @param 
     */
    public void addField(Field f) {
        fields.add(f);
    }

    /**
     * @return  
     */
    public int getSize() {
        return fields.size();
    }

    /**
     * Get field by index.
     * @param index 
     * @return 
     */
    public Field getField(int index) {
        return fields.get(index);
    }

    /**
     * Add a player to the board.
     * @param p 
     */
    public void addPlayer(Player p) {
        players.add(p);
    }

    /**
     * List of players (live view). Use foreach for iteration.
     * @return 
     */
    public List<Player> getPlayers() {
        return players;
    }

    /**
     * Prints messages if verbose.
     * @param s 
     */
    public void print(String s) {
        if (verbose) System.out.println(s);
    }

    /**
     * Set verbose output.
     * @param v 
     */
    public void setVerbose(boolean v) {
        verbose = v;
    }
}
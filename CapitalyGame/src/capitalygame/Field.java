/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitalygame;

/**
 *
 * @author Totu-vostro-5640
 */
public abstract class Field {
    protected final int index;

    /**
     * Constructs a field at a given index (position on board).
     * @param index position of field on the board (0-based)
     */
    public Field(int index) {
        this.index = index;
    }

    /**
     * What happens when a player lands on this field.
     * Implementations should update player's balance and/or ownership accordingly.
     * @param player  
     * @param board  
     */
    public abstract void landOn(Player player, Board board);

    /**
     * Short textual representation of the field.
     * @return  
     */
    public abstract String describe();

    /**
     * Returns the field index on the board.
     * @return  
     */
    public int getIndex() {
        return index;
    }
}

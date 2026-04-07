/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitalygame;

/**
 *
 * @author Totu-vostro-5640
 */
public class LuckyField extends Field {
    private final int amount;

    /**
     * Constructs a lucky field.
     * @param index  
     * @param amount  
     */
    public LuckyField(int index, int amount) {
        super(index);
        this.amount = amount;
    }

    /**
     * Adds amount to player's balance.
     * @param player  
     * @param board  
     */
    @Override
    public void landOn(Player player, Board board) {
        board.print(String.format("%s landed on Lucky[%d] and received %d from bank.", player.getName(), index, amount));
        player.receive(amount, board);
    }

    @Override
    public String describe() {
        return String.format("Lucky[%d] gain=%d", index, amount);
    }

    /**
     * @return  
     */
    public int getAmount() {
        return amount;
    }
}

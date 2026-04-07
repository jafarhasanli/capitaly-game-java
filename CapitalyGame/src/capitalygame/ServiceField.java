/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitalygame;

/**
 *
 * @author Totu-vostro-5640
 */
public class ServiceField extends Field {
    private final int amount;

    /**
     * Constructs a service field with given amount.
     * @param index  
     * @param amount  
     */
    public ServiceField(int index, int amount) {
        super(index);
        this.amount = amount;
    }

    /**
     * Deducts amount from player's balance and sends to bank (bank is not modeled, so money simply removed).
     * If player can't pay, they lose (handled by Player.payToBank).
     * @param player 
     * @param board  
     */
    @Override
    public void landOn(Player player, Board board) {
        board.print(String.format("%s landed on Service[%d] and must pay %d to bank.", player.getName(), index, amount));
        player.payToBank(amount, board);
    }

    @Override
    public String describe() {
        return String.format("Service[%d] pay=%d", index, amount);
    }

    /**
     * Returns the service cost.
     * @return  
     */
    public int getAmount() {
        return amount;
    }
}

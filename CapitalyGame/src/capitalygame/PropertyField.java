/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitalygame;

/**
 *
 * @author Totu-vostro-5640
 */
public class PropertyField extends Field {
    public static final int PROPERTY_PRICE = 1000;
    public static final int HOUSE_PRICE = 4000;
    private Player owner; // null if unowned
    private boolean hasHouse = false;

    /**
     * Constructs a property field at the given index.
     * @param index  
     */
    public PropertyField(int index) {
        super(index);
    }

    /**
     * When a player lands on a property:
     * - If unowned: ask the player's strategy whether to buy.
     * - If owned by the current player: ask whether to build a house (if none).
     * - If owned by another player: pay rent (500 without house, 2000 with house).
     *
     * This method consults the player's chooseToBuy / chooseToBuildHouse methods.
     *
     * @param player 
     * @param board  
     */
    @Override
    public void landOn(Player player, Board board) {
        if (owner == null) {
            // ask strategy whether to buy
            boolean wantsToBuy = player.chooseToBuy(this);
            if (wantsToBuy) {
                try {
                    player.buyProperty(this);
                } catch (IllegalStateException e) {
                    // buying failed due to funds or validation; just ignore
                    board.print(String.format("%s wanted to buy property %d but couldn't: %s",
                            player.getName(), index, e.getMessage()));
                }
            } else {
                board.print(player.getName() + " skipped buying property " + index + ".");
            }
        } else if (owner == player) {
            // possibility to build house if no house exists
            if (!hasHouse) {
                boolean wantsHouse = player.chooseToBuildHouse(this);
                if (wantsHouse) {
                    try {
                        player.buildHouse(this);
                    } catch (IllegalStateException e) {
                        board.print(String.format("%s wanted to build house on %d but couldn't: %s",
                                player.getName(), index, e.getMessage()));
                    }
                } else {
                    board.print(player.getName() + " skipped building house on " + index + ".");
                }
            } else {
                board.print(player.getName() + " landed on his own property " + index + " (has house).");
            }
        } else {
            // owned by another player -> pay rent
            int rent = hasHouse ? 2000 : 500;
            board.print(String.format("%s must pay %d to %s for landing on property %d.",
                    player.getName(), rent, owner.getName(), index));
            player.pay(rent, owner, board);
        }
    }

    /**
     * Gives ownership of this property to a player.
     * @param p  
     */
    public void setOwner(Player p) {
        this.owner = p;
    }

    /**
     * @return  
     */
    public Player getOwner() {
        return owner;
    }

    /**
     * Marks the property as having a house (or not).
     * @param hasHouse 
     */
    public void setHasHouse(boolean hasHouse) {
        this.hasHouse = hasHouse;
    }

    /**
     * @return  
     */
    public boolean hasHouse() {
        return hasHouse;
    }

    @Override
    public String describe() {
        String ownerName = (owner == null) ? "UNOWNED" : owner.getName();
        String house = hasHouse ? "HOUSE" : "no house";
        return String.format("Property[%d] owner=%s %s", index, ownerName, house);
    }
}
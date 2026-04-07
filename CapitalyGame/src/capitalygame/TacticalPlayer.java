/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitalygame;

/**
 *
 * @author Totu-vostro-5640
 */
public class TacticalPlayer extends Player {
    private boolean skipNextBuy = false;

    public TacticalPlayer(String name) {
        super(name);
    }

    @Override
    public boolean chooseToBuy(PropertyField property) {
        if (skipNextBuy) {
            skipNextBuy = false;
            return false;
        } else {
            skipNextBuy = true;
            return this.balance >= PropertyField.PROPERTY_PRICE;
        }
    }

    @Override
    public boolean chooseToBuildHouse(PropertyField property) {
        // treat building house as a 'chance to buy' as well: alternate behavior
        if (skipNextBuy) {
            skipNextBuy = false;
            return false;
        } else {
            skipNextBuy = true;
            return !property.hasHouse() && this.balance >= PropertyField.HOUSE_PRICE;
        }
    }
}

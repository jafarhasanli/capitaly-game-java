/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitalygame;

/**
 *
 * @author Totu-vostro-5640
 */
public class CarefulPlayer extends Player {

    public CarefulPlayer(String name) {
        super(name);
    }

    @Override
    public boolean chooseToBuy(PropertyField property) {
        return PropertyField.PROPERTY_PRICE <= (this.balance / 2);
    }

    @Override
    public boolean chooseToBuildHouse(PropertyField property) {
        // buying a house counts as a purchase; requires that house price <= half current balance
        return !property.hasHouse() && PropertyField.HOUSE_PRICE <= (this.balance / 2);
    }
}

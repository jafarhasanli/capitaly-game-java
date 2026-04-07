/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitalygame;

/**
 *
 * @author Totu-vostro-5640
 */
public class GreedyPlayer extends Player {

    public GreedyPlayer(String name) {
        super(name);
    }

    @Override
    public boolean chooseToBuy(PropertyField property) {
        // buys whenever he can afford the property
        return this.balance >= PropertyField.PROPERTY_PRICE;
    }

    @Override
    public boolean chooseToBuildHouse(PropertyField property) {
        // builds whenever he has money
        return !property.hasHouse() && this.balance >= PropertyField.HOUSE_PRICE;
    }
}

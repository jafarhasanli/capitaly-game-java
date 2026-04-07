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
public abstract class Player {
    protected final String name;
    protected int balance;
    protected int position = 0; // index on board
    protected boolean bankrupt = false;
    protected List<PropertyField> ownedProperties = new ArrayList<>();

    /**
     * Constructs a player with starting balance 10000.
     * @param name 
     */
    public Player(String name) {
        this.name = name;
        this.balance = 10000;
    }

    /**
     * Called when the player must decide whether to buy a property that's unowned.
     * @param property  
     * @return  
     */
    public abstract boolean chooseToBuy(PropertyField property);

    /**
     * Called when the player must decide whether to build a house on his own property (if available).
     * @param property  
     * @return  
     */
    public abstract boolean chooseToBuildHouse(PropertyField property);

    /**
     * Attempt to buy the given property. On success, reduces balance and sets owner.
     * Throws IllegalStateException if cannot buy due to insufficient funds or already owned.
     * @param p  
     */
    public void buyProperty(PropertyField p) {
        if (p.getOwner() != null) {
            throw new IllegalStateException("Property already owned");
        }
        if (balance < PropertyField.PROPERTY_PRICE) {
            throw new IllegalStateException("Insufficient funds to buy property");
        }
        this.balance -= PropertyField.PROPERTY_PRICE;
        p.setOwner(this);
        ownedProperties.add(p);
    }

    /**
     * Attempt to build a house on an owned property.
     * @param p  
     */
    public void buildHouse(PropertyField p) {
        if (p.getOwner() != this) throw new IllegalStateException("Not owner");
        if (p.hasHouse()) throw new IllegalStateException("House already present");
        if (balance < PropertyField.HOUSE_PRICE) throw new IllegalStateException("Insufficient funds for house");
        this.balance -= PropertyField.HOUSE_PRICE;
        p.setHasHouse(true);
    }

    /**
     * Move forward by steps (cyclical board) and trigger landOn of the destination field.
     * @param steps  
     * @param board  
     */
    public void move(int steps, Board board) {
        if (bankrupt) return;
        int size = board.getSize();
        position = (position + steps) % size;
        board.print(String.format("%s moves %d -> position %d", name, steps, position));
        Field f = board.getField(position);
        f.landOn(this, board);
    }

    /**
     * Payment to another player. If insufficient funds -> player loses (bankrupt).
     * @param amount 
     * @param to  
     * @param board  
     */
    public void pay(int amount, Player to, Board board) {
        if (bankrupt) return;
        if (balance >= amount) {
            balance -= amount;
            to.receive(amount, board);
            board.print(String.format("%s paid %d to %s. New balance: %d", name, amount, to.getName(), balance));
        } else {
            board.print(String.format("%s cannot pay %d and goes bankrupt!", name, amount));
            goBankrupt(board);
        }
    }

    /**
     * Pay amount to the bank (no recipient). If insufficient funds -> bankrupt.
     * @param amount  
     * @param board  
     */
    public void payToBank(int amount, Board board) {
        if (bankrupt) return;
        if (balance >= amount) {
            balance -= amount;
            board.print(String.format("%s paid %d to bank. New balance: %d", name, amount, balance));
        } else {
            board.print(String.format("%s cannot pay %d to bank and goes bankrupt!", name, amount));
            goBankrupt(board);
        }
    }

    /**
     * Receive money (from bank or other players).
     * @param amount  
     * @param board  
     */
    public void receive(int amount, Board board) {
        if (bankrupt) return;
        balance += amount;
        board.print(String.format("%s received %d. New balance: %d", name, amount, balance));
    }

    /**
     * Called when the player goes bankrupt. Releases ownership of properties (they become free).
     * @param board board for printing
     */
    public void goBankrupt(Board board) {
        bankrupt = true;
        // release properties
        for (PropertyField p : ownedProperties) {
            p.setOwner(null);
            p.setHasHouse(false);
        }
        ownedProperties.clear();
        board.print(name + " is removed from the game and their properties are freed.");
    }

    /**
     * @return  
     */
    public boolean isBankrupt() {
        return bankrupt;
    }

    /**
     * @return  
     */
    public String getName() {
        return name;
    }

    /**
     * @return  
     */
    public int getBalance() {
        return balance;
    }

    /**
     * Position on board (0-based)
     * @return  
     */
    public int getPosition() {
        return position;
    }

    /**
     * Returns a copy of the list of owned properties.
     * @return  
     */
    public List<PropertyField> getOwnedProperties() {
        return new ArrayList<>(ownedProperties);
    }

    @Override
    public String toString() {
        return String.format("%s [balance=%d, pos=%d, bankrupt=%b, props=%d]",
                name, balance, position, bankrupt, ownedProperties.size());
    }
}

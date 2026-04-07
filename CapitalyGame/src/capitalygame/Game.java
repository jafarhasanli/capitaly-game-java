/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitalygame;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;


/**
 *
 * @author Totu-vostro-5640
 */
public class Game {
    private final Board board = new Board();
    private final List<Integer> diceSequence = new ArrayList<>();
    private int diceIndex = 0;
    private final Random rng = new Random(0); // deterministic seed for reproducibility unless dice file provided

    

    /**
     * Loads board and players from configuration file.
     * Validates format and values; throws InvalidGameConfigException on errors.
     * @param filename  
     * @throws IOException  
     * @throws InvalidGameConfigException  
     */
    public void loadConfig(String filename) throws IOException, InvalidGameConfigException {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line = nextNonEmptyLine(br);
            if (line == null) throw new InvalidGameConfigException("Empty config file");
            int nFields;
            try {
                nFields = Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                throw new InvalidGameConfigException("Invalid number of fields: " + line);
            }
            if (nFields <= 0) throw new InvalidGameConfigException("Number of fields must be positive");
            for (int i = 0; i < nFields; ++i) {
                line = nextNonEmptyLine(br);
                if (line == null) throw new InvalidGameConfigException("Unexpected EOF while reading fields");
                String[] parts = line.trim().split("\\s+");
                if (parts[0].equalsIgnoreCase("PROPERTY")) {
                    board.addField(new PropertyField(i));
                } else if (parts[0].equalsIgnoreCase("SERVICE")) {
                    if (parts.length < 2) throw new InvalidGameConfigException("SERVICE missing amount at line: " + line);
                    int amt = parsePositiveInt(parts[1], "SERVICE amount");
                    board.addField(new ServiceField(i, amt));
                } else if (parts[0].equalsIgnoreCase("LUCKY")) {
                    if (parts.length < 2) throw new InvalidGameConfigException("LUCKY missing amount at line: " + line);
                    int amt = parsePositiveInt(parts[1], "LUCKY amount");
                    board.addField(new LuckyField(i, amt));
                } else {
                    throw new InvalidGameConfigException("Unknown field type: " + parts[0]);
                }
            }

            // players
            line = nextNonEmptyLine(br);
            if (line == null) throw new InvalidGameConfigException("Missing number of players");
            int nPlayers;
            try {
                nPlayers = Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                throw new InvalidGameConfigException("Invalid number of players: " + line);
            }
            if (nPlayers <= 0) throw new InvalidGameConfigException("Number of players must be positive");
            for (int i = 0; i < nPlayers; ++i) {
                line = nextNonEmptyLine(br);
                if (line == null) throw new InvalidGameConfigException("Unexpected EOF while reading players");
                String[] parts = line.trim().split("\\s+");
                if (parts.length < 2) throw new InvalidGameConfigException("Player line must be: <Name> <Strategy>");
                String name = parts[0];
                String strat = parts[1].toUpperCase();
                Player p;
                switch (strat) {
                    case "GREEDY": p = new GreedyPlayer(name); break;
                    case "CAREFUL": p = new CarefulPlayer(name); break;
                    case "TACTICAL": p = new TacticalPlayer(name); break;
                    default:
                        throw new InvalidGameConfigException("Unknown strategy: " + strat);
                }
                board.addPlayer(p);
            }
        }
    }

    private int parsePositiveInt(String s, String what) throws InvalidGameConfigException {
        try {
            int v = Integer.parseInt(s);
            if (v < 0) throw new InvalidGameConfigException(what + " must be non-negative");
            return v;
        } catch (NumberFormatException e) {
            throw new InvalidGameConfigException("Invalid integer for " + what + ": " + s);
        }
    }

    private String nextNonEmptyLine(BufferedReader br) throws IOException {
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.length() == 0) continue;
            if (line.startsWith("#")) continue; // allow comments
            return line;
        }
        return null;
    }

    /**
     * Loads dice sequence from a file (integers 1..6).
     * @param filename  
     * @throws IOException  
     * @throws InvalidGameConfigException 
     */
    public void loadDice(String filename) throws IOException, InvalidGameConfigException {
        try (Scanner sc = new Scanner(new FileReader(filename))) {
            while (sc.hasNext()) {
                String token = sc.next();
                try {
                    int v = Integer.parseInt(token);
                    if (v < 1 || v > 6) throw new InvalidGameConfigException("Dice values must be 1..6: " + v);
                    diceSequence.add(v);
                } catch (NumberFormatException e) {
                    throw new InvalidGameConfigException("Invalid dice value: " + token);
                }
            }
        }
        // if dice file empty that's allowed, we will fallback to random later
    }

    /**
     * Get next dice roll: if dice file provided use it sequentially; otherwise generate random 1..6.
     * @return  
     */
    private int nextDice() {
        if (diceIndex < diceSequence.size()) {
            return diceSequence.get(diceIndex++);
        } else {
            // produce deterministic pseudo-random rolls
            return 1 + rng.nextInt(6);
        }
    }

    /**
     * Runs the game until only one non-bankrupt player remains.
     * Prints the winner and final balances at the end.
     */
    
    public void run() {
        board.print("Starting game with " + board.getPlayers().size() + " players and " + board.getSize() + " fields.");
        int round = 0;
        List<Player> players = board.getPlayers();
        // main loop
        outer:
        while (true) {
            round++;
            board.print("=== Round " + round + " ===");
            for (Player p : new ArrayList<>(players)) { // copy to avoid concurrent modification
                if (p.isBankrupt()) continue;
                int roll = nextDice();
                p.move(roll, board);
                // check if player became bankrupt as a result
                // remove bankrupt players?
                int alive = 0;
                Player lastAlive = null;
                for (Player q : players) {
                    if (!q.isBankrupt()) {
                        alive++;
                        lastAlive = q;
                    }
                }
                if (alive <= 1) {
                    board.print("Game ends after round " + round);
                    if (alive == 1) {
                        board.print("Winner: " + lastAlive.getName());
                        printFinalState(lastAlive);
                    } else {
                        board.print("No winner (all players bankrupt).");
                    }
                    break outer;
                }
            }
            // safety: avoid infinite games — upper bound
            if (round > 10000) {
                board.print("Max rounds reached. Declaring richest non-bankrupt as winner.");
                Player best = null;
                for (Player p : players) if (!p.isBankrupt()) {
                    if (best == null || p.getBalance() > best.getBalance()) best = p;
                }
                if (best != null) {
                    board.print("Winner by richest: " + best.getName());
                    printFinalState(best);
                } else {
                    board.print("No winner (all bankrupt).");
                }
                break;
            }
        }
    }

    private void printFinalState(Player winner) {
        board.print("=== Final state for winner ===");
        board.print(String.format("%s balance=%d", winner.getName(), winner.getBalance()));
        if (winner.getOwnedProperties().isEmpty()) {
            board.print("Owned properties: none");
        } else {
            StringBuilder sb = new StringBuilder();
            for (PropertyField pf : winner.getOwnedProperties()) {
                sb.append(String.format("[%d house=%b] ", pf.getIndex(), pf.hasHouse()));
            }
            board.print("Owned properties: " + sb.toString());
        }
    }
}

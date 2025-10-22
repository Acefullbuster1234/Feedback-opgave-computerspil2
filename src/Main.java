
public class Main {
    public static void main(String[] args) {
        GameSystem system = new GameSystem(10,3);

        system.addGame(new Game(1, "Cave Diver 67", "Survival", 29.99));
        system.addGame(new Game(2, "Grand Theft Auto 7", "Open World", 109.99));
        system.addGame(new Game(3, "Minecraft", "Survival", 29.99));

        system.addPlayer(new Player(1, "John", 25, 690));
        system.addPlayer(new Player(2, "Karen", 67, 67));
        system.addPlayer(new Player(3, "Mikkel", 27, 850));

        System.out.println("=== ALLE SPIL ===");
        system.displayAllGames();

        System.out.println("\n=== ALLE SPILLERE ===");
        system.displayAllPlayers();

        System.out.println("\nOpdaterer John's score med +700.0");
        system.updatePlayerScore(1, 700.0);
        system.displayAllPlayers();

        System.out.println("\nFinder spil med id 3:");
        Game g = system.findGameById(3);
        if (g != null) {
            g.displayGameDetails();
        } else {
            System.out.println("Spillet kan ikke findes");
        }



        System.out.println("\nFinder player med id 3:");
        Player p = system.findPlayerById(3);
        if (p != null) {
            p.displayPlayerDetails();
        } else {
            System.out.println("Spiller kan ikke findes");
        }

        System.out.println("\nFinder top scoring player:");
        system.findTopScoringPlayer();




    }
}

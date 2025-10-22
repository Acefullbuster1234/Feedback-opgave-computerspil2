public class GameSystem {
    private Game[] games;
    private Player[] players;
    private int gameCount;
    private int playerCount;

    public GameSystem(int maxGames, int maxPlayers) {
        games = new Game[maxGames];
        players = new Player[maxPlayers];
        gameCount = 0;
        playerCount = 0;
    }

    public void addGame(Game Game) {
        if (gameCount < games.length) {
            this.games[gameCount++] = Game;
        }
    }

    public void addPlayer(Player Player) {
        if (playerCount < players.length) {
            this.players[playerCount++] = Player;
        }
    }

    public void displayAllGames() {
        for (int i = 0; i < gameCount; i++) {
            games[i].displayGameDetails();
        }
    }

    public void displayAllPlayers() {
        for (int i = 0; i < playerCount; i++) {
            players[i].displayPlayerDetails();
        }
    }

    public void updatePlayerScore(int playerId, double newScore) {
        for (int i = 0; i < playerCount; i++) {
            if (players[i].getPlayerId() == playerId) {
                players[i].updateScore(newScore);
                break;
            }
        }
    }


    public Game findGameById(int gameId) {
        for (Game game : games) {
            if (game.getGameId() == gameId) {
                return game;
            }
        }
        return null;
    }

    public Player findPlayerById(int playerId) {
        for (Player player : players) {
            if (player != null && player.getPlayerId() == playerId) {
                return player;
            }
        }
        return null;
    }

    public Player findTopScoringPlayer() {
        if (playerCount == 0) return null; {
            Player top = players[0];
            for (int i = 1; i < playerCount; i++) {
                if (players[i].getScore() > top.getScore()) {
                    top = players[i];
                }
            }
            top.displayPlayerDetails();
        }
        return null;
    }
}
//[Chorus: Johnny Gr4ves]
//You don’t believe in no fate, uh
//Every day diggin' a grave, uh
//Step in the pit with the snakes, uh
//City of dreams, city of gang
//You don’t believe in no fate, uh
//I might just dig up your grave, uh
//Step in the pit with the king, uh
//City of dreams, city of gang
//Gang, gang, gang, gang
//City of dreams, live in your grave
//You live in your grave
//City of dreams, city of gang
//Gang, gang, gang, gang
//City of dreams, live in your grave
//You live in your grave
//City of dreams, city of—
//
//[Verse 1: Johnny Gr4ves]
//Skully in the gullies, yuh
//Bully in the boroughs, uh
//Finna take your money, yuh
//That ice too 'cause we thorough, ooh
//We too thermal, pack that heat
//We too ghetto, run the streets
//Read that memo, live that creed
//All I need is greed to green
//Read it and weep, countin' them sheep
//Using the silence, put you to sleep
//Baggin' the beef, taggin' the roof, pop the meduse
//Rockin' the loot, back on the route
//Back in the, back in the, back in the booth
//Knock out your tooth
//Do it for truce, do it for trees
//Do it for me, I do it for gang
//See upcoming rap shows
//Get tickets for your favorite artists
//You might also like
//Forgot About Dre
//Dr. Dre
//WELCOME2DTQ
//Hev Abi
//Jingle Bells
//Christmas Songs
//[Chorus: Johnny Gr4ves]
//You don’t believe in no fate, uh
//Every day diggin' a grave, uh
//Step in the pit with the snakes, uh
//City of dreams, city of gang
//You don’t believe in no fate, uh
//I might just dig up your grave, uh
//Step in the pit with the king, uh
//City of dreams, city of gang
//Gang, gang, gang, gang
//City of dreams, live in your grave
//You live in your grave
//City of dreams, city of gang
//Gang, gang, gang, gang
//City of dreams, live in your grave
//You live in your grave
//City of dreams, city of—
//
//[Verse 2: Johnny Gr4ves]
//They say I’m insidious, bitch you hideous
//Fuck this city up good
//One scrape from the grittiest, still delirious
//Fuck this city, my hood
//My slum, my turf, my block, my woods
//My wrists, my back, my gats, they strapped
//All black, all trap
//Tatted myself for the rats
//Never forgettin' the past
//Live with the blast
//Popping them off as I go
//See you in hell, chopper it blow, blaow
//I don’t do it for the money
//I just do it for your heads
//One by one, they keep it runnin'
//Slip up or trip and you’re dead (Gang, gang, gang)
//[Chorus: Johnny Gr4ves]
//You don’t believe in no fate, uh
//Every day diggin' a grave, uh
//Step in the pit with the snakes, uh
//City of dreams, city of gang
//You don’t believe in no fate, uh
//I might just dig up your grave, uh
//Step in the pit with the king, uh
//City of dreams, city of gang
//Gang, gang, gang, gang
//City of dreams, live in your Grave
//You live in your grave
//City of dreams, city of gang
//Gang, gang, gang, gang
//City of dreams, live in your grave
//You live in your grave
//City of dreams, city of gang
//
//[Outro: Johnny Gr4ves]
//Gang, gang
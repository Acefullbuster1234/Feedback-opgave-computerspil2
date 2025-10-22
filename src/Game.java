public class Game {

    private int gameId;
    private String title;
    private String genre;
    private double price;
    //------------------------------------------------------------------------------------------------------------------
    // This is our single constructor, it needs 4 attributes to create an object otherwise it will not work.
    public Game (int gameId, String title, String genre, double price){
        this.gameId = gameId;
        this.title = title;
        this.genre = genre;
        this.price = price;
    }
    //------------------------------------------------------------------------------------------------------------------
    //Here we have setters and getters for the various attributes.
    //They are for displaying/changing the values within a created object.
    public int getGameId(){
        return this.gameId;
    }
    public void setGameId(int gameId){
        this.gameId = gameId;
    }
    public String getTitle(){
        return this.title;
    }
    public void setTitle(String title){
        this.title = title;
    }
    public String getGenre(){
        return this.genre;
    }
    public void setGenre(String genre){
        this.genre = genre;
    }
    public double getPrice(){
        return this.price;
    }
    public void setPrice(double price){
        this.price = price;
    }
    //------------------------------------------------------------------------------------------------------------------
    //Here we have a simple "print" method that can be called to display all details of a created object
    public void displayGameDetails(){
        System.out.println("----------------------");
        System.out.println("Game ID: " + gameId);
        System.out.println("Title: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Price: " + price);
    }

}
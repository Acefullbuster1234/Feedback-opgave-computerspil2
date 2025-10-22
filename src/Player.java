public class Player {
    private int playerId;
    private String name;
    private int age;
    private double score;
    // Constructor under here ------------------------------------------------------------------------------------------
    public Player(int playerId, String name, int age, double score) {
        this.playerId = playerId;
        this.name = name;
        this.age = age;
        this.score = score;
    }
    // Setter og getter under here -------------------------------------------------------------------------------------
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }
    public int getPlayerId() {
        return playerId;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getAge() {
        return age;
    }
    public void setScore(double score) {
        this.score = score;
    }
    public double getScore() {
        return score;
    }
    // DisplayPlayerDetails method -------------------------------------------------------------------------------------
    public void displayPlayerDetails() {
        System.out.println("----------------------");
        System.out.println("Player ID: " + playerId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Score: " + score);
    }
    // updateScore method ----------------------------------------------------------------------------------------------
    public void updateScore(double newScore) {
        score = score + newScore;
    }
}
package Methods.Assignment1;

public class CricketScore {
   String playerName;
   String teamName;
   int runsScored;
   int ballsFaced;
   double strikeRate;

   void setPlayerDetails(String playerName, String teamName) {
      this.playerName = playerName;
      this.teamName = teamName;
      System.out.println("Player Name: " + playerName);
      System.out.println("Team Name: " + teamName);
   }

   int getRunsScored() {
      this.runsScored = 95;
      return this.runsScored;
   }

   double calcStrikeRate(int ballsFaced) {
      this.ballsFaced = ballsFaced;
      this.strikeRate = (double)(this.runsScored * 100) / (double)ballsFaced;
      return this.strikeRate;
   }

   void dispDetails() {
      System.out.println("Runs Scored: " + this.runsScored);
      System.out.println("Balls Faced: " + this.ballsFaced);
   }

   public static void main(String[] args) {
      CricketScore cricketScore = new CricketScore();
      cricketScore.setPlayerDetails("Rohit", "India");
      cricketScore.getRunsScored();
      cricketScore.calcStrikeRate(40);
      cricketScore.dispDetails();
      System.out.println("Strike Rate: " + cricketScore.strikeRate);
   }
}

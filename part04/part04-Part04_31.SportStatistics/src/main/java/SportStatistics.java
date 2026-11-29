
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("File:");
        String fileName = scan.nextLine();
        
        System.out.println("Team:");
        String teamName = scan.nextLine();
        
        int numberOfGames = 0;
        int wins = 0;
        int loses = 0;
        try (Scanner scanner = new Scanner(Paths.get(fileName))) {
            while(scanner.hasNextLine()) {
                String[] parts = (scanner.nextLine().split(","));
                if (parts[0].equals(teamName) || parts[1].equals(teamName)) {
                    ++numberOfGames;
                    
                    if (parts[0].equals(teamName)) {
                        if (Integer.valueOf(parts[2]) > Integer.valueOf(parts[3])) {
                            ++wins;
                        } else {
                            ++loses;
                        }
                    } else if(parts[1].equals(teamName)){
                        if (Integer.valueOf(parts[2]) > Integer.valueOf(parts[3])) {
                            ++loses;
                        } else {
                            ++wins;
                        }
                    }
                }
            }
        } catch (Exception e) {
        }
        
        System.out.println("Games: " + numberOfGames);
        System.out.println("Wins: " + wins);
        System.out.println("Losses: " + loses);
    }

}

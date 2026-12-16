import java.util.Scanner;
public class journey {
    private String date;
    private int duration;
    private int distance;
    private String startingTime;
    public journey(){
        Scanner input = new Scanner (System.in);
        System.out.print("Enter date (dd/mm) : ");
        this.date = input.nextLine();
        System.out.print("Enter duration (in minutes) : ");
        this.duration = Integer.parseInt(input.nextLine());
        System.out.print("Enter distance (in KM) : ");
        this.distance = Integer.parseInt(input.nextLine());
        System.out.print("Enter starting time : ");
        this.startingTime  = input.nextLine();
    }
    public journey(String date, int duration, int distance, String startingTime) {
        this.date = date;
        this.duration = duration;
        this.distance = distance;
        this.startingTime = startingTime;
    }
}
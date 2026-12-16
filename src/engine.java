import java.util.Scanner;
public class engine implements engine_Interface{
    Scanner input = new Scanner(System.in);
    private String ID;
    private String type;
    private int distance;
    public engine(){
        this.ID = null;
        this.type = null;
        this.distance = 0;
    }
    public engine(String ID, String type, int distance){
        this.ID = ID;
        this.type = type;
        this.distance = distance;
    }
    public String getID() {return ID;}
    public void setID() {
        System.out.print("Enter engine's ID : ");
        this.ID = input.nextLine();
    }
    public String getType() {return type;}
    public void setType() {
        System.out.print("Enter engine's type : ");
        this.type = input.nextLine();
    }
    public int getDistance() {return distance;}
    public void setDistance() {
        System.out.print("Enter engine's distance : ");
        this.distance = input.nextInt();
    }
    public void maintenance(){
        if (100000>this.distance & this.distance>=20000)
            System.out.println("The engine with following ID: "+this.ID+ " needs to change oil");
        else if (this.distance>=100000)
            System.out.println("The engine with following ID: "+this.ID+ " needs maintenance");
        else
            System.out.println("The engine with following ID: "+this.ID+ " is in full operation");
    }
}
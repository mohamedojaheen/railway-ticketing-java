import java.util.Scanner;
public class golden_clients extends clients implements golden_client_Interface{
    Scanner input =new Scanner(System.in);
    private double total_Km_traveled;
    private int total_Number_of_travels;
    private String preferd_Station;
    private String Birth_day;
    private boolean golden;
    ticket ticket1 = new ticket();
    public golden_clients(ticket t){
        this.ticket1 = t;
        this.setAge(t.client1.getAge());
        this.setName(t.client1.getName());
        this.setAddress(t.client1.getAddress());
        this.setPensioner_filed(t.client1.getPensioner_filed());
    }
    public void setBirthday(String birthday){this.Birth_day = birthday;}
    public double getTotal_Km_traveled() {return this.total_Km_traveled;}
    public void setTotal_Km_traveled(double total_Km_traveled) {this.total_Km_traveled = total_Km_traveled;}
    public void setPreferd_Station(String preferd_Station) {this.preferd_Station = preferd_Station;}
    public void setTotal_Number_of_travels(int total_Number_of_travels) {this.total_Number_of_travels = total_Number_of_travels;}
    public void setBirth_day(){
        System.out.println("Hello "+super.getName()+", Please enter your birthday (dd/mm) : ");
        String g= input.nextLine();
        this.Birth_day = g;
    }
    //public void setTotal_Number_of_travels_and_KM() {
     //   System.out.println("Please "+super.getName()+", Enter your total Km traveled : ");
      //  this.total_Km_traveled = Double.parseDouble(input.nextLine());
       // System.out.println("Please "+super.getName()+", Enter your total numbers of travels : ");
       // this.total_Number_of_travels =Integer.parseInt(input.nextLine());
        //if (this.total_Km_traveled > 100000 || this.total_Number_of_travels > 50){
        //    this.golden=true;
        //}
    //}
    public String getBirth_day() {return this.Birth_day;}
    public void setPreferd_Station() {
        System.out.println("Please "+super.getName()+", Enter your preferred station : ");
        String h = input.nextLine();
        this.preferd_Station = h;
    }
    public String getPreferd_Station(){return this.preferd_Station;}
    public void calculate_discount(){
        switch (ticket1.getclass()) {
            case "first":
            case "First":
                ticket1.setPrice(300);
                break;
            case "second":
            case "Second":
                ticket1.setPrice(200);
                break;
            case "third":
            case "Third":
                ticket1.setPrice(100);
                break;
        }

        if(golden){
            ticket1.setFinal_price(ticket1.getPrice()*0.8);
            if(this.getBirth_day().equals(ticket1.getDate())){
                ticket1.setFinal_price(0);
                System.out.println("Congratulation "+super.getName()+", you will get a free ticket " +
                    "it's your lucky day (your birthday) "+super.getName());
                System.out.println(super.getName()+", your ticket's price is "+0+"$");
            }
            else if(ticket1.getDistination().equals(getPreferd_Station()) && ticket1.client1.getPensioner_filed() && super.getAge()>70){
                ticket1.setFinal_price((ticket1.getPrice()*0.5*0.5*0.8));
                System.out.println(super.getName()+", your ticket's price is "+ticket1.getFinal_price()+"$");
            }
            else if((ticket1.getDistination().equals(getPreferd_Station()) || super.getAge()>70) && ticket1.client1.getPensioner_filed()){
                ticket1.setFinal_price((ticket1.getPrice()*0.5*0.8));
                System.out.println(super.getName()+", your ticket's price is "+ticket1.getFinal_price()+"$");
            }
            else if(ticket1.getDistination().equals(getPreferd_Station()) &&super.getAge()>70){
                ticket1.setFinal_price((ticket1.getPrice()*0.5*0.5));
                System.out.println(super.getName()+", your ticket's price is "+ticket1.getFinal_price()+"$");
            }
            else if(ticket1.getDistination().equals(getPreferd_Station()) || super.getAge()>70){
                ticket1.setFinal_price((ticket1.getPrice()*0.5));
                System.out.println(super.getName()+", your ticket's price is "+ticket1.getFinal_price()+"$");
            }
            else if(ticket1.client1.getPensioner_filed()){
                ticket1.setFinal_price((ticket1.getPrice()*0.8));
                System.out.println(super.getName()+", your ticket's price is "+ticket1.getFinal_price()+"$");
            }
            else
                System.out.println(super.getName()+", your ticket's price is "+ticket1.getFinal_price()+"$");
        }
        else
            System.out.println(super.getName()+", you are not a golden client");
    }
    public boolean isGolden() {return this.golden;}
    public void updateGoldenStatus(){
        this.golden = this.total_Km_traveled > 100000 || this.total_Number_of_travels > 50;
    }
    public int getTotal_Number_of_travels() {return this.total_Number_of_travels;}
    public void setTotal_Number_of_travels_and_KM() {
        System.out.println("Please "+super.getName()+", Enter your total Km traveled : ");
        this.total_Km_traveled = Double.parseDouble(input.nextLine());
        System.out.println("Please "+super.getName()+", Enter your total numbers of travels : ");
        this.total_Number_of_travels =Integer.parseInt(input.nextLine());
        if (this.total_Km_traveled > 100000 || this.total_Number_of_travels > 50){
            this.golden=true;
        }
    }
}
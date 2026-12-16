import java.util.Scanner;
public class ticket {
    Scanner input = new Scanner(System.in);
    clients client1 = new clients();
    private int price ;
    private String date;
    private String Class;
    private int train_number;
    private String starting_station;
    private String distination;
    private double final_price;
    private int addition_price;
    private double travell_distace;
    public int getTrain_number() {return this.train_number;}
    public String getclass() {return this.Class;}
    public void setTrain_number(int train_number) {this.train_number = train_number;}
    public void setclass(String Class){this.Class = Class;}
    public String getStarting_station() {return starting_station;}
    public void setStarting_station(String starting_station) {this.starting_station = starting_station;}
    public String getDistination() {return distination;}
    public void setDistination(String distination) {this.distination = distination;}
    public double getFinal_price() {return final_price;}
    public void setFinal_price(double final_price) {this.final_price = final_price;}
    public void setPrice(int price){this.price = price;}
    public int getPrice() {return price;}
    public String getDate() {return date;}
    public void setDate(String date) {this.date = date;}
    public void set_Class() {
        System.out.print("please enter your price : ");
        this.price =input.nextInt();
        if (price<100)
            System.out.println("sorry but the price that you entered is invalid," +
                    " the lowest ticket price we offer is 100$, please increase the price");
        else{

            if (price<200){
                System.out.println(this.price+" gets you a third class ticket");
                if(price!=100){
                    int addition_price=price-100;
                    System.out.println("your remainder = "+addition_price);
                    }
                }
            else if(price<300) {
                System.out.println(this.price+" gets you a second class ticket");
                if (price!=200) {
                    int addition_price = price - 200;
                    System.out.println("your remainder = " + addition_price);
                }
            }
            else {
                System.out.println(this.price+" gets you a first class ticket");
                if (price!=300) {
                    //the price that is not used
                    addition_price=price-300;
                    final_price = price - addition_price ;
                    System.out.println(client1.getName()+"your remainder = "+addition_price);
                }
            }
        }
    }
    public ticket() {
        this.client1 = new clients();
        this.price = 0;
        this.date = null;
        this.Class = null;
        this.train_number = 0;
        this.starting_station = null;
        this.distination = null;
        this.final_price = 0;
        this.addition_price = 0;
        this.travell_distace = 0;
    }
    public ticket(clients client1, String date,int price, String Class,
                  int train_number,
                  String starting_station, String distination,
                  double travell_distace){
        this.client1 = client1;
        this.price = price;
        this.date = date;
        this.Class = Class;
        this.train_number = train_number;
        this.starting_station = starting_station;
        this.distination = distination;
        this.travell_distace = travell_distace;
    }
    public String get_Class(){
        if(this.Class != null){
            if(this.Class.equals("first") || this.Class.equals("First"))
                return "you are in first class and these are the available services:" +
                        "\n(WiFi, drinks, meals & screens)";
             else if (this.Class.equals("second") || this.Class.equals("Second"))
                return "you are in second class and these are the available services:" +
                        "\n(WiFi, drinks & meals)";
             else if (this.Class.equals("third") || this.Class.equals("Third"))
                return "you are in third class and these are the available services:" +
                        "\n(drinks & meals)";
            else
                return "invalid class";
        }
        else{
            switch (this.price) {
                case 100:
                    return "you are in the third class and the available services are (meals and drinks)";
                case 200:
                    return "you are in second clas and the available services are (WiFi, meals and drinks)";
                case 300:
                    return "you are in first class and all services are available including (WiFi, meals, drinks and screens)";
                default:
                    return "no class selected";
            }
        }
    }
    public double get_travell_distace(){
        System.out.print("Please enter your destination : ");
        String distination = input.nextLine();
        switch(distination) {
            case "moscow":
                travell_distace=20.000;
                break;
            case "london":
                travell_distace=120.000;
                break;
            case "berlin":
                travell_distace=90.000;
                break;
        }
        return travell_distace;
    }
    public String toString(){
        return "client's name : "+client1.getName()
                +"\nclient's ID : "+client1.getId()
                +"\nclient's age : "+client1.getAge()
                +"\nclient's address : "+client1.getAddress()
                +"\nclient's pensioner states : "+client1.getPensioner_filed()
                +"\ntrain number : "+this.getTrain_number()
                +"\ndestination : "+this.getDistination()
                +"\nstarting station : "+this.getStarting_station()
                +"\ndate : "+this.getDate()
                +"\nticket class : "+this.getclass()
                +"\nfinal price : "+this.getFinal_price()+"$"
                +"\n---------------------------------------\n";
    }
    public void getFinalPrice(){
        if(this.price == 0){
            switch (this.Class){
                case "First":
                    this.setPrice(300);
                    break;
                case "Second":
                    this.setPrice(200);
                    break;
                case "Third":
                    this.setPrice(100);
                    break;
            }
        }
        this.final_price = this.price;  // discounts apply to the class price
        System.out.println("Hello "+ client1.getName()+ " thanks for using our platform");
        if( client1.getPensioner_filed() && client1.getAge()>70 ) {
            this.setFinal_price(this.getFinal_price()*0.3);
            System.out.println(client1.getName()+" your final total price of ticket after the "+
                    "70% discount = " + this.getFinal_price()+"$");
        } else if (client1.getAge()>70) {
            this.setFinal_price(this.getFinal_price()*0.5);
            System.out.println(client1.getName()+" your final total price of ticket after the "+
                    "50% discount = " + this.getFinal_price()+"$");
        } else if(client1.getPensioner_filed()) {
            this.setFinal_price(this.getFinal_price()*0.8);
            System.out.println(client1.getName()+" your final total price of ticket after discount the "+
                    "20% discount = " + this.getPrice()*0.8+"$");
        } else {
            System.out.println(client1.getName()+" your final total price of the ticket " +
                    " = " + this.getFinal_price()+"$");
        }
    }
    public void reset_date(){
        System.out.println("enter the property you wan to change it");
        this.date = input.nextLine();
    }
    public void reset_price(){
        System.out.println("enter the property you wan to change it");
        this.price = input.nextInt();
        this.get_Class();
    }
    public void reset_class(){
        System.out.println("enter the property you wan to change it");
        this.Class = input.nextLine();
        set_Class();
    }
}

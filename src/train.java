public class train implements trainInterface{
    private boolean Wifi;
    private boolean meal;
    private boolean drink;
    private boolean screens;
    private String driver;
    private int number;
    private int speed;
    private String type;
    engine Engine1 ;
    ticket Ticket1 ;
    public train(String driver,int speed, String type,
                  engine engine11, ticket ticket11) {
        this.driver = driver;
        this.number = ticket11.getTrain_number();
        this.speed = speed;
        this.type = type;
        this.Engine1 = engine11;
        this.Ticket1 = ticket11;
        if (ticket11.getclass().equals("first") || ticket11.getclass().equals("First")){
            this.Wifi = true;
            this.screens = true;
            this.drink = true;
            this.meal = true;
        }if (ticket11.getclass().equals("second") || ticket11.getclass().equals("Second")){
            this.Wifi = true;
            this.screens = false;
            this.drink = true;
            this.meal = true;
        }if (ticket11.getclass().equals("third") || ticket11.getclass().equals("Third")){
            this.Wifi = false;
            this.screens = false;
            this.drink = true;
            this.meal = true;
        }
    }
    public train() {
        this.driver = null;
        this.number = 0;
        this.speed = 0;
        this.type = null;
        engine Engine1 = null;
        this.Wifi = false;
        this.drink = false;
        this.meal = false;
        this.screens = false;
    }
    public int getNumber() {return number;}
    public void setNumber(int number) {this.number = number;}
    public int getSpeed() {return speed;}
    public void setSpeed(int speed) {this.speed = speed;}
    public String getType() {return type;}
    public void setType(String type) {this.type = type;}
    public boolean isScreens() {return screens;}
    public void setScreens(boolean screens) {this.screens = screens;}
    public boolean isWifi() {return Wifi;}
    public void setWifi(boolean wifi) {Wifi = wifi;}
    public boolean isMeal() {return meal;}
    public void setMeal(boolean meal) {this.meal = meal;}
    public boolean isDrink() {return drink;}
    public void setDrink(boolean drink) {this.drink = drink;}
    public String get_driver() {return this.driver;}
    public void set_driver(String driver){this.driver = driver;}
    public void display_driver(){
        System.out.println("The station has the driver for this travel is "+get_driver());
    }
    public void display_Set_of_services() {
        if (Ticket1.get_Class() == "third class")
            System.out.println(Ticket1.client1.getName()+" your services that allowed after determine your class is (meals and drinks)");
        else if (Ticket1.get_Class() == "second class")
            System.out.println(Ticket1.client1.getName()+" your services that allowed after determine your class is (WiFi, meals and drinks)");
        else if (Ticket1.get_Class() == "first class")
            System.out.println(Ticket1.client1.getName()+" all services are available to you (WiFi, meals, drinks and screens)");
    }

}
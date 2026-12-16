import java.util.Scanner;
public class clients{
    Scanner input =new Scanner(System.in);
    private int id;
    private String name ;
    private double age ;
    private String address;
    private boolean pensioner_filed;
    public clients(int id, String name, double age, String address,
                   boolean pensioner_filed){
        this.id = id;
        this.name = name;
        this.age = age;
        this.address = address;
        this.pensioner_filed = pensioner_filed;
    }
    public clients(){
        this.id = 0;
        this.name = null;
        this.age = 0;
        this.address = null;
        this.pensioner_filed = false;
    }
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public void setId(int id){this.id = id;}
    public int getId() {return id;}
    public double getAge() {return age;}
    public void setAge(double age) {this.age = age;}
    public String getAddress() {return address;}
    public void setAddress(String address) {this.address = address;}
    public boolean getPensioner_filed() {return this.pensioner_filed;}
    public void setPensioner_filed(boolean b) {this.pensioner_filed = b;}
    public void set_id() {
        System.out.println("please enter your correct id");
        int correct_id =input.nextInt();
        setId(correct_id);
    }
    public void set_name() {
        System.out.println("please enter your correct name ");
        String correct_name =input.nextLine();
        setName(correct_name);
    }
    public void set_age() {
        System.out.println("please enter your correct age ");
        double correct_age  =input.nextDouble();
        setAge(correct_age);
    }
}
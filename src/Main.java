import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JPanel {
    static JButton jcomp1;
    static JComboBox chooseClass;
    private final JLabel jcomp3;
    private final JLabel jcomp4;
    private final JLabel jcomp5;
    private final JLabel jcomp6;
    private final JLabel jcomp7;
    private final JLabel jcomp8;
    private final JLabel jcomp9;
     static JCheckBox pensionerCheckBox;
    static JTextField nameText;
     static JTextField idText;
    static JTextField ageText;
    static JTextField birthdayText;
    static JTextField addressText;
    static JTextField kmText;
    static JTextField numText;
    private final JLabel jcomp18;
    private final JLabel jcomp19;
    private final JLabel jcomp20;
    static JComboBox chooseDate;
    static JComboBox chooseDist;
    private final JLabel jcomp23;
    private final JLabel jcomp24;
    private final JLabel jcomp25;
    private final JLabel jcomp26;
    public Main() {
        String[] chooseClassItems = {"First", "Second", "Third"};
        String[] chooseDateItems = {"18/05", "19/05", "20/05"};
        String[] chooseDistItems = {"london", "moscow", "berlin"};

        jcomp1 = new JButton("Enter");
        //jcomp1.addActionListener(new ActionListener() {
        //    public void actionPerformed(ActionEvent e) {
        //        t.getFinal_price();
        //    }
        //});

        chooseClass = new JComboBox(chooseClassItems);

        jcomp3 = new JLabel("Enter name :");
        jcomp4 = new JLabel("Enter ID :");
        jcomp5 = new JLabel("Enter age :");
        jcomp6 = new JLabel("Enter birthday :");
        jcomp7 = new JLabel("Enter total KM travelled :");
        jcomp8 = new JLabel("Enter total number of travels :");
        jcomp9 = new JLabel("Enter address :");

        pensionerCheckBox = new JCheckBox(" Check the box if you are pensioner");

        nameText = new JTextField(5);
        idText = new JTextField(5);
        ageText = new JTextField(5);
        ////g.setAge(Double.parseDouble(ageText.getText()));
        birthdayText = new JTextField(5);
        /////g.setBirthday(birthdayText.getText());
        addressText = new JTextField(5);
        ////g.setAddress(addressText.getText());
        kmText = new JTextField(5);
        ////g.setTotal_Km_traveled(Double.parseDouble(kmText.getText()));
        numText = new JTextField(5);
        ////g.setTotal_Number_of_travels(Integer.parseInt(numText.getText()));

        jcomp18 = new JLabel("Choose your ticket class :");
        jcomp19 = new JLabel("Choose your destination :");
        jcomp20 = new JLabel("Choose date and time :");

        chooseDate = new JComboBox(chooseDateItems);
        ////t.setDate((String)chooseDate.getSelectedItem());
        chooseDist = new JComboBox(chooseDistItems);
        ////t.setDistination((String)chooseDist.getSelectedItem());

        jcomp23 = new JLabel("Available services for the different classes :");
        jcomp24 = new JLabel("First class: (WiFi - meal - drinks - screens)");
        jcomp25 = new JLabel("Second class: (WiFi - meal - drinks)");
        jcomp26 = new JLabel("Third class: (meal - drinks)");

        setPreferredSize(new Dimension(641, 433));
        setLayout(null);

        add(jcomp1);
        add(chooseClass);
        add(jcomp3);
        add(jcomp4);
        add(jcomp5);
        add(jcomp6);
        add(jcomp7);
        add(jcomp8);
        add(jcomp9);
        add(pensionerCheckBox);
        add(nameText);
        add(idText);
        add(ageText);
        add(birthdayText);
        add(addressText);
        add(kmText);
        add(numText);
        add(jcomp18);
        add(jcomp19);
        add(jcomp20);
        add(chooseDate);
        add(chooseDist);
        add(jcomp23);
        add(jcomp24);
        add(jcomp25);
        add(jcomp26);

        jcomp1.setBounds(230, 390, 170, 30);
        chooseClass.setBounds(70, 235, 160, 30);
        jcomp3.setBounds(25, 20, 100, 25);
        jcomp4.setBounds(25, 55, 100, 25);
        jcomp5.setBounds(25, 90, 100, 25);
        jcomp6.setBounds(25, 125, 100, 25);
        jcomp7.setBounds(305, 15, 155, 30);
        jcomp8.setBounds(305, 60, 190, 25);
        jcomp9.setBounds(25, 160, 100, 25);
        pensionerCheckBox.setBounds(305, 100, 250, 25);
        nameText.setBounds(110, 20, 160, 25);
        idText.setBounds(110, 55, 160, 25);
        ageText.setBounds(110, 90, 160, 25);
        birthdayText.setBounds(125, 130, 135, 25);
        addressText.setBounds(125, 165, 135, 25);
        kmText.setBounds(455, 20, 170, 25);
        numText.setBounds(485, 60, 140, 25);
        jcomp18.setBounds(40, 205, 150, 30);
        jcomp19.setBounds(275, 280, 170, 30);
        jcomp20.setBounds(40, 275, 155, 40);
        chooseDate.setBounds(70, 310, 160, 30);
        chooseDist.setBounds(305, 310, 150, 30);
        jcomp23.setBounds(310, 155, 260, 25);
        jcomp24.setBounds(315, 180, 265, 30);
        jcomp25.setBounds(335, 200, 230, 25);
        jcomp26.setBounds(360, 220, 200, 25);
    }
    public static void main (String[] args) {
        JFrame frame = new JFrame ("MyPanel");
        frame.getContentPane().add (new Main());
        frame.pack();
        frame.setVisible(true);

        clients c = new clients();
        ticket t = new ticket();
        golden_clients g = new golden_clients(t);

        jcomp1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String Name = nameText.getText();
                String Class = (String)chooseClass.getSelectedItem();
                String destination = (String)chooseDist.getSelectedItem();
                String date = (String)chooseDate.getSelectedItem();
                String address = addressText.getText();
                String birthday = birthdayText.getText();
                boolean pen = pensionerCheckBox.isSelected();
                int numTravels, id;
                double kmTraveled, age;
                try {
                    numTravels = Integer.parseInt(numText.getText().trim());
                    kmTraveled = Double.parseDouble(kmText.getText().trim());
                    age = Double.parseDouble(ageText.getText().trim());
                    id = Integer.parseInt(idText.getText().trim());
                } catch (NumberFormatException problem) {
                    JOptionPane.showMessageDialog(null,
                            "ID, age, distance and number of travels must be numbers.");
                    return;
                }
                PopupFrame popupFrame = new PopupFrame("Final Price");
                clients c = new clients(id,Name,age,address,pen);
                ticket t = new ticket(c,date,0,Class,918,"paris",destination,300);
                golden_clients g = new golden_clients(t);
                g.setTotal_Number_of_travels(numTravels);
                g.setTotal_Km_traveled(kmTraveled);
                g.setBirthday(birthday);
                g.updateGoldenStatus();
                t.getFinalPrice();
                if (g.isGolden()) {
                    g.calculate_discount();
                }
                QRCode_File.generateTicketQRCode(t,c.getName());
                popupFrame.captureOutput();
                popupFrame.setVisible(true);
            }
        });
    }
}
public class TestRun {
    public static void main (String[] args){
        clients client1 = new clients(22020, "Passenger One", 19, "Alex", true);
        clients client2 = new clients(22021, "Passenger Two", 20, "cairo", false);
        clients client3 = new clients(22022, "Passenger Three", 21, "cairo", false);
        clients client4 = new clients(22023, "Passenger Four", 60, "Alex", true);
        clients client5 = new clients(22024, "Passenger Five", 63, "Alex", true);

        ticket ticket1 = new ticket(client1, "18/05", 0,"First", 918, "vencia", "london", 300);
        ticket ticket2 = new ticket(client2, "19/05", 0,"Third", 918, "vencia", "moscow", 700);
        ticket ticket3 = new ticket(client3, "18/11", 0,"Second", 918, "vencia", "london", 300);
        ticket ticket4 = new ticket(client4, "18/05", 300,"First", 918, "vencia", "berlin", 100);
        ticket ticket5 = new ticket(client5, "18/05", 300,"first", 918, "vencia", "berlin", 100);

        golden_clients goldenClient1 = new golden_clients(ticket1);
        golden_clients goldenClient2 = new golden_clients(ticket2);
        golden_clients goldenClient3 = new golden_clients(ticket3);
        golden_clients goldenClient4 = new golden_clients(ticket4);
        golden_clients goldenClient5 = new golden_clients(ticket5);

        goldenClient1.setTotal_Number_of_travels_and_KM();
        goldenClient1.setPreferd_Station();
        goldenClient1.setBirth_day();
        goldenClient1.calculate_discount();
        System.out.println("------------------------");

        goldenClient2.setTotal_Number_of_travels_and_KM();
        goldenClient2.setPreferd_Station();
        goldenClient2.setBirth_day();
        goldenClient2.calculate_discount();
        System.out.println("------------------------");

        goldenClient3.setTotal_Number_of_travels_and_KM();
        goldenClient3.setPreferd_Station();
        goldenClient3.setBirth_day();
        goldenClient3.calculate_discount();
        System.out.println("------------------------");

        goldenClient4.setTotal_Number_of_travels_and_KM();
        goldenClient4.setPreferd_Station();
        goldenClient4.setBirth_day();
        goldenClient4.calculate_discount();
        System.out.println("------------------------");

        goldenClient5.setTotal_Number_of_travels_and_KM();
        goldenClient5.setPreferd_Station();
        goldenClient5.setBirth_day();
        goldenClient5.calculate_discount();
        System.out.println("------------------------");

        ticket1.getFinal_price();
        System.out.println(" ");
        System.out.println(ticket1.get_Class());
        System.out.println(ticket1.get_travell_distace());
        System.out.println("------------------------");
        ticket2.getFinalPrice();
        System.out.println(" ");
        System.out.println(ticket2.get_Class());
        System.out.println(ticket2.get_travell_distace());
        System.out.println("------------------------");
        ticket3.getFinalPrice();
        System.out.println(" ");
        System.out.println(ticket3.get_Class());
        System.out.println(ticket3.get_travell_distace());
        System.out.println("------------------------");
        ticket4.getFinalPrice();
        System.out.println(" ");
        System.out.println(ticket4.get_Class());
        System.out.println(ticket4.get_travell_distace());
        System.out.println("------------------------");
        ticket5.getFinalPrice();
        System.out.println(" ");
        System.out.println(ticket5.get_Class());
        System.out.println(ticket5.get_travell_distace());
        System.out.println("------------------------");

        engine engine1 = new engine("2900", "diesel", 0);
        engine engine2 = new engine("2901", "diesel", 0);
        engine engine3 = new engine("2902", "petrol", 500000);
        engine engine4 = new engine("2903", "diesel", 30000);
        engine engine5 = new engine("2904", "electric", 9000);

        train train1 = new train("john", 120, "express", engine1, ticket1);
        train train2 = new train("max", 100, "economy", engine2, ticket2);
        train train3 = new train("bassel", 120, "express", engine3, ticket3);
        train train4 = new train("hassan", 100, "economy", engine4, ticket4);
        train train5 = new train("gamal", 120, "express", engine5, ticket5);

        train1.display_driver();
        train1.display_Set_of_services();
        train2.display_driver();
        train2.display_Set_of_services();
        train3.display_driver();
        train3.display_Set_of_services();
        train4.display_driver();
        train4.display_Set_of_services();
        train5.display_driver();
        train5.display_Set_of_services();

        train1.Engine1.maintenance();
        train2.Engine1.maintenance();
        train3.Engine1.maintenance();
        train4.Engine1.maintenance();
        train5.Engine1.maintenance();

        journey journey1 = new journey("18/05", 100, 60, "6:00 pm");
        journey journey2 = new journey();
        journey journey3 = new journey("18/05", 60, 40, "9:00 pm");
        journey journey4 = new journey("18/05", 200, 100, "10:00 pm");
        journey journey5 = new journey();

        QRCode_File.generateTicketQRCode(ticket1, client1.getName());
        QRCode_File.generateTicketQRCode(ticket2, client2.getName());
        QRCode_File.generateTicketQRCode(ticket3, client3.getName());
        QRCode_File.generateTicketQRCode(ticket4, client4.getName());
        QRCode_File.generateTicketQRCode(ticket5, client5.getName());
    }
}

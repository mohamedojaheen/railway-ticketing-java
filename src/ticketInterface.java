public interface ticketInterface {
        public double getFinal_price();
        public void setFinal_price(double final_price);
        public int getTrain_number();
        public void setTrain_number(int train_number);
        public String getStarting_station();
        public void setStarting_station(String starting_station);
        public String getDistination();
        public void setDistination(String distination);
        public void setPrice(int price);
        public void setDate(String date);
        public void setclass(String Class);

        public int getPrice();
        public String getDate();
        public void setDate();
        public void set_Class();
        public String get_Class();
        public double get_travell_distace();
        public String toString();
        public void getFinalPrice();
        public void reset_date();
        public void reset_price();
        public void reset_class();
    }

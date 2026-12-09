public class tution {
    public static void main(String[] args) {
        double tution = 10000;
        double rate = 0.05;
        double Year = 1;

        do {
            tution = tution + (tution * rate);
            Year++;
        }
        while ( Year <= 10);
        {
            System.out.println("Tution Increase value " + tution);
        }
    }
}


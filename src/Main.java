import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.println("Unesi iznos :");
        double iznos = Double.parseDouble(sc.nextLine());


        long centi = Math.round(iznos * 100);

        int[] brojevi = {50000,20000,10000,5000,2000,1000,500,200,100,50,20,10,5,2,1};

        String[] oznake = {"500", "200", "100", "50", "20", "10", "5", "2", "1", "0.5", "0.2", "0.1", "0.05", "0.02", "0.01"};

        System.out.println("Za vratiti: ");

        for (int i = 0; i < brojevi.length; i++) {

            long komada = centi / brojevi[i];

            if (komada > 0) {
                System.out.println(komada + "*" + oznake[i]);
            }

            centi = centi % brojevi[i];

        }

        sc.close();
    }
}
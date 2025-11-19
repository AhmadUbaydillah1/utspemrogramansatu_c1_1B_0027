
import java.util.Scanner;

public class soalUTS1_0027 {

    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);

        double gajibersih;
        double gajipokok;
        double gajikotor;
        double tunjtransport;
        double tunjmakan;
        double biayakes = 0.9;

        System.out.println("==Menghitung Gaji==");
        System.out.print("Masukan nilai gaji pokok: ");
            gajipokok = ns.nextDouble();
            gajikotor = gajipokok * biayakes;
        System.out.print("Masukan nilai tunjangan transport: ");
            tunjtransport = ns.nextDouble();
        System.out.print("Masukan nilai tunjangan makan: ");
            tunjmakan = ns.nextDouble();
            gajibersih = gajikotor + tunjmakan +tunjtransport;
        System.out.println("Total gaji anda: " + gajibersih);
        
    }
}
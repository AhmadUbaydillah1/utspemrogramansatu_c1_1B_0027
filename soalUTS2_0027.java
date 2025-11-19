import java.util.Scanner;

public class soalUTS2_0027 {
    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);

        double gajibersih;
        double gajipokok;
        double gajikotor;
        double gajitahun;
        double tunjtransport;
        double tunjmakan;
        double biayakes = 0.9;
        double kestahunan;
        double kesbulanan;

        while (true) {
        System.out.println("\nPILIH MENU ANDA");
        System.out.println("1. Total Gaji per Bulan");
        System.out.println("2. Total Gaji per Tahun");
        System.out.println("3. Potongan Kesehatan Setahun");
        System.out.println("4. Keluar");
        System.out.println("Pilihlah sesuai angka di atas \n");
        
        int menu = ns.nextInt();
        
        switch (menu) {
            case 1:
                System.out.print("Masukan nilai gaji pokok: ");
                    gajipokok = ns.nextDouble();
                    gajikotor = gajipokok * biayakes;
                System.out.print("Masukan nilai tunjangan transport: ");
                    tunjtransport = ns.nextDouble();
                System.out.print("Masukan nilai tunjangan makan: ");
                    tunjmakan = ns.nextDouble();
                    gajibersih = gajikotor + tunjmakan +tunjtransport;
                System.out.println("Total gaji anda: " + gajibersih);
                    gajibersih =ns.nextDouble();

                if (gajibersih < 5000000) {
                    System.out.println("Pendapatan rendah");
                } else if (gajibersih >= 5000000 && gajibersih < 10000000){
                    System.out.println("Pendapatan sedang");
                } else if (gajibersih <= 10000000){
                    System.out.println("Pendapatan besar");
                }
                break;
            case 2:
                    
                    gajibersih = ns.nextDouble();
                    gajitahun = gajibersih * 12;
                    System.out.println("gaji tahunan Anda: " +gajitahun);
                break;
            case 3:
                    kesbulanan = ns.nextDouble();
                    kestahunan = kesbulanan * 12;
                    System.out.println("potongan kesehatan anda: " +kestahunan);
                break;
            case 4:
                    System.out.println("Anda telah keluar");
                break;
        
            default:
                System.out.println("Pilihan anda tidak valid!");
                break;

                
            }   
                ns.nextLine();
                System.out.println("Apakah anda ingin kembali ke menu?(ya/tidak)");
                    String pilihan = ns.nextLine();
                if (pilihan.equals("ya")){
                } else if (pilihan.equals("tidak")){
                    System.out.println("anda keluar dari program");
                } 
        }
    }
}

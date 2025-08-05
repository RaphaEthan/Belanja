
import java.util.Scanner;

public class belanja {

    public static void main(String[] args) {
        
    
    Scanner input = new Scanner(System.in);
    String nabar;
    String nabar2;
    Double habar;
    Double habar2; 
        System.out.println("Masukkan nama barang 1");
        nabar = input.nextLine();
        System.out.println("Masukkan nama barang 2");
        nabar2 = input.nextLine();
        System.out.println("Masukkan haraga barang 1");
        habar = input.nextDouble();
        System.out.println("Masukkan harga barang 2");
        habar2 = input.nextDouble();

        System.out.println("Nama barang1= "+ nabar);
        System.out.println("Harga barang1=" + habar);
        System.out.println("Nama barang2= "+ nabar2);
        System.out.println("Harga barang2=" + habar2);
        System.out.println("---------------------------------------------------");
        System.out.println("Barang yang dibeli= "+nabar+" dan "+nabar2);
        System.out.println("Harga= Rp."+habar+" dan Rp."+habar2);
        System.out.println("Total harga= Rp."+(habar+habar2));
    }
}

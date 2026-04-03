import  java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        Jaket J = new Jaket();

        System.out.print("Masukkan Jumlah Jaket A : ");
        int JumlahA = input.nextInt();
        System.out.print("Masukkan Jumlah Jaket B : ");
        int JumlahB = input.nextInt();
        System.out.print("Masukkan Jumlah Jaket C : ");
        int JumlahC = input.nextInt();

        System.out.println("Informasi Pembelian : ");
        J.DetailPembelian(JumlahA, JumlahB, JumlahC);

        int Total = J.HargaTotal(JumlahA, JumlahB, JumlahC);
        System.out.print("Total harga yang harus dibayar : " + Total);
    }
}

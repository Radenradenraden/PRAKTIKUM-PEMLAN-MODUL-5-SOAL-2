public class Jaket {
    public final int Harga_A = 100000;
    public final int Harga_B = 125000;
    public final int Harga_C = 175000;

    public int HargaTotal (int JumlahA, int JumlahB, int JumlahC){

        int Harga_A_Baru = (JumlahA > 100)? 95000  : Harga_A;
        int Harga_B_Baru = (JumlahB > 100)? 120000 : Harga_B;
        int Harga_C_Baru = (JumlahC > 100)? 160000 : Harga_C;

        int Total_A = Harga_A_Baru * JumlahA;
        int Total_B = Harga_B_Baru * JumlahB;
        int Total_C = Harga_C_Baru * JumlahC;

        return Total_A + Total_B + Total_C;
    }

    public void DetailPembelian(int JumlahA, int JumlahB, int JumlahC){

        int Harga_A_Baru = (JumlahA > 100)? 95000  : Harga_A;
        int Harga_B_Baru = (JumlahB > 100)? 120000 : Harga_B;
        int Harga_C_Baru = (JumlahC > 100)? 160000 : Harga_C;

        System.out.println("Jaket A : "+ JumlahA + " x " + Harga_A_Baru + " : " + (Harga_A_Baru * JumlahA));
        System.out.println("Jaket B : "+ JumlahB + " x " + Harga_B_Baru + " : " + (Harga_B_Baru * JumlahB));
        System.out.println("Jaket C : "+ JumlahC + " x " + Harga_C_Baru + " : " + (Harga_C_Baru * JumlahC));
    }
}

import java.util.Scanner;
public class Praktikum { 
     public static void main(String[] args) {
          Scanner input = new Scanner (System.in);{
             String Nama,Kelurahan;
             int Kwhawal,Kwhakhir;
             int Beban;
             int PPJ;
             int AkhirPPJ;
             int Biaya;
             int Pemakaian;
             System.out.print("Masukkan Nama : ");
             Nama = input.nextLine();
             System.out.print("Kelurahan : ");
             Kelurahan = input.nextLine();
             System.out.print("Masukkan Posisi awal Kwh Meter : ");
             Kwhawal = input.nextInt();
             System.out.print("Masukkan Posisi Akhir Kwh Meter : ");
             Kwhakhir = input.nextInt();
             System.out.print("Masukkan Biaya Beban saat ini : ");
             Beban = input.nextInt();
             System.out.print("Masukkan PJJ (dalam persen) : ");
             PPJ = input.nextInt();
             Pemakaian = Kwhakhir-Kwhawal;
             Biaya=(Kwhakhir-Kwhawal)*Beban;
             AkhirPPJ=(Biaya*PPJ)/100;
             System.out.println("=================PLN "+Kelurahan+"=================");
             System.out.println("Nama                : "+ Nama);
             System.out.println("Kelurahan           : "+ Kelurahan);
             System.out.println("Pemakaian Bulan ini :" + Pemakaian + " Kwh Meter");
             System.out.println("Tarif Listrik       :Rp" + Biaya + ",-");
             System.out.println("PPJ " +PPJ+ "%             :Rp" + AkhirPPJ + ",-");
             System.out.println("Total Bayar         :Rp" + (Biaya+AkhirPPJ) + ",-");
             System.out.println("=================================================");
             input.close();
          }
     }
}
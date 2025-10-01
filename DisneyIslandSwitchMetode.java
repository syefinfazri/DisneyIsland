import java.util.Scanner;

public class DisneyIslandSwitchMetode {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan umur anak (tahun): ");
        int umur = input.nextInt();
        System.out.print("Masukkan tinggi anak (cm): ");
        int tinggi = input.nextInt();

        int tarif = 0;
        int kategori;

        if (umur < 1) {
            kategori = 0;
        } else if (umur < 3) {
            kategori = 1;
        } else if (umur < 7) {
            kategori = 2;
        } else if (umur < 10) {
            kategori = 3;
        } else {
            kategori = 4;
        }

        switch (kategori) {
            case 0:
                System.out.println("Dilarang masuk");
                break;

            case 1:
                tarif = 30000;
                if (umur >= 2 && tinggi > 70) {
                    tarif += 10000;
                }
                System.out.println("Tarif: Rp " + tarif);
                break;

            case 2:
                tarif = 40000;
                if (umur >= 4 && tinggi > 120) {
                    tarif += 15000;
                }
                System.out.println("Tarif: Rp " + tarif);
                break;

            case 3:
                tarif = 50000;
                if (umur >= 8 && tinggi > 150) {
                    tarif += 20000;
                }
                System.out.println("Tarif: Rp " + tarif);
                break;

            case 4:
                tarif = 80000;
                System.out.println("Tarif: Rp " + tarif);
                break;

            default:
                System.out.println("Data tidak valid.");
        }

        input.close();
    }
}

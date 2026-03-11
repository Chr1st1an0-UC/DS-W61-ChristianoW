import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;   

public class App {
    public static void main(String[] args) throws Exception {

        Queue<String> queue = new LinkedList<>();
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Jumlah Data : ");
        int jumlahData = input.nextInt();
        input.nextLine();

        int[] lulus = new int[jumlahData];
        int[] tidakLulus = new int[jumlahData];

        int indexLulus = 0;
        int indexTidak = 0;

        for (int i = 0; i < jumlahData; i++) {
            System.out.print("Masukan Data ke-" + (i + 1) + " : ");
            String data = input.nextLine();
        
            try { 
                int angka = Integer.parseInt(data);
                
                if (angka > 0 && angka <= 1000) {
                    queue.add(data);
                } else {
                    System.out.println("Data harus berupa angka positif antara 1 dan 1000.");
                    i--;
                }

            } catch (NumberFormatException e) {
                System.out.println("Data harus berupa angka.");
                i--;
            }
        }

        System.out.println("Isi Queue: " + queue);

        input.close();

        while (!queue.isEmpty()) {
            String data = queue.poll();
            int angka = Integer.parseInt(data);

            if (angka > 28 && angka <= 118) {
                lulus[indexLulus++] = angka;
            } else {
                tidakLulus[indexTidak++] = angka;
            }

        System.out.print("Lulus: ");
        for (int i = 0; i < indexLulus; i++) {
            System.out.print(lulus[i] + " ");
        }

        System.out.print("\nTidak Lulus: ");
        for (int i = 0; i < indexTidak; i++) {
            System.out.print(tidakLulus[i] + " ");
        }        

        }

    }
}
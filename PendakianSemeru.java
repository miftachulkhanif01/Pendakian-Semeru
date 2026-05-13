import java.util.Scanner;

public class arrayku {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Peta jalur
        //H = Hijau (boleh lewat)
        //X = Merah (tidak boleh lewat)   
        
        char[][] map = {
                {'H','X','X','X','X','X','X','X','X','H','H','H'},
                {'H','X','H','H','H','X','X','H','X','H','X','H'},
                {'H','X','X','X','H','H','H','H','H','H','X','H'},
                {'H','H','H','H','H','X','H','H','X','X','X','H'},
                {'H','H','X','H','H','X','H','X','X','X','X','H'},
                {'H','H','X','H','H','X','H','H','H','H','H','H'},

        };

        //Posisi awal P1
        int baris = 5;
        int kolom = 11;
        
        int energi = 20;

        System.out.println("===SIMULASI PENDAKIAN SEMERU===");
        System.out.println("Instruksi:");
        System.out.println("L = kiri");
        System.out.println("R = kanan");
        System.out.println("U = atas");
        System.out.println("D = bawah");
        System.out.println("r = istirahat (+10 energi)");

        System.out.println("Masukkan langkah pendakian: ");
        String langkah = input.nextLine();

        for (int i = 0; i < langkah.length(); i++) {

            char gerak = langkah.charAt(i);

            int newBaris = baris;
            int newKolom = kolom;

            switch (gerak) {

                case 'L':
                    newKolom--;
                    break;

                case 'R':
                    newKolom++;
                    break;
                    
                case 'U':
                    newBaris--;
                    break;
                    
                case 'D':
                    newBaris++;
                    break;
                    
                case 'r':
                    energi += 10;
                    System.out.println("Istirahat... Energi bertambah menjadi " + energi);
                    continue;    

                default:
                    System.out.println("Perintah tidak valid!");
                    continue;    
            }

            // Cek batas map
            if (newBaris < 0 || newBaris >= map.length ||
                newKolom < 0 || newKolom >= map[0].length) {

                System.out.println("Keluar jalur peta!");
                continue;
            }

            // Cek apakah jalur hijau
            if (map[newBaris][newKolom] == 'X') {

                System.out.println("Tidak bisa melewati jalur merah!");
                continue;
            }

            // Update posisi
            baris = newBaris;
            kolom = newKolom;

            // Energi berkurang
            energi--;

            System.out.println("Posisi sekarang : (" + baris + "," + kolom + ")");
            System.out.println("Energi : " + energi);

            // energi habis
            if (energi <= 0) {
                System.out.println("Energi habis sebelum mencapai tujuan");
                return;
            }
        }

        // tujuan puncak (pojok kiri atas)

        if (baris == 0 && kolom == 0) {
            System.out.println("Selamat pendakian anda berhasil mencapai Puncak Mahameru");
            System.out.println("Sisa energi : " + energi);
        } 
        
        else {
            System.out.println("Pendakian belum sampai puncak");
            System.out.println("Posisi akhir : (" + baris + "," + kolom + ")");
            System.out.println("Sisa energi : " + energi);
        }
    }
}


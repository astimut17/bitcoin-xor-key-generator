import java.io.*;
import java.util.Scanner;

 public class XORBitcoinBin {

    public static void creeazaCheiePrivataBin() {
        try (FileOutputStream fos = new FileOutputStream("cheie_privata.bin")) {
            for (int i = 1; i <= 128; i++) {
                fos.write(i);
            }
            System.out.println("Fisier creat.");
        } catch (IOException e) {
            System.out.println("Eroare: " + e.getMessage());
        }
    }

    public static void genereazaIdentificatorXOR() {
        try {
            FileInputStream fis = new FileInputStream("cheie_privata.bin");
            byte[] cheiePrivata = fis.readNBytes(128);
            fis.close();

            if (cheiePrivata.length != 128) {
                System.out.println("Fisierul trebuie sa contina exact 128 bytes.");
                return;
            }

            Scanner scanner = new Scanner(System.in);
            System.out.print("Introdu cheia publica: ");
            String cheiePublicaHex = scanner.nextLine().trim();

            if (cheiePublicaHex.length() != 256) {
                System.out.println("Cheia publica trebuie sa aiba exact 256 caractere hex.");
                return;
            }

            byte[] cheiePublica = new byte[128];
            for (int i = 0; i < 128; i++) {
                String byteHex = cheiePublicaHex.substring(i * 2, i * 2 + 2);
                cheiePublica[i] = (byte) Integer.parseInt(byteHex, 16);
            }

            byte[] rezultatXOR = new byte[128];
            for (int i = 0; i < 128; i++) {
                rezultatXOR[i] = (byte) (cheiePrivata[i] ^ cheiePublica[i]);
            }

            FileOutputStream fos = new FileOutputStream("identificator_tranzactie.bin");
            fos.write(rezultatXOR);
            fos.close();

            System.out.println("Identificatorul de tranzactie a fost generat cu succes.");

        } catch (IOException e) {
            System.out.println("Eroare la fisiere: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Cheia publica contine caractere hex invalide.");
        }
    }

    public static void main(String[] args) {
        creeazaCheiePrivataBin();
        genereazaIdentificatorXOR();
    }
}
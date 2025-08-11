import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        byte sicaklik;

        Scanner sc = new Scanner(System.in);
        System.out.print("hava sicakligini giriniz:");
        sicaklik= sc.nextByte();

        if(sicaklik<5){
            System.out.println("Kayak yapmayi oneriyoruz.");
        } else if (sicaklik < 15 && sicaklik >= 5) {
            System.out.println("Sinema etkinligini oneriyoruz.");
        } else if (sicaklik < 25 && sicaklik >= 15) {
            System.out.println("Piknik yapmayi oneriyoruz.");
        }else{
            System.out.println("Yuzme etkinligini oneriyoruz.");
        }

    }
}
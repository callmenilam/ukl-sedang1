import java.util.Scanner;

public class uklsedang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("masukkan bilangan bulat positif");
        int angka = input.nextInt();
        
        if (angka < 0){
            System.out.println("bilangan harus positif");
        }else{
            long hasil = 1;

            for(int i = 1 ; i <= angka ; i ++){
            hasil *= i;
            }
            System.out.println("faktorial dari diluar" +angka+ "adalah" +hasil );
        }
        input.close();
    }
}

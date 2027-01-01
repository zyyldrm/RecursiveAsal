
package c2;
import java.util.Scanner;
public class C2 {

    public static void main(String[] args) {
       Scanner scan = new Scanner(System.in);
        System.out.println("bir sayi giriniz: ");
        int sayi = scan.nextInt();
        
        if(AsalMi(sayi)){
            System.out.println("asal sayidir.");
            
        }else{
            System.out.println("Asal degil.");
        }
    }
    
    public static boolean AsalMi(int sayi ){
        if(sayi<2){
            return false;
        }
        for(int i=2; i<sayi;i++){
            if(sayi%i==0){
                return false;
            }
        }
        return true;
    }
}

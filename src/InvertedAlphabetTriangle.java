import java.util.*;
public class InvertedAlphabetTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n= sc.nextInt();
        for(int i=1;i<=n;i++){
            char ch = 'A';
            for(int j=n;j>=i;j--){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}

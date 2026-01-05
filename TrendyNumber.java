import java.util.*;
public class TrendyNumber {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int num=in.nextInt();
        int n=num%100;
        int mid=n/10;
        if(mid%3==0){
            System.out.print("Trendy number");
        }
        else{
            System.out.print("Not a trendy number");
        }
    }
}
   

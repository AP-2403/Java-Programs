import java.util.*;
public class Experiment1A {
    public static void main(String[] args) {
        int a=Integer.parseInt(args[0]);
        int count=0;
        while(a!=0){
            a=a/10;
            count++;
        }
        System.out.println(count);

    }
}

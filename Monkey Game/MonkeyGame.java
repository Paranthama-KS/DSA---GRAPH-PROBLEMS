import java.util.*;
class problem1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();//20
        int m=sc.nextInt();//2
        int p=sc.nextInt();//3
        int k=sc.nextInt();//12
        int j=sc.nextInt();//12  Output:10
        if(m==0 || p==0){
            System.out.println("Invalid Input");
            return;
        }
        System.out.print("Remaining Monkeys: "+(n-((k/m)+(j/p))));
    }
}

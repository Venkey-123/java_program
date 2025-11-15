import java.util.Scanner;
class Sum of Digits
{
   public static void main(String[] args) {
Scanner sc=new scanner(System.in);
system out print("enter a num");
int n=scn.nextInt();
int sum=0;
while(n>0) {
sum += n%10;
n/=10;
if (n==0 && sum>9) {
system.out.print(sum);
n=sum;
sum=0;
}
}
system.out.print(sum);
}

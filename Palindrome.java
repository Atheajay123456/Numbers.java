class Palindrome{
public static void main(String[]args){
int n=9876;
int rev=0;
for(int i=n;i>0;){
   int rem=i%10;
   rev=rev*10+rem;
   i=i/10;
   }
   if(n == rev){
    System.out.println("palindrome");
   }
   else{
   System.out.println("not a palindrome");
   }
   }
}
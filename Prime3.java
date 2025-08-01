class Prime3{
public static void main(String[]args){
int n=22;
Boolean isPrime=true;
for(int i=2;i<n;i++){
  if(n%i ==0){
   isPrime=false;
   }
  }
if(isPrime){
  System.out.println("its a prime");
 }
else{
 System.out.println("its not a prime");
 }
}
}

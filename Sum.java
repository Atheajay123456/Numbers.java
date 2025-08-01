class Sum{
public static void main(String[]args){
int n=1239;
int count=0;
for(int i=n;i>0;){
   int rem=i%10;
   count=count + rem;
   i=i/10;
  }
 System.out.println(count);
 }
}
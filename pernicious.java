// Source Code: Un-code golfed version.
import java.util.*;
class Pernicious
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        long n = sc.nextLong(); sc.close(); // took input
        if(n > 0)
        {
            int rem, sum = 0; 
            String bin = "";
            while(n != 0)
            {
                rem = (int)n%2;
                bin = rem + bin; // binary equivalent of n
                n /= 2;
            }
            for(int i = 0; i < bin.length(); i++)
                if(bin.charAt(i) == '1')
                    sum++; // counting number of ones in the binary equivalent
            if(isPrime(sum))
                System.out.println("It's a Pernicious Number!");
            else
                System.out.println("It's not a Pernicious number!");
        }
        else 
            System.out.println("Invalid input");
    }
    static boolean isPrime(long n) // function to check whether the sum of digits (or simply the number of ones in the binary equivalent) is prime or not.
    {
        if(n == 1 || n == 0)
            return false;
        else
        {
            int f = 0;
            for(int i = 2; i <= n/2; i++)
                if(n % i == 0)
                    f++;
            if(f == 0)
                return true;
            else 
                return false;
        }
    }
}

// Code Golfed version

/* 
import java.util.*;
class Pernicious{
public static void main(String[]a){
long n=new Scanner(System.in).nextLong(); // took input directly without creating the obejct of the Scanner Class.
if(n<=0){System.out.print("Invalid input");return;} // Checking validity of input.
int s=0;
while(n>0){s+=(int)(n%2);n/=2;} // calculating number of ones without actually calculating the binary equivalent of n. 
boolean p=s>1;
for(int i=2;i<=s/2;i++)if(s%i==0)p=false; // cheking the sum as prime
System.out.print(p?"It's a Pernicious Number!":"It's not a Pernicious number!");
}}
*/
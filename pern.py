# Source Code: Un-code golfed version
"""def isPrime(n: int):
    if n == 1 or n == 0:
        return False
    else:
        for i in range(2, (int)(n**0.5)+1):
            if n%i == 0:
                return False
        return True
n = int(input("Enter a positive number: "))
if(n <= 0):
    print("Invalid input!")
else:
    bin = ""
    while(n != 0):
        rem = n % 2
        bin = str(rem) + bin
        n //= 2
    s = 0
    for i in bin:
        if(i == '1'):
            s += 1
    if(isPrime(s)):
        print("Pernicious Number")
    else:
        print("Not Pernicious")
"""

# Code golfed version

n=(int)(input("Enter a positive number: "))
s=bin(n).count('1') # Using the binary equivalent function directly in order to get the number of ones (or sum of digits) in the binary equivalent.
print("Invalid input!" if n<=0 else "Pernicious Number" if s>1 and all(s%i for i in range(2,int(s**.5)+1)) else "Not Pernicious")
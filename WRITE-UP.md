**NOTE:** I tried to solve the problem in both the languages I knew i.e. Java and Python. This helped me learning even more!

**ACKNOWLEDGEMENTS**

I would like to express my heartfelt gratitude to the whole of HAM-ARC team who introduced me to this crazy, interesting and amazing thing like code golf! Such
competitions makes our learning experience more thrilling and enthusiastic rather than boring and a mere headache. It help us think of multiple ways, 
using different functions for optimization and writing a more efficient version of our codes. Previously, I was not knowing about
anything like that! Thank you for making my future learning experience interesting!

**THOUGHT PROCESS BEHIND THE GOLFED VERSIONS**

It took so much time to think about the code golfed version. In fact, I revised my notes, searched the internet for many things. I revised all the functions, many
methods and a little bit of Maths in order to optimize my code. I divided the task into 3 steps. Firstly, I prepared the raw solution without any optimizations. Then
I tried to optimize the same raw code by enhancing the functions and Math behind it. Lastly, I tried to golf it by using certain built-in functions in order to
save the number of bytes used in the raw code so as to make the final golfed version. I tried so many different techniques in order to reach my final verdict.
Many times, my code went wrong, it didn't gave the desired output. After continuous tries, it finally gave the same result in both golfed and raw versions.

**ABOUT THE PROBLEM CHOSEN AND THE FINAL ANSWER**

This particular problem is about Pernicious numbers. A Pernicious number is a positive number where the sum of its binary expansion is a prime number.
For example, 5 is a pernicious number since 5 = 101 (in binary) and 1 + 0 + 1 = 2, which is prime.
Now, in the raw version, I took input, converted the number into binary by continuous division by 2 and obtaining the remainder and at the same time storing them in
reverse order in a string. Then, I accessed whole of the binary equivalent character-wise and counted the number of ones in it. Finally I checked for Prime if the sum
of digits of binary equivalent (or the number of ones in the binary equivalent) is Prime or not.
Now, in the golfed version, I optimized majorly at 2 places: Binary conversion and then counting the number of ones, and Prime detection. I changed the
concept of changing the whole number to binary and storing it into a string and then counting the number of ones (or sum of digits of binary equivalent). I straight-
away calculated the number of ones while converting to binary. The primary idea behind it was adding the remainder directly to a counting variable while calculating
the remainder when divided by 2. In this way, I saved many lines of code.
The second optimization, is the method of determining the sum as Prime or not. I discarded the old counting the factor method and upgraded to a method in which I 
tried to determine if any one factor of the number exists in the given range. I also reduced the range starting from 2 to the square root of the number. If a factor
is found, it straightaway return false and breaks the loop. Ultimately, if its actually Prime, then no factor is found and ultimately it returns True. It saves both,
the memory as well as the lines of code(bytes).

**LEARNINGS**

Firstly, I got to know about code golf itself! Then by solving one of the problem, I learnt so many new built-in functions of Python and Java like .bin() that converts
a number to its binary equivalent directly. I also revised Math pertaining to Prime numbers and coding optimizations while calculating number of factors.
This task also taught me different ways of thinking the approaches of the problem. How can we optimize our code by using various shorthand methods and many more.
I tried to produce the best results on my own, although it might not be the best possible solution but according to me, it has taught me a lot so I consider it better than many others. I tried to implement the above stated logic in both the languages I knew and got to know that a shorter and enhanced version of the codes 
can be written with betterment in Python rather than Java.

import java.util.*;

// public class hello{
//     public static void main(String [] args)
//     {
//         char[] letters={'a','b','c','a','a'};
//         int count=findCount(letters,'a');
//         System.out.println(count);

//     }
//     static int findCount(char[] letter,char searchletter)
//     {
//         int count=0;
//         for(int i=0;i<letter.length;i++)
//         {
//             if(letter[i]==searchletter)
//             count++;
//         }
//         return count;
//     }
//  }

// Print prime number true or false



// import java.util.*;
// class hello{
//     public static void main(String[] args)
//     {
//         Scanner sc=new Scanner(System.in);
//         int num=sc.nextInt();
//         if(num<2){
//             System.out.println("Prime");
//         }
//         sc.close();
//         boolean isPrime=true;
//         for(int c=2;c*c<=num;c++){
//             if(num%c==0){
//                 isPrime=false;
//                 break;
//             }
//         }
//         if(isPrime){
//             System.out.println("Prime");
//         }else{
//             System.out.println("Not Prime");
//         }
//     }
// }





//Print numbers into arrays

// import java.util.*;

// public class hello{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int n =5;
//         int[] arr=new int[n];
//         for(int i=0;i<arr.length;i++)
//         {
//             arr[i]=sc.nextInt();
//         }

//     System.out.println(Arrays.toString(arr));
//     sc.close();
//     }

// }




//print even or odd

// import java.util.Scanner;

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int a=sc.nextInt();
//         if(a%2==0){
//             System.out.println("Even");
//         }
//         else{
//             System.out.println("Odd");
//         }
//     }
// }





// calculate simple interest

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         float principal=sc.nextInt();
//         float rate=sc.nextInt();
//         float time=sc.nextInt();
//         System.out.println("Simple Interest :" + (principal*rate*time)/100);

//     }
// }




// Take in two numbers and an operator (+, -, *, /) and calculate the value. (Use if conditions)

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         float a=sc.nextInt();
//         float b=sc.nextInt();
//         char op=sc.next().charAt(0);    //chatAt() --> converts sting to char
//         if(op=='+'){
//             System.out.println(a+b);
//         }
//         if(op=='-'){
//             System.out.println(a-b);
//         }
//         if(op=='*'){
//             System.out.println(a*b);
//         }
//         if(op=='/'){
//             System.out.println(a/b);
//         }
//     }
// }



// print largest number

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int a=sc.nextInt();
//         int b=sc.nextInt();
//         if(a>b){
//             System.out.println("a is largest");
//         }
//         else{
//             System.out.println("b is largest");
//         }
//     }

// }



// input curerncy in rupees and output in usd

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int ind=sc.nextInt();
//         System.out.println("Usd : $" + ind*85.15);
//     }
// }



// print fibonnaci series upto n terms

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int a=0;
//         int b=1;
//         for(int i=0;i<n;i++){
//             System.out.println(a);
//             int next=a+b;
//             a=b;
//             b=next;
//         }
//     }
// }



//print thst fibinooci number   

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int a=0;
//         int b=1;
//         int count =2;
//         while(count<=n){
//             int temp=b;
//             b=a+b;
//             a=temp;
//             count++;
//         }
//         System.out.println(b);
//     }
// }




// check palindrome

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         String palin=sc.nextLine();
//         String reversed="";
//         for(int i=palin.length()-1;i>=0;i--){
//             reversed+=palin.charAt(i);            //reversed=reversed+palin.charAt(i);
//         }
//         if(palin.equals(reversed)){
//             System.out.println("Palindrome");
//         }else{
//             System.out.println("not a palindrome");
//         }
//     }
// } 




// amstrong number between given numbers

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int start=sc.nextInt();
//         int end=sc.nextInt();
//         for(int num=start;num<=end;num++){
//             int OriginalNumber=num;
//             int result=0;

//  //count digits in a number
//             int digits=0;     //int digits=String.valueOf(num).length();
//             int temp=num;
//             while(temp>0){
//                 temp/=10;
//                 digits++;
//             }

//             int digit=0;
//             temp=num;
//             while(temp>0){
//                 digit=temp%10;
//                 result+=Math.pow(digit,digits);
//                 temp/=10;
//             }
//             if(result==OriginalNumber){
//                 System.out.println(OriginalNumber);
//             }

//         }
//     }
// }


// reverse each word in a sentence

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         String sentence=sc.nextLine();
//         String[] words=sentence.split(" "); /* sentence.split("");   
//                                                      sentence = "hello world"  
//                                                      You'll get:
//                                                      ["h", "e", "l", "l", "o", " ", "w", "o", "r", "l", "d"]
//                                                      Fix: You want to split it into words, so you should split by a space " "
//                                              */
//         String reversedSentence="";

//         for(int i=0;i<words.length;i++){
//             String word=words[i];
//             String reversed="";
//             for(int j=word.length()-1;j>=0;j--){
//                 reversed+=word.charAt(j);
//             }
//             reversedSentence+=reversed +" ";
//         }
//         System.out.println(reversedSentence.trim());  //trim extra spaces

//     }
// }




//count digits in a number

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int num=sc.nextInt();
//         int digits=String.valueOf(num).length();                        
//         System.out.println(digits);               //if negative(-) is present in number it will be considered as a digit
                                                     //int digits = String.valueOf(Math.abs(num)).length();    (to avoid that this is used)

//     }
// }



//largest of three numbers

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int a=sc.nextInt();
//         int b=sc.nextInt();
//         int c=sc.nextInt();

//         // if(a>b){
//         //     System.out.println("a is largest");
//         // }
//         // else if(b>c){
//         //     System.out.println("b is largest");
//         // }
//         // else if(c>a){
//         //     System.out.println("c is largest");
//         // }else{
//         //     System.out.println("not exist");
//         // }

//         // int max=a;
//         // if(b>max){
//         //     max=b;
//         // }
//         // if(c>max){
//         //     max=c;
//         // }
//         //     System.out.println(max);

//         System.out.println(Math.max(c,Math.max(a,b)));
//     }
// }


// check for lowercase or uppercase

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         char ch=sc.next().charAt(0);
//         if(ch>='a'&& ch<='z'){
//             System.out.println("Lowercase");
//         }else{
//             System.out.println("Uppercase");
//         }
//     }
// }



//occurance of digits  


// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int num=sc.nextInt();
//         int count=0;
//         String digit=String.valueOf(num);
//         for(int i=0;i<digit.length();i++)
//         {
//             if(digit.charAt(i)=='7')
//             {
//                 count++;
//             }
//         }
//         System.out.println(count);
//     }
// }

//without string

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int count=0;
//         while(n>0){
//             int rem=n%10;
//             if(rem==7){
//                 count++;
//             }
//             n=n/10;
//         }
//         System.out.println(count);
//     }

// }



//reverse of a number

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int reverse=0;
//         // int num=String.valueOf(n).length();
//         while(n>0){
//             int rem=n%10;
//             reverse=reverse*10+rem;
//             n=n/10;
//         }
//         System.out.println(reverse);
//     }

// }


//Input a number and print all the factors of that number (use loops).

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int num=sc.nextInt();
//         int factor=0;
//         for(int i=1;i<=num;i++){
//             if(num%i==0){
//                System.out.println(i);
//             }
//         }
//     }
// }



//Take integer inputs till the user enters 0 and print the sum of all numbers

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int sum=0;
//         while(n!=0){
//             sum+=n;
//             n=sc.nextInt();
//         }
//         System.out.println(sum);
//     }
// }


//Take integer inputs till the user enters 0 and print the largest number from all.

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int large=n;
//         while(n!=0){
//             n=sc.nextInt();
//             if(n>large){
//                 large=n;
//             }
//         }
//         System.out.println(large);
//     }
// }


//Print factorial of a number

// public class hello{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int fact=1;
//         for(int i=1;i<=n;i++){
//             fact*=i;
//         }
//         System.out.println(fact);
//     }
// }



// Functions in java

// public class hello{
//     public static void main(String[] args) {
//         int add=sum(9,10);  
//         System.out.println(add);
//     }
//     static int sum(int a,int b) {
//         int num=a+b;
//         return num;
//     }
// }


// Amstrong number using methods and functions(return all 3 digit amstrong numbers)

// public class hello{
//     public static void main(String[] args) {
//         for(int i=100;i<1000;i++){
//             if(Amstrong(i)){
//                 System.out.print(i+ " ");
//             }
//         }
//     }
//     static boolean Amstrong(int num){
//         int original=num;
//         int sum=0;
//         while(num>0){
//             int n=num%10;
//             sum=sum+n*n*n;
//             num=num/10;
//         }
//         return sum==original;
//     }
// }


//Prime numbers using functions


// public class hello{
//     public static void main(String[] args) {
//         ArrayList<Integer> arr = new ArrayList<>();
//         for(int i= 2;i<=100;i++){
//              if(isPrime(i)){
//                 arr.add(i);    
//         }
//         }
//         System.out.println(arr);
//     }
//     static boolean isPrime(int n){
//         if(n<=1){
//             return false;
//         }
//         for(int i=2;i<=Math.sqrt(n);i++){
//             if(n%i==0){
//                 return false;
//             }
//         }
//             return true;     
//     }
// }
package com.capgemini.training.methods.level3;
import java.util.Scanner;
public class FactorNumberAnalyzer {
 static int[] factors(int n){int c=0;for(int i=1;i<=n;i++)if(n%i==0)c++;int[] a=new int[c];int k=0;for(int i=1;i<=n;i++)if(n%i==0)a[k++]=i;return a;}
 static long sum(int[] a){long s=0;for(int x:a)s+=x;return s;}static long product(int[] a){long p=1;for(int x:a)p*=x;return p;}static long cubeSum(int[] a){long s=0;for(int x:a)s+=(long)Math.pow(x,3);return s;}
 static long properSum(int n){long s=0;for(int i=1;i<=n/2;i++)if(n%i==0)s+=i;return s;}
 static int factorial(int n){int f=1;for(int i=2;i<=n;i++)f*=i;return f;}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Positive number: ");int n=s.nextInt();if(n<=0){System.out.println("Invalid");return;}int[] a=factors(n);long p=properSum(n),fs=0;int t=n;do{fs+=factorial(t%10);t/=10;}while(t>0);System.out.println("Factors: "+java.util.Arrays.toString(a)+"\nGreatest: "+a[a.length-1]+"\nSum: "+sum(a)+"\nProduct: "+product(a)+"\nCube sum: "+cubeSum(a));System.out.println("Perfect: "+(n>1&&p==n)+"\nAbundant: "+(p>n)+"\nDeficient: "+(p<n)+"\nStrong: "+(fs==n));}
}

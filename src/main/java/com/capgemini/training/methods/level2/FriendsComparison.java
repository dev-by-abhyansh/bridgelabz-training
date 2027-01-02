package com.capgemini.training.methods.level2;
import java.util.Scanner;
public class FriendsComparison {
 static int youngest(int[] a){int k=0;for(int i=1;i<a.length;i++)if(a[i]<a[k])k=i;return k;}
 static int tallest(int[] a){int k=0;for(int i=1;i<a.length;i++)if(a[i]>a[k])k=i;return k;}
 public static void main(String[] args){Scanner s=new Scanner(System.in);String[] names={"Amar","Akbar","Anthony"};int[] ages=new int[3],h=new int[3];for(int i=0;i<3;i++){System.out.print(names[i]+" age and height: ");ages[i]=s.nextInt();h[i]=s.nextInt();}System.out.println("Youngest: "+names[youngest(ages)]+"\nTallest: "+names[tallest(h)]);}
}

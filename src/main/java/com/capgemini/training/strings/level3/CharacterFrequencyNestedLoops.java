package com.capgemini.training.strings.level3;
import java.util.Scanner;
public class CharacterFrequencyNestedLoops {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);System.out.print("Text: ");char[] a=sc.nextLine().toCharArray();boolean[] done=new boolean[a.length];
        for(int i=0;i<a.length;i++)if(!done[i]){int count=1;for(int j=i+1;j<a.length;j++)if(a[i]==a[j]){count++;done[j]=true;}System.out.println(a[i]+" : "+count);}
    }
}

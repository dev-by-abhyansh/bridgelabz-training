package com.capgemini.training.strings.level2;
import java.util.Scanner;
public class RockPaperScissors {
    static String computerChoice(){String[] a={"rock","paper","scissors"};return a[(int)(Math.random()*3)];}
    static String winner(String p,String c){
        if(p.equals(c))return "Draw";
        if((p.equals("rock")&&c.equals("scissors"))||(p.equals("paper")&&c.equals("rock"))||(p.equals("scissors")&&c.equals("paper")))return "Player";
        return "Computer";
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);System.out.print("Number of games: ");int n=sc.nextInt();
        int pw=0,cw=0;
        for(int i=1;i<=n;i++){
            System.out.print("Game "+i+" (rock/paper/scissors): ");String p=sc.next().toLowerCase();
            if(!p.equals("rock")&&!p.equals("paper")&&!p.equals("scissors")){System.out.println("Invalid choice");i--;continue;}
            String c=computerChoice(),w=winner(p,c);if(w.equals("Player"))pw++;else if(w.equals("Computer"))cw++;
            System.out.println("Computer: "+c+" | Winner: "+w);
        }
        if(n>0)System.out.printf("Player wins: %d (%.2f%%)%nComputer wins: %d (%.2f%%)%n",pw,100.0*pw/n,cw,100.0*cw/n);
    }
}

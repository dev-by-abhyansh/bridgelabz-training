package com.capgemini.training.strings.level3;
import java.util.Scanner;
public class DeckOfCards {
    static String[] initialize(){String[] suits={"Hearts","Diamonds","Clubs","Spades"},ranks={"2","3","4","5","6","7","8","9","10","Jack","Queen","King","Ace"};String[] deck=new String[52];int k=0;for(String s:suits)for(String r:ranks)deck[k++]=r+" of "+s;return deck;}
    static void shuffle(String[] deck){for(int i=0;i<deck.length;i++){int j=i+(int)(Math.random()*(deck.length-i));String t=deck[i];deck[i]=deck[j];deck[j]=t;}}
    static String[][] distribute(String[] deck,int players,int cards){if(players<=0||cards<=0||players*cards>deck.length)return null;String[][] hands=new String[players][cards];int k=0;for(int i=0;i<players;i++)for(int j=0;j<cards;j++)hands[i][j]=deck[k++];return hands;}
    public static void main(String[] args){Scanner sc=new Scanner(System.in);System.out.print("Number of players and cards per player: ");int p=sc.nextInt(),n=sc.nextInt();String[] deck=initialize();shuffle(deck);String[][] hands=distribute(deck,p,n);if(hands==null){System.out.println("Cards cannot be distributed");return;}for(int i=0;i<p;i++){System.out.println("Player "+(i+1)+":");for(String card:hands[i])System.out.println("  "+card);}}
}

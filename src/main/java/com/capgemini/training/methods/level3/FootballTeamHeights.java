package com.capgemini.training.methods.level3;
public class FootballTeamHeights {
 static int[] heights(){int[] a=new int[11];for(int i=0;i<a.length;i++)a[i]=(int)(Math.random()*101)+150;return a;}
 static int sum(int[] a){int s=0;for(int x:a)s+=x;return s;} static double mean(int[] a){return (double)sum(a)/a.length;}
 static int shortest(int[] a){int m=Integer.MAX_VALUE;for(int x:a)m=Math.min(m,x);return m;} static int tallest(int[] a){int m=Integer.MIN_VALUE;for(int x:a)m=Math.max(m,x);return m;}
 public static void main(String[] args){int[] a=heights();System.out.println(java.util.Arrays.toString(a));System.out.println("Shortest "+shortest(a)+" cm; tallest "+tallest(a)+" cm; mean "+mean(a)+" cm");}
}

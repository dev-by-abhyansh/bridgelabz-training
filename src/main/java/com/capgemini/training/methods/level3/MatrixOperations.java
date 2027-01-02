package com.capgemini.training.methods.level3;
import java.util.Random;
public class MatrixOperations {
 static int[][] random(int r,int c){Random x=new Random();int[][] a=new int[r][c];for(int i=0;i<r;i++)for(int j=0;j<c;j++)a[i][j]=x.nextInt(9)+1;return a;}
 static int[][] add(int[][] a,int[][] b){int[][] c=new int[a.length][a[0].length];for(int i=0;i<a.length;i++)for(int j=0;j<a[0].length;j++)c[i][j]=a[i][j]+b[i][j];return c;}
 static int[][] subtract(int[][] a,int[][] b){int[][] c=new int[a.length][a[0].length];for(int i=0;i<a.length;i++)for(int j=0;j<a[0].length;j++)c[i][j]=a[i][j]-b[i][j];return c;}
 static int[][] multiply(int[][] a,int[][] b){int[][] c=new int[a.length][b[0].length];for(int i=0;i<a.length;i++)for(int j=0;j<b[0].length;j++)for(int k=0;k<b.length;k++)c[i][j]+=a[i][k]*b[k][j];return c;}
 static int[][] transpose(int[][] a){int[][] t=new int[a[0].length][a.length];for(int i=0;i<a.length;i++)for(int j=0;j<a[0].length;j++)t[j][i]=a[i][j];return t;}
 static double det2(double[][] a){return a[0][0]*a[1][1]-a[0][1]*a[1][0];}
 static double det3(double[][] a){return a[0][0]*(a[1][1]*a[2][2]-a[1][2]*a[2][1])-a[0][1]*(a[1][0]*a[2][2]-a[1][2]*a[2][0])+a[0][2]*(a[1][0]*a[2][1]-a[1][1]*a[2][0]);}
 static double[][] inv2(double[][] a){double d=det2(a);if(Math.abs(d)<1e-9)return null;return new double[][]{{a[1][1]/d,-a[0][1]/d},{-a[1][0]/d,a[0][0]/d}};}
 static double[][] inv3(double[][] a){double d=det3(a);if(Math.abs(d)<1e-9)return null;double[][] r=new double[3][3];r[0][0]=(a[1][1]*a[2][2]-a[1][2]*a[2][1])/d;r[0][1]=(a[0][2]*a[2][1]-a[0][1]*a[2][2])/d;r[0][2]=(a[0][1]*a[1][2]-a[0][2]*a[1][1])/d;r[1][0]=(a[1][2]*a[2][0]-a[1][0]*a[2][2])/d;r[1][1]=(a[0][0]*a[2][2]-a[0][2]*a[2][0])/d;r[1][2]=(a[0][2]*a[1][0]-a[0][0]*a[1][2])/d;r[2][0]=(a[1][0]*a[2][1]-a[1][1]*a[2][0])/d;r[2][1]=(a[0][1]*a[2][0]-a[0][0]*a[2][1])/d;r[2][2]=(a[0][0]*a[1][1]-a[0][1]*a[1][0])/d;return r;}
 static void show(int[][] a){for(int[] row:a){for(int x:row)System.out.printf("%4d",x);System.out.println();}}
 static void show(double[][] a){if(a==null){System.out.println("Inverse does not exist");return;}for(double[] row:a){for(double x:row)System.out.printf("%9.3f",x);System.out.println();}}
 static double[][] convert(int[][] a){double[][] d=new double[a.length][a[0].length];for(int i=0;i<a.length;i++)for(int j=0;j<a[0].length;j++)d[i][j]=a[i][j];return d;}
 public static void main(String[] args){int[][] a=random(3,3),b=random(3,3);System.out.println("A:");show(a);System.out.println("B:");show(b);System.out.println("A+B:");show(add(a,b));System.out.println("A-B:");show(subtract(a,b));System.out.println("A*B:");show(multiply(a,b));System.out.println("Transpose A:");show(transpose(a));double[][] d=convert(a);System.out.println("Determinant 3x3: "+det3(d));System.out.println("Inverse 3x3:");show(inv3(d));double[][] two={{4,7},{2,6}};System.out.println("Determinant 2x2: "+det2(two));System.out.println("Inverse 2x2:");show(inv2(two));}
}

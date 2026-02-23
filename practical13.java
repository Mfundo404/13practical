import java.lang.Math.*;
import java.io.*;
import java.text.*;

public class practical13{
  public class timeMethod{
    public static int N = 32 654;
}
public static void main (String [] args){

  DecimalFormat twoD = new DecimalFormat("0.00");
  DecimalFormat fourD = new DecimalFormat("0.0000");
  DecimalFormat fiveD = new DecimalFormat ("0.00000");

  long start, finish;
  double time, runTime, runTime2, totalTime;
  int repetition, repetitions;
  runTime = 0;
  runTime2 = 0;
  totalTime = 0;
  int n = N;
  repetitions = 30;
  
  

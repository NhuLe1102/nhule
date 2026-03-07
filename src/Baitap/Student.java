package Baitap;

public class Student {
    public static double scoreAverage(double[] scores) {
        double sum = 0;
        for(int i =0; i< scores.length; i++)
        {
            sum += scores[i];
        }
        return sum/scores.length;
    }
    public static double findMax (double[] scores){
        double max = scores[0];
        for (int i=0; i <scores.length; i++){
            if (scores[i] > max) max = scores[i];
        }
        return max;
    }
    public static double findMin (double[] scores){
        double min = scores[0];
        for(int i=0; i< scores.length; i++)
        {
            if (scores[i]< min) min = scores[i];
        }
        return min;
    }
    public static int countPass (double[] scores){
        int count = 0;
        for (int i = 0; i< scores.length;i++)
        {
            if (scores[i]>=5) count++;
        }
        return count;
    }
    public static int countFail (double[] scores){
        return scores.length - countPass(scores);
    }
}


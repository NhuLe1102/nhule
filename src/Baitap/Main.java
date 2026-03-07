import Baitap.Calculator;
import Baitap.Student;

import static Baitap.GradeClassifier.classifyGrade;
import static Baitap.MatrixCalculator.*;
import static Baitap.PrimeNumber.findPrimes;

public static void main (String[] arg){
    double[] score = {7,1,5,6,7};
    System.out.println("Điểm trung bình:"+ Student.scoreAverage(score));
    System.out.println("Điểm cao nhất:"+ Student.findMax(score));
    System.out.println("Điểm thấp nhất:"+ Student.findMin(score));
    System.out.println("Pass:"+ Student.countPass(score));
    System.out.println("Fail:"+ Student.countFail(score));


//    int cong2so = Calculator.calculator(2,3);
//    System.out.println(cong2so);
//    int cong3so = Calculator.calculator(2,4,5);
//    System.out.println(cong3so);
//    double cong2songuyen = Calculator.calculator(1.5,1.2);
//    System.out.println(cong2songuyen);
//
//    Scanner scanner = new Scanner(System.in);
//    System.out.println("Nhập điểm:");
//    double score1 = scanner.nextDouble();
//    String result = classifyGrade(score1);
//    System.out.println("Xếp loại:" + result);
//    scanner.close();

    int [][] matrix = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
    };
    int totalSum = sumAll(matrix);
    int[] rowSums = sumRows(matrix);
    int[] colSums = sumColumns(matrix);
    int max = findMax(matrix);
    System.out.println("Tong ket qua cac phan tu:" + totalSum);
    System.out.println("Phan tu lon nhat" + max);
    for(int i=0; i< rowSums.length; i++)
    {
        System.out.println("Tong hang "+(i+1)+":"+ rowSums[i]);
    }
    for (int j=0; j< colSums.length;j++){
        System.out.println("Tong cot "+ (j+1)+":" +colSums[j]);
    }
    findPrimes(50);
}
package array.ex;

import java.util.Scanner;

public class ArrayEx8 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("학생 수를 입력하세요: ");
        int studentCount = input.nextInt();
        int[][] studentsScore = new int[studentCount][3];

        for (int i = 0; i < studentCount; i++) {

            System.out.println((i + 1) + "번 학생의 성적을 입력하세요:");
            System.out.print("국어 점수: ");
            studentsScore[i][0] = input.nextInt();
            System.out.print("영어 점수: ");
            studentsScore[i][1] = input.nextInt();
            System.out.print("수학 점수: ");
            studentsScore[i][2] = input.nextInt();

        }

        for (int i = 0; i < studentCount; i++) {

            int sum = 0;
            for (int j = 0; j < studentsScore[i].length; j++) {

                sum += studentsScore[i][j];
            }

            double average = (double) sum / studentsScore[i].length;

            System.out.println(i + "번 학생의 총점: " + sum + ", 평균: " + average);
        }
    }
}

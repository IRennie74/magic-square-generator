// Ian Rennie
// CISC 124 - Assignment 3

/*
I, Ian Rennie, hereby declare 
that the attached assignment has been completed and 
submitted as required by myself as an individual.
*/

import java.util.Date;
import java.util.Random;

public class MagicSquareRandom {

    public static void main(String[] args) {
    	Random rand = new Random();

        long startTime = System.nanoTime(); // start nano time
        Date startDate = new Date(); // start date

        int n = 0; // num tries
        int[][] matrix = new int[3][3]; //matrix declaration

        while (true) { // infinite loop
            n++; // increase tries
            System.out.println(n); // print try

            // generates a random 3x3 matrix using digits 1–9 no dupe
            boolean[] usedNum = new boolean[10]; // index 1-9
            int count = 0;

            while (count < 9) {
                int num = rand.nextInt(9) + 1; // random int 1- 9

                if (!usedNum[num]) { // no repeat
                    usedNum[num] = true;
                    matrix[count / 3][count % 3] = num;
                    count++;
                }
            }

            // checks if its is a magic square
            if (returnMagicSquare(matrix)) {
                break;
            }
        }

        long endTime = System.nanoTime(); //end nano time
        Date endDate = new Date(); // end date

        double startTimeSeconds = startTime / 1_000_000_000.0;
        double endTimeSeconds = endTime / 1_000_000_000.0;
        long durationSeconds = (endTime - startTime) / 1_000_000_000;

        System.out.println("It is a magic square");
        System.out.println(convertMatrixToString(matrix));

        System.out.println("It started at : " + startTimeSeconds + " using seconds");
        System.out.println("It ended at : " + endTimeSeconds + " using seconds");
        System.out.println("It started at : " + startDate);
        System.out.println("It ended at : " + endDate);
        System.out.println("It took " + durationSeconds + " seconds to find the magic square");
    }

    // checks if its a magic square
    public static boolean returnMagicSquare(int[][] m) {
        int goalNum = 15;

        // columns
        for (int i = 0; i < 3; i++) {
        	if (m[0][i] + m[1][i] + m[2][i] != goalNum)
        		return false;
        }
        
        // rows
        for (int i = 0; i < 3; i++) {
            if (m[i][0] + m[i][1] + m[i][2] != goalNum)
                return false;
        }

        // diagonals
        if (m[0][0] + m[1][1] + m[2][2] != goalNum)
            return false;

        if (m[0][2] + m[1][1] + m[2][0] != goalNum)
            return false;

        return true;
    }

    public static String convertMatrixToString(int[][] m) {
        return "[[" + m[0][0] + ", " + m[0][1] + ", " + m[0][2] + "], "
                + "[" + m[1][0] + ", " + m[1][1] + ", " + m[1][2] + "], "
                + "[" + m[2][0] + ", " + m[2][1] + ", " + m[2][2] + "]]";
    }
}
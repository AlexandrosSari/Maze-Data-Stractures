import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try {
            File myObj = new File("src/sample-input.txt");
            Scanner myReader = new Scanner(myObj);
            int rows = myReader.nextInt();
            int cols = myReader.nextInt();
            int x_pos = myReader.nextInt();
            int y_pos = myReader.nextInt();
            String[][] maze = new String[rows][cols];

            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    String data = myReader.next();
                    maze[row][col] = data;
                }
            }
            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    System.out.print(maze[row][col] + " ");
                }
                System.out.println();
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}
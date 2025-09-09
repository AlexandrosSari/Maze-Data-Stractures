import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Thiseas {

    public static boolean isInputGood(char [][]maze, int x, int y, int x_e, int y_e){
        for (int row = 0; row < x; row++) {
            for (int col = 0; col < y; col++) {
                if(maze[row][col] != '0' && maze[row][col] != '1' && maze[row][col] != 'E'){
                    System.out.println("Bad input " + maze[row][col]);
                    return false;
                }
            }
        }
        if(maze[x_e][y_e] != 'E'){
            System.out.println("Entrance is not on the given position or its missing");
            return false;
        }

        return true;
    }

    public static boolean SolutionFound(char [][]maze, int pos_x, int pos_y)
    {
        if(pos_x == maze.length - 1 && maze[pos_x][pos_y] == '0')
        {
            return true;
        }
        else if(pos_x == 0 && maze[pos_x][pos_y] == '0')
        {
            return true;
        }
        else if(pos_y == 0 && maze[pos_x][pos_y] == '0')
        {
            return true;
        }
        else if(pos_y == maze[0].length -1 && maze[pos_x][pos_y] == '0')
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public static boolean IsValidMove(char [][]maze, int pos_x, int pos_y)
    {
        if(pos_x >= 0 && pos_x < maze.length && pos_y >= 0 && pos_y < maze[0].length){
            if(maze[pos_x][pos_y] == '0')
            {
                return true;
            }
            else
            {
                return false;
            }
        }
        else
        {
            return false;
        }
    }

    public static void SolveMaze(char [][]maze, StringStackImpl stack, int x, int y)
    {
        if(SolutionFound(maze, x, y))
        {
            System.out.println("Solution found: x: " + x + " y: " + y);
            return ;
        }
        if(maze[x][y] != 'E')
        {
            maze[x][y] = '1';
        }
        if(IsValidMove(maze, x, y - 1))
        {
            stack.push((char)x + " " + (char) y);
            SolveMaze(maze, stack, x, y - 1);
        }
        else if(IsValidMove(maze, x - 1, y))
        {
            stack.push((char)x + " " + (char) y);
            SolveMaze(maze, stack, x - 1, y);
        }
        else if(IsValidMove(maze, x + 1, y))
        {
            stack.push((char)x + " " + (char) y);
            SolveMaze(maze, stack, x + 1, y);
        }
        else if(IsValidMove(maze, x, y + 1))
        {
            stack.push((char)x + " " + (char) y);
            SolveMaze(maze, stack, x, y + 1);
        }
        else
        {
            if(stack.isEmpty())
            {
                System.out.println("Solution not found");
                return ;
            }
            else
            {
                if(maze[x][y] != 'E'){
                    maze[x][y] = '1';
                }
                String str = stack.pop();
                int old_x = str.charAt(0);
                int old_y = str.charAt(2);
                if(maze[old_x][old_y] != 'E'){
                    maze[old_x][old_y] = '0';
                }
                SolveMaze(maze, stack, old_x, old_y);
            }
        }
    }
    public static void main(String[] args) {
        try {
            File myObj = new File("src/sample-input.txt");
            Scanner myReader = new Scanner(myObj);
            int rows = myReader.nextInt();
            int cols = myReader.nextInt();
            int x_pos = myReader.nextInt();
            int y_pos = myReader.nextInt();
            char[][] maze = new char[rows][cols];

            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    if (myReader.hasNext()){
                        char data = (myReader.next()).charAt(0);
                        maze[row][col] = data;
                    }
                    else
                    {
                        System.out.println("invalid input");
                        return;
                    }
                }
            }
            if(!isInputGood(maze, rows, cols, x_pos, y_pos))
            {
                return;
            }

            StringStackImpl strStack = new StringStackImpl();
            strStack.push((char)x_pos + " " + (char) y_pos);
            SolveMaze(maze, strStack, x_pos, y_pos);

            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }


}

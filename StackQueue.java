import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class StackQueue {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());     

        for (int i = 0; i < t; i++) {
            String line = sc.nextLine();

            ArrayDeque<Character> stack = new ArrayDeque<>();
            Queue<Character> queue = new LinkedList<>();

            for (int j = 0; j < line.length(); j++) {
                char ch = line.charAt(j);

                if (Character.isLetter(ch)) {
                    stack.push(ch);                         
                } else if (ch == '*') {
                    if (!stack.isEmpty())                    
                        queue.add(stack.pop());
                }
            }

            
            System.out.println(format(stack) + " " + format(queue));
        }
    }

   
    static String format(Iterable<Character> items) {
        StringBuilder sb = new StringBuilder("[ ");
        for (char c : items)
            sb.append(c).append(" ");
        sb.append("]");
        return sb.toString();
    }
}

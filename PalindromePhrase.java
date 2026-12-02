import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class PalindromePhrase {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());     

        for (int i = 0; i < t; i++) {
            String line = sc.nextLine();

            ArrayDeque<Character> stack = new ArrayDeque<>();
            Queue<Character> queue = new LinkedList<>();

            for (int j = 0; j < line.length(); j++) {
                char ch = line.charAt(j);

                if (Character.isLetterOrDigit(ch)) {        
                    ch = Character.toLowerCase(ch);          
                    stack.push(ch);                         
                    queue.add(ch);                           
                }
            }

            boolean palindrome = true;
            while (!stack.isEmpty()) {
                char fromStack = stack.pop();               
                char fromQueue = queue.remove();            
                if (fromStack != fromQueue) {
                    palindrome = false;
                    break;
                }
            }

            System.out.println(palindrome ? "Yes" : "No");
        }
    }
}

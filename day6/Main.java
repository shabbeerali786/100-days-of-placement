// Valid Parentheses using Stack

import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<Character> stack = new Stack<>();

        boolean valid = true;

        String s = sc.nextLine();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            else {
                if (stack.isEmpty()) {
                    valid = false;
                    break;
                }
                else {
                    char top = stack.pop();

                    if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {

                        valid = false;
                        break;
                    }
                }
            }
        }

        if (!stack.isEmpty()) {
            valid = false;
        }

        if (valid) {
            System.out.println("Valid");
        }
        else {
            System.out.println("Invalid");
        }
    }
}



// reverse a string

import java.util.*;
public class main{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String n = sc.nextLine();
    String rev = "";
    for(int i=n.length()-1; i>=0; i--){
        rev = rev+n.charAt(i);
    }
    System.out.print(rev);
    }
}

 

// reverse an array

import java.util.*;
public class main{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] arr = new int[n];
    for(int i=0; i<n; i++){
    arr[i] = sc.nextInt();
    }
        int left = 0;
        int right = n-1;
        while(left < right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
    }
}
}
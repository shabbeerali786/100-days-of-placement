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


// find the maximum element in an array
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[0];

        for (int i = 1; i < n; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }

        System.out.print(max);
    }
}




// find the second largest element in an array

import java.util.*;
public class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int large = arr[0];
        int s_l = arr[0];
        for(int i=0; i<n; i++){
            if(large < arr[i]){
                s_l = large;
                large = arr[i];
            }else if(s_l < arr[i] && large != arr[i]){
                s_l = arr[i];
            }
        }
        if(large == s_l){
            System.out.print("NO");
        }else
        System.out.print(s_l);
    }
}




// find the second smallest element in an array

import java.util.*;
public class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int small = Integer.MAX_VALUE;
        int second_small = Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            if(small > arr[i]){
                second_small = small;
                small = arr[i];
            }else if(second_small > arr[i] && small != arr[i]){
                second_small = arr[i];
            }
        }
        if(Integer.MAX_VALUE == second_small){
            System.out.print("NO second_small");
        }else{
        System.out.print(second_small);
        }
    }
}



// find the sum of all elements in an array

import java.util.*;
public class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        for(int i=0; i<n; i++){
            sum += arr[i];
        }
        System.out.print(sum);
    }
}





// find the average of all elements in an array

import java.util.*;
public class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        double avg = 0;
        for(int i=0; i<n; i++){
          sum += arr[i];
        }
          avg = (double) sum/n;
        System.out.print(avg);
      
    }
}

// array left rotate by 1

import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        int temp = 0;
        temp = arr[0];
        for(int i=0; i<n-1; i++){
            arr[i] = arr[i+1];
        }
        arr[n-1] = temp;

        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
}
}




// array right rotate by 1

import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        int temp = 0;
        temp = arr[n-1];
        for(int i=n-1; i>0; i--){
            arr[i] = arr[i-1];
        }
        arr[0] = temp;

        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
}
}






//rotate an array to the left by K positions

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        k = k % n; // Handle k greater than n

        int[] temp = new int[k];

        // Store first k elements
        for (int i = 0; i < k; i++) {
            temp[i] = arr[i];
        }

        // Shift remaining elements to the left
        for (int i = k; i < n; i++) {
            arr[i - k] = arr[i];
        }

        // Place stored elements at the end
        for (int i = 0; i < k; i++) {
            arr[n - k + i] = temp[i];
        }

        // Print array
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}




//rotate an array to the right by K positions

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();
        k = k % n;

        int[] temp = new int[k];

        // Store last k elements
        for(int i=0; i<k; i++){
            temp[i] = arr[n-k+i];
        }

        // Shift remaining elements right
        for(int i=n-k-1; i>=0; i--){
            arr[i+k] = arr[i];
        }

        // Place temp elements at beginning
        for(int i=0; i<k; i++){
            arr[i] = temp[i];
        }

        // Print array
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
    }
}


// array size illama input vaagurathu intha code la iruku

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] input = sc.nextLine().split(" ");
        int n = input.length;

        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = Integer.parseInt(input[i]);
        }

        int k = sc.nextInt();
        k = k % n;

        int[] temp = new int[k];

        // Store last k elements
        for (int i = 0; i < k; i++) {
            temp[i] = arr[n - k + i];
        }

        // Shift remaining elements right
        for (int i = n - k - 1; i >= 0; i--) {
            arr[i + k] = arr[i];
        }

        // Place stored elements at beginning
        for (int i = 0; i < k; i++) {
            arr[i] = temp[i];
        }

        // Print array
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}




// all zeros to move end


import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] temp = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int index = 0;

        for(int i=0; i<n; i++){
            if(arr[i] != 0){
                temp[index] = arr[i];
                index++;
            }
        }
        for(int i=0; i<n; i++){
            System.out.print(temp[i]+" ");
        
        }
    }
}


//remove duplicate form the array

import java.util.*;
class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashSet<Integer> set = new HashSet<>();

        for(int i=0; i<n; i++){
            set.add(arr[i]);
        }
        for(int x : set){
            System.out.print(x+" ");
        }
    }
}

//find the missing number in an array

import java.util.*;
class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n-1];
        int sum = 0;
        for(int i = 0; i < n-1; i++) {
            arr[i] = sc.nextInt();
            sum = sum + arr[i];
        }
        int total = n*(n+1) / 2;
        int missing = total - sum;
        System.out.print(missing);
    }
}


// find the duplicate number in an array

import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
      
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<n; i++){
          if(set.contains(arr[i])){
            System.out.print(arr[i]+" ");
          }else{
            set.add(arr[i]);
        }
        }
    }
} 

--------------------------
// same find the duplicate number in an array using HashMap
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();

        for(int i = 0; i < n; i++) {
            if(set.contains(arr[i])) {
                duplicate.add(arr[i]);
            } else {
                set.add(arr[i]);
            }
        }

        for(int num : duplicate) {
            System.out.print(num + " ");
        }
    }
}

//smallest and largest element in an array

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] input = sc.nextLine().split("\\s+");
        int n = input.length;

        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(input[i]);
        }

        Arrays.sort(arr);

        System.out.println("Smallest: " + arr[0]);
        System.out.println("Largest: " + arr[n-1]);
    }
}


// merge two arrays

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];
        
        for(int i=0; i<n1; i++){
            arr1[i] = sc.nextInt();
        }
      
        int n2 = sc.nextInt();
        int[] arr2 =new int[n2];
        for(int j=0; j<n2; j++){
            arr2[j] = sc.nextInt();
        }
        int[] merge = new int[n1+n2];
        for(int i=0; i<n1; i++){
            merge[i] = arr1[i];
        }
        for(int j=0; j<n2; j++){
            merge[n1+j] = arr2[j];
        }
        for(int i=0; i<n1+n2; i++){
            System.out.print(merge[i]+" ");
        }
    }
}




// two sum using array

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){

                if(arr[i] + arr[j] == target){
                    System.out.println(arr[i] + " " + arr[j]);
                    break;
                }
            }
        }
    }
}



//maximum subarray sum(kadane's algoritham)

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int sum = 0;
        int max = Integer.MIN_VALUE;

        for(int i=0; i<n; i++){

            sum = sum + arr[i]; // Add current element

            if(sum > max){
                max = sum; // Update maximum sum
            }

            if(sum < 0){
                sum = 0; // Reset negative sum
            }
        }

        System.out.print(max);
    }
} 


// maximum subarray sum without using kadane's algoritham


import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++) {
            int sum = 0;

            for(int j = i; j < n; j++) {
                sum = sum + arr[j];

                if(sum > max) {
                    max = sum;
                }
            }
        }

        System.out.println(max);
    }
}

// Sort 0s, 1s and 2s

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int z_c = 0;
        int o_c = 0;
        int t_c = 0;

        // Count 0s, 1s and 2s
        for(int i=0; i<n; i++){
            if(arr[i] == 0){
                z_c++;
            }
            else if(arr[i] == 1){
                o_c++;
            }
            else if(arr[i] == 2){
                t_c++;
            }
        }

        int index = 0;

        // Insert zeros
        for(int i=0; i<z_c; i++){
            arr[index++] = 0;
        }

        // Insert ones
        for(int i=0; i<o_c; i++){
            arr[index++] = 1;
        }

        // Insert twos
        for(int i=0; i<t_c; i++){
            arr[index++] = 2;
        }

        // Print array
        for(int i=0; i<n; i++){
            System.out.print(arr[i] + " ");
        }
    }
}


// Leaders in an Array

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[n - 1];

        System.out.print(max + " ");

        for(int i = n - 2; i >= 0; i--) {
            if(arr[i] > max) {
                max = arr[i];
                System.out.print(max + " ");
            }
        }
    }
}




// Majority Element in an Array

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for(int i = 0; i < n; i++) {
            int count = 0;

            for(int j = 0; j < n; j++) {
                if(arr[i] == arr[j]) {
                    count++;
                }
            }

            if(count > n / 2) {
                System.out.println(arr[i]);
                return;
            }
        }
    }
}



// Find Pair with Given Sum

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = sc.nextInt();

        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {

                if(arr[i] + arr[j] == sum) {
                    System.out.println(arr[i] + " " + arr[j]);
                    return;
                }
            }
        }
    }
}



// Stock Buy and Sell

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int profit = 0;

        for(int i = 1; i < n; i++) {
            if(arr[i] > arr[i - 1]) {
                profit = profit + (arr[i] - arr[i - 1]);
            }
        }

        System.out.println(profit);
    }
}



// trapping rain water problem

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int water = 0;

        for(int i = 0; i < n; i++) {

            int left = arr[i];
            int right = arr[i];

            for(int j = 0; j < i; j++) {
                left = Math.max(left, arr[j]);
            }

            for(int j = i + 1; j < n; j++) {
                right = Math.max(right, arr[j]);
            }

            int min = Math.min(left, right);

            water = water + (min - arr[i]);
        }

        System.out.println(water);
    }
}

//1.Find String Length

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        System.out.println(s.length());
    }
}


//2.Reverse String

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        for (int i = s.length() - 1; i >= 0; i--) {
            System.out.print(s.charAt(i));
        }
    }
}


//3.Palindrome String

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String rev = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            rev = rev + s.charAt(i);
        }

        if (s.equals(rev)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}




//4.Convert String to Uppercase and Lowercase

import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String r = "";
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);

            if(Character.isUpperCase(ch)){
                r = r+Character.toLowerCase(ch);
                
            }else{
                r = r+Character.toUpperCase(ch);
            }
        }

        System.out.print(r);
    }
}




//4.Count Vowels and Consonants

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine().toLowerCase();

        int vowels = 0, consonants = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }
}









































//5.Count Words in a String

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine().trim();

        if (s.isEmpty()) {
            System.out.println(0);
        } else {
            String[] words = s.split("\\s+");
            System.out.println(words.length);
        }
    }
}




//6.Check Anagram

import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine().toLowerCase();
        String s2 = sc.nextLine().toLowerCase();

        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();
 
        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b)) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }
    }
}



// convert String to Lowercase

import java.util.*;
class Main {
public static void main (String[] args){
    Scanner sc = new Scanner(System.in);
    String s = sc.next().toLowerCase();
    System.out.println(s);
}


// convert String to Uppercase
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next().toUpperCase();
        System.out.println(s);
    }




// Count Digits and Spaces in a String

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int digits = 0, spaces = 0;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch >= '0' && ch <= '9') {
                digits++;
            }
            else if(ch == ' ') {
                spaces++;
            }
        }

        System.out.println("Digits: " + digits);
        System.out.println("Spaces: " + spaces);
    }
}


// Count Words in a String

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine().trim();

        int count = 0;

        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == ' ') {
                count++;
            }
        }

        if(!s.isEmpty()) {
            count++;
        }

        System.out.println(count);
    }
}





// Remove Spaces from a String
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        String word = "";

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch != ' ') {
                word = word + ch;
            }
        }

        System.out.println(word);
    }
}


//count frequency of string
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);   

            if(map.containsKey(ch)){
                map.put(ch, map.get(ch) + 1);
            }else{
                map.put(ch, 1);
            }
        }
        for(char key : map.keySet()) {
            System.out.print(key + " = " + map.get(key));
}     
    }
}



//find duplicate characters in a string

import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);   

            if(map.containsKey(ch)){
                map.put(ch, map.get(ch) + 1);
            }else{
                map.put(ch, 1);
            }
        }
        for(char key : map.keySet()) {
            if(map.get(key) > 1){
                System.out.println(key);
            }
}     
    }
}
--------------------------------------
i am happy 

1257
 
7  12343211   company asked questions

/////////////////


//remove duplicate characters from a string

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        LinkedHashSet<Character> set = new LinkedHashSet<>();

        for(int i = 0; i < s.length(); i++) {
            set.add(s.charAt(i));
        }

        for(char ch : set) {
            System.out.print(ch);
        }
    }
}


// check anagram of two strings
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        
        String s1 = sc.nextLine().toLowerCase();
        String s2 = sc.nextLine().toLowerCase();

        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
            if(Arrays.equals(a, b)){
                System.out.print("anagram");
            }else{
                System.out.print("not");
            }
        }
    }


    // check two strings are equal or not
    import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        if(s1.equals(s2)) {
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");
        }
    }
}

//find first non-repeating character in a string

import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Character, Integer> map = new HashMap<>();

        String s = sc.nextLine();

        // Count characters
        for(int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if(map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            } else {
                map.put(c, 1);
            }
        }

        // Find first non-repeating character
        for(int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if(map.get(c) == 1) {
                System.out.print(c);
                return;
            }
        }

        System.out.print("No non-repeating character");
    }
}



//find first repeating character in a string

import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        HashMap<Character, Integer> map = new HashMap<>();

        // Count characters
        for(int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if(map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            } else {
                map.put(c, 1);
            }
        }

        // Find first repeating character
        for(int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if(map.get(c) > 1) {
                System.out.println(c);
                return;
            }
        }

        System.out.println("No repeating character");
    }
}


// reverse each word in string

import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        String s = sc.nextLine();
        String[] word = s.split(" ");
        for(int i=0; i<word.length; i++){
            String rev = "";
            for(int j=word[i].length()-1; j>=0; j--){
                rev = rev + word[i].charAt(j);
            }
            System.out.print(rev+" ");
        }
    }
}


// Reverse Word Order

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String[] word = s.split(" ");

        for(int i = word.length - 1; i >= 0; i--) {
            System.out.print(word[i] + " ");
        }
    }
}   


// find the large word in string

import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] word = s.split(" ");
        String large = word[0];
        for(int i=0; i<word.length; i++){
            if(large.length() < word[i].length()){
                large = word[i];
            } 
        }
        System.out.println(large);
    }
}


// find the small word in string
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] word = s.split(" ");
        String small = word[0];
        for(int i=0; i<word.length; i++){
            if(small.length() > word[i].length()){
                small = word[i];
            } 
        }
        System.out.println(small);
    }
}

// replace character in string
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char old = sc.next().charAt(0);
        char replace = sc.next().charAt(0);
        String result = s.replace(old, replace);
        System.out.print(result);
    }
}



// remove special characters from string and another method s.replaceAll("[^a-zA-Z0-9]", "")
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String store = "";
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            if(c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z' || c >= '0' && c <= '9'){
                store = store + c;
            }
        }
        System.out.print(store);
    }
}

// string rotation check
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        if(s1.length() == s2.length() && (s1 + s1).contains(s2)){
            System.out.print("rotation");
        }else {
            System.out.print("Not rotation");
        }
    }
}
import java.util.ArrayList;
import java.util.*;

public class ProblemSet7B {
    public static void main(String[] args) {
        //Sieve
        System.out.println(sieve(200)); 
        //Goldbach Conjecture
        System.out.println(primeSum(200));
        //Adding BigInts
        ArrayList<Integer> numA = new ArrayList(List.of(6, 7, 8, 4, 5, 2, 1, 9, 8, 9, 0));
        ArrayList<Integer> numB = new ArrayList(List.of(6, 4, 2, 7, 8, 9, 6, 8, 2, 2));
        System.out.println(add(numA, numB));
    }

    public static ArrayList<Integer> sieve (int n) {
        ArrayList<Integer> nums = new ArrayList();
        ArrayList<Integer> numsFinal = new ArrayList();
        for (int i = 0; i < n ; i++) {
            nums.add(i);
        }
        int i = 2;
        int x = 0;
        while (i < n) {
            x = i;
            while (x < n-i) {
                x += i;
                nums.set(x, 0);
            }
            i++;
            while (i < n && nums.get(i) == 0) {
                i++;
            }
        } 
        for (int j = 0; j < nums.size(); j++) {
            if (nums.get(j) != 0 && nums.get(j) != 1) {
                numsFinal.add(nums.get(j));
            }
        }
        return numsFinal;
    }
    
    public static ArrayList<Integer> primeSum (int n) {
        int a = 0;
        int b = 0;
        ArrayList<Integer> primeNums = sieve(n);
        ArrayList<Integer> pair = new ArrayList();
        for (int i = 0; i < primeNums.size(); i++) {
            a = primeNums.get(i);
            for (int j = 0; j < primeNums.size(); j++) {
                b = primeNums.get(j);
                if (a + b == n) {
                    pair.add(a);
                    pair.add(b);
                    return pair;
                }
            }
        }
        return pair;
    }
    
    public static ArrayList<Integer> add (ArrayList<Integer> n, ArrayList<Integer> m) {
        ArrayList<Integer> sum = new ArrayList();
        int carry = 0;
        int smaller = Math.min(n.size(), m.size());
        int add = 0;
        for (int i = 0; i < smaller; i++) {
            add = n.get(n.size()-1-i) + m.get(m.size()-1-i) + carry;
            if (add >= 10) {
                carry = 1;
            } else {
                carry = 0;
            }
            sum.add(0, add%10);
        }
        if (n.size() > m.size()) { 
            for (int i = n.size()-m.size()-1; i >= 0; i--) {
                sum.add(0, n.get(i)+carry);
                carry = 0;
            }
        } else {
            for (int i = m.size()-n.size()-1; i >= 0; i--) {
                sum.add(0, m.get(i)+carry);
                carry = 0;
            }
        }
        if (carry == 1) {
            sum.add(0, 1);
        }
        return sum;
    }
}
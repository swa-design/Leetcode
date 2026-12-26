import java.util.Scanner;
class Solution {
    public static int countValidPrefixes(String s) {
        int zero = 0;
        int one = 0;
        int count = 0;
        for(int i = 0 ; i<s.length() ; i++ ){
            if(s.charAt(i) == '0')
                zero++;
            else
                one++;
        if(Math.abs(zero - one) <= 1)
            count++;
        
        }
        return count;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(countValidPrefixes(s));
    }
}
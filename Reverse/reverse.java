package Reverse;
public class reverse {

    //using methods
    public static int reversenum(int num){
        int store = 0;

            while(num>0){
            int digit = num % 10;
            store = store*10+digit;
            num = num/10;
        }
        return store;
        
    }

    public boolean palidrome(int num){
        int original = num;
        int store = reversenum(num);
        return original == store;
    }

    

    public static void main(String[] args) {

        int result = reversenum(123);
        
        System.out.println(result);
    }
}

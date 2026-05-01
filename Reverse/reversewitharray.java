    package Reverse;
        
    public class reversewitharray {
        
        public static int reverse(int num){
            int store = 0;
            while(num > 0){ 
                int digit = num % 10;
                store = store*10+digit;
                num = num / 10;
            }
            return store;
        }
        public static void main(String[] args) {
            int [] arr = {123, 541, 123};
            for(int i = 0;i<arr.length;i++){
                System.out.println(reverse(arr[i]));
            }
        }
    }

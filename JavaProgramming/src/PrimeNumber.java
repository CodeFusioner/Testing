public class PrimeNumber {
    public static void main(String[] args) {
        System.out.println(isPrime(3));
    }
    public static boolean isPrime(int n){
        if(n == 0|| n==1) return false;
        for(int i=2;i<n;i++){
            if(n%i == 0) return false;
        }
        return true;
    }
    public static int secHighest(int [] arr){
        int max = 0;
        int secMax = 0;
        for(int num : arr){
            if(num > max){
                secMax = num;
                max = num;
            }else if(num > secMax && num != max){
                secMax = num;
            }
        }
        return secMax;
    }
}

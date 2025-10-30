public class ch7{
    public static void main(String[] args) {
        boolean[] a = sieve(20);
        for (int i = 0; i < 20; i++){
            System.out.println(i + " " + a[i]);
        }
        
    }
    
    public static int indexOfMax(int[] nums){
        int max = 0;
        int indexMax = 0;
        for (int i = 0; i < nums.length; i++){
            if (nums[i] > max){
                indexMax = i;
            }
        }
        
        return indexMax;
    }
    
    public static boolean[] sieve(int n ){
        boolean[] result = new boolean[n];
        for (int i = 0; i < n; i++){
            result[i] = true;
        }
        result[0] = result [1] = false;
        
        int prime = 2;
        while (prime < n){
            while (prime < n && result[prime] == false) prime++;
            
            int currentPrime = prime;
            while (prime < n){
                prime += currentPrime;
                if (prime < n) result[prime] = false;
            }
            
            prime = currentPrime + 1;
        }
        return result;
    }
    
    public static boolean areFactors(int n, int[] nums){
        boolean result = true;
        for (int i : nums){
            if (n % i != 0){
                result = false;
            }
        }
        return result;
    }
    
    public static boolean arePrimeFactors(int n, int[] nums){
        boolean result = true;
        int max = 0;
        for (int i : nums) {
            if (i > max) max = i;
        }
        boolean[] primes = sieve(max);
        for (int i : nums){
            if (n % i != 0 || primes[i] == false){
                result = false;
            }
        }
        return result;
    }
    
    public static int[] letterHist (String text){
        int result[] = new int[26];
        text = text.toLowerCase();
        for (int i = 0; i < text.length(); i++) {
            char letter = text.charAt(i);
            int index = letter - 'a';
            result[index]++;
        }
        return result;
    }
    
    public static boolean areAnagrams(String text1, String text2){
        int[] count1 = letterHist(text1);
        int[] count2 = letterHist(text2);
        for (int i = 0; i < 26; i++) {
           if (count1[i] != count2[i]){
               return false;
           }
        }
        return true;
    }
}
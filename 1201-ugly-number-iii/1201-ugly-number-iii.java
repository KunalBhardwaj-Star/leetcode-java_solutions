class Solution {

    private long gcd(long a , long b){
        while(b != 0){
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    private long lcm(long a , long b){
        return (a / gcd(a , b)) * b;
    }

    private long countUgly(long x , long a , long b , long c){
        long ab = lcm(a , b);
        long ac = lcm(a , c);
        long bc = lcm(b , c);
        long abc = lcm(ab , c);

        return x / a + x / b + x / c - x / ab - x / bc - x / ac + x / abc;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2_000_000_000L; 

        long answer = -1;

        while (low <= high){
            long mid = (low + high) / 2;

            long count = countUgly(mid , a, b, c);

            if(count >= n){
                high = mid - 1;
                answer = mid;
            }

            else low = mid + 1;
        }

        return (int)answer;
    }
}
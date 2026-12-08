import java.util.*;


class Modular_Exponentiation {
    public int powMod(int x, int n, int m) {
        // code here
        long ans = 1;
        long base = x % m;

        while(n > 0){
            if(n % 2 == 1){
                ans = (ans*base)%m;
            }
            base = (base*base) % m;
            n = n/2;
        }

        return (int) ans;
    }
}
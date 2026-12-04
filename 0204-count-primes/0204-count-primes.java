import java.lang.*;
class Solution { 
    public int countPrimes(int n) {
        int c = 0;
        if(n<=2)
        {
            return 0;
        }
       boolean a[] = new boolean[n];
      for(int i = 2 ; i < n ; i++)
      {
        if(!a[i])
        {
            c++;
            if(i*i < n)
            {
            for(int j = 2*i ; j < n; j = j + i)
            {
                a[j] = true;
            }
        }}
      }
      return c;
    }
}

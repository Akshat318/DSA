import java.lang.*;
class Solution { 
    public int countPrimes(int n) {
        int c = 0;
        if(n<=2)
        {
            return 0;
        }
       int a[] = new int[n];
       for(int i = 2 ; i < Math.sqrt(n) ;i++ )  
       {  
        if(a[i] == 0)
           
       {
          for(int j = 2*i ; j <n ; j = j+i)
          {
            a[j] = 1;
          }
       }
       }
       for(int i = 2; i < n;i++)
       {
        if(a[i] == 0)
        {
            c++;
        }
       }
       
     
       return c ;
    }
}

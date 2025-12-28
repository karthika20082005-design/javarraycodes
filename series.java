public class series {
    public static void main(String[] args) {
        int n = 2;          
        double sum = 0.0;        
        int denom = n + 1;  
        for(int x=1;x<=n;x++)
        {     
        int j = x;         
        int k = 1; 
        for (int i = 1; i <= x; i++) {
                sum += fact(j) / fact(denom);
                j--;
                denom++;
                sum -= k / fact(denom);
                k++;
            }
            System.out.println(sum);
        }
    }
    public static double fact(int n) {
        double f = 1;
        for (int i = 1; i <= n; i++) {
            f *= i;
        }
        return f;
    }
}

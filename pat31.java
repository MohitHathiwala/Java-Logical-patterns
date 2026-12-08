public class pat31 {
    public static void main(String[] args) {
        pattern31(6);
    }
    static void pattern31(int n){
        int original_n = n;
        n = 2 * n - 2;
        for(int row = 0; row <= n  ; row++){
            for(int col = 0 ; col <= n ; col++){
                int everyindex = original_n - Math.min(Math.min(row, col) , Math.min(n - row , n - col));
                System.out.print(everyindex + "  ");
            }
        System.out.println();
        }
    }
}

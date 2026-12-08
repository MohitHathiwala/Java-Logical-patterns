public class pat30{
    public static void main(String[] args) {
        pattern30(5);
    }
    static void pattern30(int n){
        for(int i = 1 ; i <= 2 * n - 1 ; i++){
            int c = i > n ? 2 * n - i : i;

            for(int space = 1 ; space <= n - c ; space++){
                System.out.print("  ");
            }

            for(int k = c ; k >= 1 ; k--){
                System.out.print(" " +k);
            }
            for(int j = 2 ; j <= c ; j ++){
                System.out.print(" " +j);
            }
            System.out.println();
        }
    }
}
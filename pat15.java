public class pat15 {
    public static void main(String[] args) {
        pattern15(5);
    }
    static void pattern15(int n){
        for(int i = 1 ; i <= n * 2 - 1 ; i++){
            int star = i > n ? 2 * n - i : i; 
            int space = n - star;

            for (int k = 1 ; k <= space ; k++){
                System.out.print(" ");
            }
            for(int j = 1 ; j <= 2 * star - 1 ; j++){
                System.out.print("*");
            }
        System.out.println();
        }
    }
}

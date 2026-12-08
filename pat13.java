public class pat13 {
    public static void main(String[] args) {
        pattern13(5);
    }
    static void pattern13(int n){
        for(int i = 1 ; i <= n ; i++){
            int space = n - i;

            for(int k = 1 ; k <= space ; k++){
                System.out.print(" ");
            }
            for(int j = 1 ; j <= 2 * i - 1 ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

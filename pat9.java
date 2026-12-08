public class pat9 {
    public static void main(String[] args) {
        pattern9(5);
    }
    static void pattern9(int n){
        for(int i = 0 ; i <= n ; i++){
            int space = n - i;

            for(int k = 1 ; k <= space ; k++){
                System.out.print("  ");
            }
            for(int j = 1 ; j <= i ; j++){
                System.out.print(" *");
            }
        System.out.println();
        }
    }
}

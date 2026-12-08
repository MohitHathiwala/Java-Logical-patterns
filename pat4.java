public class pat4 {
    public static void main(String[] args) {
        pattern4(4);
    }

    static void pattern4(int n){
        for(int i = 1 ; i <= n ; i++){
            int space = n - i;
            int star = 2 * i - 1;

            for(int k = 1; k <= space ; k++){
                System.out.print("  ");
            }
            for(int j = 1 ; j <= star ; j++){
                System.out.print(" *");
            }
            System.out.println();
        }
    }
}

public class pat6 {
    public static void main(String[] args) {
        pattern6(5);
    }
    static void pattern6(int n){
        for(int i = 1 ; i <= n * 2 ; i++){
            int bottom = i > n ? 2 * n - i: i;
            int spaces = n - bottom;
            int star = 2 * bottom - 1;

            for(int k = 1 ; k <= spaces ; k++){
                System.out.print("  ");
            }
            for(int j = 1 ; j<= star ; j++){
                System.out.print(" *");
            }
        System.out.println();
        }
    }
}

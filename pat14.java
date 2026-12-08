public class pat14 {
    
    public static void main(String[] args) {
        pattern14(5);
    }
    static void pattern14(int n){
        for(int i = 1 ; i <= n ; i++){
            

            for(int k = 1 ; k <= i ; k++){
                System.out.print("  ");
            }
            for (int j = 1 ; j <= 2 * (n-i) + 1 ; j++){
                System.out.print(" *");
            }
        System.out.println();
        }
    }

}

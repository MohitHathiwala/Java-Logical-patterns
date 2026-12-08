public class pat17 {
    public static void main(String[] args) {
        pattern17(5);
    }
    static void pattern17(int n){
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= i ; j++){
                if(i == j || j == 1 || i == n){
                    System.out.print("* ");
                }
                else{
                    if(i != j || j != 1 || i != n){
                    System.out.print("  ");
                }
                }
            }
        System.out.println();
        }
    }
}

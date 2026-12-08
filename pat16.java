public class pat16 {
    public static void main(String[] args) {
        pattern16(10);
    }

    static void pattern16(int n) {

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                    if (i == 1 || i == n  || j == 1 || j == n) {
                        System.out.print("* "); 
                }
                else{
                    if (i != 1 || i != n || j != 1 || j != n) {
                        System.out.print("  "); 
                }
                }
            }
            // int space = i == 1 && i == n ? "*" : " ";

            System.out.println();
        }
    }
}

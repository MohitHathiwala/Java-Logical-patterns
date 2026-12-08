public class pat11 {
    public static void main(String[] args) {
        pattern11(5);
    }
    
    static void pattern11(int n){
        int count = 1;
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= i ; j++){
                System.out.print(count + " ");
                count++;
            }
        System.out.println();
        }
    }
}



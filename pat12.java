public class pat12 {
    public static void main(String[] args) {
        pattern12(5);
    }

    
    static void pattern12(int n){

        
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= i ; j++){
                int sum = (i + j) % 2 == 0 ? 1: 0;
                System.out.print(sum + " ");
                
            }
        System.out.println();
        }
    }
}



    
public class Q5_Pattern {
    public static void main(String[] args) {
        //Inverted Rotated Half Pyramid
        int n = 4;
        int m = 4;
        for(int i=1;i<=n;i++){
            for(int j=m;j>i;j--){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

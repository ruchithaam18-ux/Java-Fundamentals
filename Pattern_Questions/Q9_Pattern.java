public class Q9_Pattern {
    public static void main (String [] args){
        // 0-1 Triangle
        int a =1;
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(a);
                if(a==1){
                    a=0;
                }else{
                    a++;
                }
            }
            System.out.println();
        }
    }
}

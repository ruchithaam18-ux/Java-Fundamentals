public class Strings_2 {
    public static void main (String [] args){
        // Concatenation
        String firstName = "Tony";
        String lastName = "Stark";
        String fullName = firstName + " "+lastName;
        //System.out.println(fullName);
        System.out.println(fullName.length());
        // charAt
        for(int i=0;i<fullName.length();i++){
            System.out.print(fullName.charAt(i));
        }
        System.out.println();
        // String Comparision
        String n1 = "Tony";
        String n2 = "Tony";
        //.compareTo();
        // s1>s2: +ve
        // s1==s2: 0
        // s1<s2: -ve
        //hello cello
        // aahello aabello
        if(n1.compareTo(n2)==0){
            System.out.println("Strings are equal");
        }else{
            System.out.println("Strings are not equal");
        }
        if(n1==n2){
            System.out.println("Strings are equal");
        }else{
            System.out.println("Strings are not equal");
        }
        if(new String("Tony")== new String("Tony")){
            System.out.println("Strings are equal");
        }else{
            System.out.println("Strings are not equal");
        }
    }
}

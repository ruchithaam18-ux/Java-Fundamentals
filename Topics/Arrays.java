public class Arrays {
    public static void main (String [] args){
        // syntax: type[] arrayName = new type[size];
        int[] marks = new int[3]; // or
        // int marks[] = new int[3]; or
        // type[] arrayName = { 1, 2, 3, 4, 5 }; when we already know the size or vaule of the array
        // int marks[] = { 97,98,95};
        // array index starts from 0
        marks[0] = 97; // phy
        marks[1] = 98; // chem
        marks[2] = 95; // maths
//        System.out.println(marks[0]); // printing only marks without [.] gives garbage value
//        System.out.println(marks[1]);
//        System.out.println(marks[2]);
        for(int i =0;i<3;i++){
            System.out.println(marks[i]);
        }
        // memory address stores usually in hexadecimal (16)
    }
}

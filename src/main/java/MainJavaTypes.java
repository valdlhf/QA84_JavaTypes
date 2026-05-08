public class MainJavaTypes {
    public static  void main(String[] args){
        System.out.println("Hello Java");
        System.out.println("Hello QA");

        //primitive type
        // Целые
        int a = 5; //a-> [] [] [] []
        byte b = 127; //b-> []
        short c = 34; //c-> [] []
        char n = '#'; //n-> [] [] ascii
        long m = 2147000000; // m-> [] [] [] [] [] [] [] []

        // Дробные
        double t = 34.6; // t-> [] [] [] [] [] [] [] []
        float g = 3.1F; // g->[] [] [] []

        boolean x = true; // x-> []

        // reference type
        String s = "Hello Java";

        int k = 8;
        int h = k;
        /*
        k-> [] [] [] [8]
        h-> [] [] [] [8]
         */

        String str = "Hello";
        String str1 = str;
        String str2 = str1;
        System.out.println(str2);
        /*
        str->["Hello"]
        str1->["Hello"]

         */
    }
}

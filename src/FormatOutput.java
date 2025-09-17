public class FormatOutput {
    public static void main(String[] args) {
        //%[flags][width][.precision][specifier-character]
        double price1 = 9.995;
        double price2 = 9.474;
        double price3 = -5000.6765;
        int x = 5;
        int y = 45;
        System.out.printf("%f\n", price1);
        System.out.printf("%d\n", Math.round(price1));
        System.out.printf("%.2f\n", price1); //automatically rounds the output.
        System.out.printf("%.2f\n", price2);
        /*[flags] = + (outputs a plus if the number is positive)
        , = comma grouping separator at any 1000's place
        ( = any negative numbers are enclosed in a set of parenthesis.
        space = display a space if positive otherwise negative if negative number.
         */
        System.out.printf("%,(.3f\n", price3);
        /*[width]
        0 = zero padding
        number = right justified padding
        negative number = left justified padding
         */
        System.out.printf("%03d\n", x);
        System.out.printf("%03d\n", y);
        System.out.printf("%3d\n", x);
        System.out.printf("%3d\n", y);
        System.out.printf("%-3d\n", x);
        System.out.printf("%-3d\n", y);


    }
}

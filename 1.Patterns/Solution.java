public class Solution{
    public static void main(String[] args){
        int n = 5;
        pattern22(n);
    }

    /*
        *****
        *****
        *****
        *****
        *****
    */
    private static void pattern1(int n) {
        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= n; col++) {
                System.out.print("*");
            }

            System.out.println();
        }

    }

    /*
        *
        **
        ***
        ****
        *****
    */
    private static void pattern2(int n) {
        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= row; col++) {
                System.out.print("*");
            }

            System.out.println();
        }

    }

    /*
        1
        12
        123
        1234
        12345
    */
    private static void pattern3(int n) {
        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= row; col++) {
                System.out.print(col);
            }

            System.out.println();
        }

    }

    /*
        1
        22
        333
        4444
        55555
    */
    private static void pattern4(int n) {
        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= row; col++) {
                System.out.print(row);
            }

            System.out.println();
        }

    }

    /*
        *****
        ****
        ***
        **
        *
    */
    private static void pattern5(int n) {
        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= (n - row + 1); col++) {
                System.out.print("*");
            }

            System.out.println();
        }

    }

    /*
        12345
        1234
        123
        12
        1
    */
    private static void pattern6(int n) {
        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= (n - row + 1); col++) {
                System.out.print(col);
            }

            System.out.println();
        }
    }

    /*
            *
           ***
          *****
         *******
        *********
    */
    private static void pattern7(int n) {
        for(int row = 1; row <= n; row++) {
            // print spaces
            for(int col = 1; col <= (n - row); col++) {
                System.out.print(" ");
            }

            // print stars
            for(int col = 1; col <= (2*row - 1); col++) {
                System.out.print("*");
            }

            // print new line after row
            System.out.println();
        }

    }

    /* 
        *********
         *******
          *****
           ***
            *
    */
    private static void pattern8(int n) {
        for(int row = 1; row <= n; row++) {
            // print spaces
            for(int col = 1; col <= (row - 1); col++) {
                System.out.print(" ");
            }

            // print stars
            for(int col = 1; col <= (2*(n - row) + 1); col++) {
                System.out.print("*");
            }

            // print new line after row
            System.out.println();
        }

    }

    /* 
            *
           ***
          *****
         *******
        *********
        *********
         *******
          *****
           ***
            *
    */
    private static void pattern9(int n) {
        pattern7(n);
        pattern8(n);
    }

    /* 
        *
        **
        ***
        ****
        *****
        ****
        ***
        **
        *
    */
    private static void pattern10(int n) {
        pattern2(n);
        pattern5(n - 1);
    }

    /* 
        1
        01
        101
        0101
        10101
    */
    private static void pattern11(int n) {
        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= row; col++) {
                if((row + col) % 2 == 0) {
                    System.out.print(1);
                } else {
                    System.out.print(0);
                }
            }

            System.out.println();
        }
    }

    /* 
        1        1
        12      21
        123    321
        1234  4321
        1234554321
    */
    private static void pattern12(int n) {
        for(int row = 1; row <= n; row++) {
            // print numbers in incresing order
            for(int col = 1; col <= row; col++) {
                System.out.print(col);
            }

            // print spaces
            for(int col = 1; col <= 2*(n - row); col++) {
                System.out.print(" ");
            }

            // print numbers in reverse order
            for(int col = row; col >= 1; col--) {
                System.out.print(col);
            }

            // print new line at the end of the row
            System.out.println();
        }
    }

    /* 
        1
        2 3
        4 5 6
        7 8 9 10
        11 12 13 14 15
    */
    private static void pattern13(int n) {
        int num = 1;

        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= row; col++) {
                System.out.print(num++ + " ");
            }

            System.out.println();
        }
    }

    /* 
        A
        AB
        ABC
        ABCD
        ABCDE
    */
    private static void pattern14(int n) {
        for(int row = 1; row <= n; row++) {
            char ch = 'A';

            for(int col = 1; col <= row; col++) {
                System.out.print((char)ch++);
            }

            System.out.println();
        }
    }

    /* 
        ABCDE
        ABCD
        ABC
        AB
        A
    */
    private static void pattern15(int n) {
        for(int row = 1; row <= n; row++) {
            char ch = 'A';
            
            for(int col = 1; col <= (n - row + 1); col++) {
                System.out.print((char)ch++);
            }

            System.out.println();
        }
    }

    /* 
        A
        BB
        CCC
        DDDD
        EEEEE
    */
    private static void pattern16(int n) {
        char ch = 'A';

        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= row; col++) {
                System.out.print(ch);
            }

            ch++;
            System.out.println();
        }
    }

    /* 
            A
           ABA
          ABCBA
         ABCDCBA
        ABCDEDCBA
    */
    private static void pattern17(int n) {
        for(int row = 1; row <= n; row++) {
            char ch = 'A';

            // print spaces
            for(int col = 1; col <= (n - row); col++) {
                System.out.print(" ");
            }

            // print alphabets in incresing order
            for(int col = 1; col <= row; col++) {
                System.out.print((char)ch++);
            }

            ch -= 2;

            // print alphabets in decresing order
            for(int col = 1; col <= (row - 1); col++) {
                System.out.print((char)ch--);
            }

            // print new line at the end of the row
            System.out.println();
        }
    }
    
    /* 
        E
        DE
        CDE
        BCDE
        ABCDE
    */
    private static void pattern18(int n) {

        for(int row = 1; row <= n; row++) {
            char ch = (char)('A' + n - row);

            for(int col = 1; col <= row; col++) {
                System.out.print((char)ch++);
            }

            System.out.println();
        }
    }

    /* 
        **********
        ****  ****
        ***    ***
        **      **
        *        *
        *        *
        **      **
        ***    ***
        ****  ****
        **********
    */
    private static void pattern19(int n) {
        // for upper half
        for(int row = 1; row <= n; row++) {
            // print stars
            for(int col = 1; col <= (n - row + 1); col++) {
                System.out.print("*");
            }

            // print spces
            for(int col = 1; col <= 2*(row - 1); col++) {
                System.out.print(" ");
            }

            // print stars
            for(int col = 1; col <= (n - row + 1); col++) {
                System.out.print("*");
            }

            // print new line at the end of the row
            System.out.println();
        }

        // for lower half
        for(int row = 1; row <= n; row++) {
            // print stars
            for(int col = 1; col <= row; col++) {
                System.out.print("*");
            }

            // print spces
            for(int col = 1; col <= 2*(n - row); col++) {
                System.out.print(" ");
            }

            // print stars
            for(int col = 1; col <= row; col++) {
                System.out.print("*");
            }

            // print new line at the end of the row
            System.out.println();
        }
    }

    /*         
        *        *
        **      **
        ***    ***
        ****  ****
        **********
        ****  ****
        ***    ***
        **      **
        *        *
    */
    private static void pattern20(int n) {
        // for upper half
        for(int row = 1; row <= n; row++) {
            // print stars
            for(int col = 1; col <= row; col++) {
                System.out.print("*");
            }

            // print spces
            for(int col = 1; col <= 2*(n - row); col++) {
                System.out.print(" ");
            }

            // print stars
            for(int col = 1; col <= row; col++) {
                System.out.print("*");
            }

            // print new line at the end of the row
            System.out.println();
        }

        // for lower half
        for(int row = 1; row <= n - 1; row++) {
            // print stars
            for(int col = 1; col <= (n - row); col++) {
                System.out.print("*");
            }

            // print spces
            for(int col = 1; col <= 2*row; col++) {
                System.out.print(" ");
            }

            // print stars
            for(int col = 1; col <= (n - row); col++) {
                System.out.print("*");
            }

            // print new line at the end of the row
            System.out.println();
        }
    }

    /* 
        *****
        *   *
        *   *
        *   *
        *****
    */
    private static void pattern21(int n) {
        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= n; col++) {
                if(row == 1 || col == 1 || row == n || col == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }

    /* 
        5 5 5 5 5 5 5 5 5
        5 4 4 4 4 4 4 4 5
        5 4 3 3 3 3 3 4 5
        5 4 3 2 2 2 3 4 5
        5 4 3 2 1 2 3 4 5
        5 4 3 2 2 2 3 4 5
        5 4 3 3 3 3 3 4 5
        5 4 4 4 4 4 4 4 5
        5 5 5 5 5 5 5 5 5
    */
    private static void pattern22(int n) {
        for(int row = 1; row <= 2*n - 1; row++) {
            for(int col = 1; col <= 2*n - 1; col++) {
                int num = n - Math.min(Math.min(col - 1, 2*n - 1 - col), Math.min(row - 1, 2*n - 1 - row));
                System.out.print(num + " ");
            }

            System.out.println();
        }
    }
}
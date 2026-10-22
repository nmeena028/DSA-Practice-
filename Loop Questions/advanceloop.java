public class advanceloop {
    public static void main(String[] args) {
        //11
        System.out.println("\n\n");

        int n = 5;
//upper half
        //outer half
        for (int i=1; i<=n; i++){
            //inner loop
            for(int j =1; j<=i; j++){
                System.out.print("*");
            }
            //space
            int space=2*(n-i);
            for (int j=1; j<=space; j++){
                System.out.print(" ");
            }
            //2nd part of upper half
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }

//lower half
        for (int i=n; i>=1; i--){
            //inner loop
            for(int j =1; j<=i; j++){
                System.out.print("*");
            }
            //space
            int space=2*(n-i);
            for (int j=1; j<=space; j++){
                System.out.print(" ");
            }
            //2nd part of lower half
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("\n ");

        // 12

        int m = 5;
        int p=5;
        for (int i=1; i<=m; i++){
            int space=m-i;
            for(int j=1; j<=space; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=p; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("\n");

        //13


        for(int i=1; i<=m; i++){
            //space
            for (int j =1; j<=m-i; j++){
                System.out.print(" ");
            }
            //inner loop
            for(int j=1; j<=m; j++){
                if(i==1 || j==1 || i==m || j==m){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
//14
        System.out.println("\n");


        int l=5;
        for(int i=1; i<=l; i++){
            for(int j=1; j<=l-i; j++){
                System.out.print(" ");
            }
            //number - print row no,row no time
            for(int j=1; j<=i; j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
        System.out.println("\n");

        //15


        int o =5;

        for(int i=1; i<=o; i++){
            //space
            for(int j=1; j<=o-i; j++){
                System.out.print(" ");
            }
            //1st half number
            for(int j=i; j>=1; j--){
                System.out.print(j);
            }
            //2nd half
            for(int j=2; j<=i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
        System.out.println("\n");



        // diamond print
        int u =4;
//upper half
        for(int i=1; i<=u; i++){
            //space
            for(int j=1; j<=u-i; j++){
                System.out.print(" ");
            }
            //stars
            for(int j=1; j<=2*i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        // lower half
        for(int i=u; i>=1; i--){
            //space
            for(int j=1; j<=u-i; j++){
                System.out.print(" ");
            }
            //stars
            for(int j=1; j<=2*i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }

    }



}
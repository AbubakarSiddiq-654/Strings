import java.util.*;

public class Assignment3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Matrix Multiplication");
            System.out.println("2. Random 0/1 Square Matrix Analysis");
            System.out.println("3. Arrange array of a, b, c");
            System.out.println("4. 1D Array Operations");
            System.out.println("5. Smart Grid Energy Optimization");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    matrixMultiplication();
                    break;
                case 2:
                    randomBinaryMatrix();
                    break;
                case 3:
                    arrangeABC();
                    break;
                case 4:
                    arrayOperationsMenu();
                    break;
                case 5:
                    smartGridOptimization();
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while(choice != 6);
    }

    // ----------- TASK 1: MATRIX MULTIPLICATION -----------
    public static void matrixMultiplication() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows for first matrix: ");
        int r1 = sc.nextInt();
        System.out.print("Enter columns for first matrix: ");
        int c1 = sc.nextInt();

        int[][] m1 = new int[r1][c1];
        System.out.println("Enter elements of first matrix:");
        for(int i=0;i<r1;i++)
            for(int j=0;j<c1;j++)
                m1[i][j] = sc.nextInt();

        System.out.print("Enter rows for second matrix: ");
        int r2 = sc.nextInt();
        System.out.print("Enter columns for second matrix: ");
        int c2 = sc.nextInt();

        if(c1 != r2) {
            System.out.println("Matrix multiplication not possible!");
            return;
        }

        int[][] m2 = new int[r2][c2];
        System.out.println("Enter elements of second matrix:");
        for(int i=0;i<r2;i++)
            for(int j=0;j<c2;j++)
                m2[i][j] = sc.nextInt();

        int[][] result = new int[r1][c2];
        for(int i=0;i<r1;i++)
            for(int j=0;j<c2;j++)
                for(int k=0;k<c1;k++)
                    result[i][j] += m1[i][k] * m2[k][j];

        System.out.println("Result of multiplication:");
        print2D(result);
    }

    // ----------- TASK 2: RANDOM 0/1 MATRIX -----------
    public static void randomBinaryMatrix() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of square matrix: ");
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        Random rand = new Random();

        // fill matrix with 0 or 1
        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++)
                arr[i][j] = rand.nextInt(2);

        System.out.println("Matrix:");
        print2D(arr);

        // check rows
        for(int i=0;i<n;i++){
            boolean same = true;
            for(int j=1;j<n;j++){
                if(arr[i][j]!=arr[i][0]){
                    same=false; break;
                }
            }
            if(same)
                System.out.println("All " + arr[i][0] + "s on row " + i);
        }

        // check columns
        for(int j=0;j<n;j++){
            boolean same = true;
            for(int i=1;i<n;i++){
                if(arr[i][j]!=arr[0][j]){
                    same=false; break;
                }
            }
            if(same)
                System.out.println("All " + arr[0][j] + "s on column " + j);
        }

        // check major diagonal
        boolean diag = true;
        for(int i=1;i<n;i++){
            if(arr[i][i]!=arr[0][0]){
                diag=false; break;
            }
        }
        if(diag) System.out.println("All " + arr[0][0] + "s on major diagonal");

        // check sub-diagonal
        boolean subdiag = true;
        for(int i=1;i<n;i++){
            if(arr[i][n-i-1]!=arr[0][n-1]){
                subdiag=false; break;
            }
        }
        if(subdiag) System.out.println("All " + arr[0][n-1] + "s on sub-diagonal");
    }

    // ----------- TASK 3: ARRANGE a,b,c -----------
    public static void arrangeABC() {
        char[] arr = {'a','b','c','c','a','b'};
        int countA=0,countB=0,countC=0;
        for(char ch : arr){
            if(ch=='a') countA++;
            else if(ch=='b') countB++;
            else countC++;
        }
        int idx=0;
        for(int i=0;i<countA;i++) arr[idx++]='a';
        for(int i=0;i<countB;i++) arr[idx++]='b';
        for(int i=0;i<countC;i++) arr[idx++]='c';

        System.out.println("Array after arranging:");
        for(char ch : arr) System.out.print(ch + " ");
        System.out.println();
    }

    // ----------- TASK 4: 1D ARRAY MENU -----------
    public static void arrayOperationsMenu() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();

        int choice;
        do {
            System.out.println("\n1.Count occurrences");
            System.out.println("2.Partition using first element");
            System.out.println("3.Display frequencies");
            System.out.println("4.Circular replacement");
            System.out.println("5.Circular left shift by 2");
            System.out.println("6.Exit to main menu");
            System.out.print("Enter choice: ");
            choice=sc.nextInt();

            switch(choice){
                case 1:
                    System.out.print("Enter number to count: ");
                    int x = sc.nextInt();
                    count(arr,x);
                    break;
                case 2:
                    partition(arr);
                    System.out.println("Array after partition:");
                    printArray(arr);
                    break;
                case 3:
                    duplicates(arr);
                    break;
                case 4:
                    circular(arr);
                    break;
                case 5:
                    shiftCircular(arr);
                    break;
                case 6:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while(choice!=6);
    }

    public static void count(int[] arr, int x){
        int cnt=0;
        for(int val:arr) if(val==x) cnt++;
        System.out.println(x + " occurs " + cnt + " times");
    }

    public static void partition(int[] arr){
        int pivot=arr[0];
        int i=1,j=arr.length-1;
        while(i<=j){
            while(i<arr.length && arr[i]<=pivot) i++;
            while(j>0 && arr[j]>pivot) j--;
            if(i<j){
                int t=arr[i]; arr[i]=arr[j]; arr[j]=t;
            }
        }
        int t=arr[0]; arr[0]=arr[j]; arr[j]=t;
    }

    public static void duplicates(int[] arr){
        boolean[] visited=new boolean[arr.length];
        for(int i=0;i<arr.length;i++){
            if(visited[i]) continue;
            int freq=1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    freq++;
                    visited[j]=true;
                }
            }
            System.out.println(arr[i] + " occurs " + freq + " times");
        }
    }

    public static void circular(int[] arr){
        int n=arr.length;
        int[] temp=new int[n];
        for(int i=0;i<n;i++)
            temp[i]=arr[(i+1)%n]+arr[(i+2)%n];
        for(int i=0;i<n;i++) arr[i]=temp[i];
        System.out.println("Array after circular replacement:");
        printArray(arr);
    }

    public static void shiftCircular(int[] arr){
        int n=arr.length;
        if(n<2) return;
        int first=arr[0], second=arr[1];
        for(int i=0;i<n-2;i++) arr[i]=arr[i+2];
        arr[n-2]=first; arr[n-1]=second;
        System.out.println("Array after circular left shift by 2:");
        printArray(arr);
    }

    // ----------- TASK 5: SMART GRID -----------
    public static void smartGridOptimization(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int r=sc.nextInt();
        System.out.print("Enter number of columns: ");
        int c=sc.nextInt();
        int[][] grid=new int[r][c];
        System.out.println("Enter grid energy consumption:");
        for(int i=0;i<r;i++)
            for(int j=0;j<c;j++)
                grid[i][j]=sc.nextInt();
        System.out.print("Enter threshold value: ");
        int threshold=sc.nextInt();

        System.out.println("Original Grid:");
        print2D(grid);

        // Optimization
        int[][] temp=new int[r][c];
        for(int i=0;i<r;i++)
            for(int j=0;j<c;j++) temp[i][j]=grid[i][j];

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(grid[i][j]>threshold){
                    int sum=0,count=0;
                    int[] dx={-1,1,0,0};
                    int[] dy={0,0,-1,1};
                    for(int k=0;k<4;k++){
                        int ni=i+dx[k], nj=j+dy[k];
                        if(ni>=0 && ni<r && nj>=0 && nj<c){
                            sum+=grid[ni][nj];
                            count++;
                        }
                    }
                    if(count>0) temp[i][j]=sum/count;
                }
            }
        }

        System.out.println("Optimized Grid:");
        print2D(temp);
    }

    // ----------- HELPER METHODS -----------
    public static void print2D(int[][] arr){
        for(int[] row : arr){
            for(int val : row) System.out.print(val + " ");
            System.out.println();
        }
    }

    public static void printArray(int[] arr){
        for(int val : arr) System.out.print(val + " ");
        System.out.println();
    }

}

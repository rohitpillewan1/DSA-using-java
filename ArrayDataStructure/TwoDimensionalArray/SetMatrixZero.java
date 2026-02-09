public class SetMatrixZero{
    public static void row(int i,int arr[][]){
        for(int j=0;j<arr[0].length;j++){
            if(arr[i][j]!=0){
                arr[i][j] = -1;
            }
        }
    }
    public static void column(int j,int arr[][]){
        for(int i=0;i<arr.length;i++){
            if(arr[i][j]!=0){
                arr[i][j] = -1;
            }
        }
    }
    public static void setMatrix(int arr[][]){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(arr[i][j]==0){
                    row(i,arr);
                    column(j,arr);
                }
            }
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(arr[i][j]==-1){
                    arr[i][j]=0;
                }
            }
        }
    }
    public static void main(String[] args) {
        int arr[][]={
            {0,1,2,0},
            {3,4,5,2},
            {1,3,1,5}
        };
        setMatrix(arr);

        for(int a[]:arr){
            for(int b:a){
                System.out.print(b+" ");
            }
            System.out.println();
        }
    }
}
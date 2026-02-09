public class TransposeOf2dMatrix{

  public static void transposeOfMatrix(int [][]arr){
    for(int i=0;i<arr.length;i++){
      for(int j=i;j<arr[i].length;j++){
        int temp=arr[i][j];
        arr[i][j] = arr[j][i];
        arr[j][i] = temp;
      }
    }

     for(int a[]:arr){
      for(int b:a){
        System.out.print(b+" ");
      }
      System.out.println();
     }


    for(int i=0;i<arr.length;i++){
      int ls=0;
      int rs=arr.length-1;
          while(ls<rs){
            int temp=arr[i][ls];
            arr[i][ls] = arr[i][rs];
            arr[i][rs] = temp;
            ls++;
            rs--;
          }

    }
  }
  public static void main(String[] args) {
     int arr[][] = {
      {1,2,3},
      {4,5,6},
      {7,8,9}
     };

     transposeOfMatrix(arr);
     System.out.println();

     for(int a[]:arr){
      for(int b:a){
        System.out.print(b+" ");
      }
      System.out.println();
     }

  }

}
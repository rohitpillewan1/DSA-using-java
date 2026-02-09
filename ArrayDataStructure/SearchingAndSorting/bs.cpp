#include<bits/stdc++.h>
using namespace std;

int insertionsort(vector<int> &arr){
    int n=arr.size();
    int temp;
    for(int i=1;i<n;i++){
        temp=arr[i];
        int j=i-1;
        for(;j>=0;j--){
          if(arr[j]>temp){
             arr[j+1]=arr[j];
          }else{
            break;
          }
        }
        arr[j+1]=temp;
    }

    for(int i=0;i<n;i++){
        cout<<arr[i]<<" ";
    }
}
int main(){
    vector<int> arr={8,3,5,1,2,0,4,7,6};
    insertionsort(arr);
    return 0;
}
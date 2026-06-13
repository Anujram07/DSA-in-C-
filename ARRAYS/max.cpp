#include<iostream>
using namespace std;
int main(){
    int arr[100] = {};
    int n;
    cout << "Enter the Number of elements:";
    cin >> n ;
    for( int i = 0; i < n; i++){
        cin >> arr[i];
    }

    int max = arr[0];

    for(int i = 0;i<n;i++){
        if(max<arr[i]){
            max = arr[i];
        }
    }
    cout << "Max : "<<max;
}
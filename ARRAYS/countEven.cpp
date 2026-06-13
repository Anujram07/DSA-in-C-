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
 
    int count = 0;
    for(int i=0 ; i < n ; i++){
        if(arr[i]%2 == 0){
            count = count +1;
        }
    }

    cout << "Number of even elements :" << count ;
}

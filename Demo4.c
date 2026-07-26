#include<stdio.h>
		 int s=0;
		 void show( int n)
		 {
			if(n<=0)return;
            s=s*10+n%10;
			show(n/10); 
		 }
		 void ispalindrom(int n)
		 {
			
			 show(n);
			 if(n==s)
			 {
				 printf("no is palindrom");
			 }
			 else
			 {
				  printf("no is  not palindrom");
			 }
		 }
			 
		 void main()
		 {
			ispalindrom(123);
		 }
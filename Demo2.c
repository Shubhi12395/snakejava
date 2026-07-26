#include<stdio.h>
void show(int n)
{
	if(n==11)return; 
			 show(n+1);
			 if(n%2!=0)
			 {
		     printf("%d\n",n);
			 }
			 }
   void main()
   {
     show(1);
   }
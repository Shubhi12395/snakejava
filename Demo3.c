#include<stdio.h>
void show(int n,int m)
{
	
	 if(m==6)return;
    printf("%d",n);
	if(n==5)
	{
	   n=0;
	   printf("\n");
	   m++;
	   }
	   show(n+1,m);
	   }
void main()
{
show(1,1);
    }
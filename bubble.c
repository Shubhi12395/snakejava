#include<stdio.h>
void main()
{
    int x[5]={5,4,3,2,1};
	int i,j,k,t;
	for(i=3;i>=0;i--)
	{
	   for(j=0;j<=i;j++)
	   {
	      if(x[j]>x[j+1])
		  {
		     t=x[j];
			 x[j]=x[j+1];
			 x[j+1]=t;
			 }
			 }
			 }
			   for(k=0;k<5;k++)
			   {
			      printf("%d",x[k]);
				  }
				  }
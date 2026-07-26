#include<stdio.h>
void main()
{
    int i;
	int x[]={50,40,30,20,10};
	int m1=x[0];
	int m2=x[0];
	 for(i=1;i<5;i++)
	 {
	    if(m1<x[i])
		{
		   m2=m1;
		   m1=x[i];
		   }
		    else if(m2<x[i]||m1==m2)
			{
			   m2=x[i];
			   }
			   }
			   printf("%d\n",m2);
			   }
#include<stdio.h>
#include<conio.h>
//char* display ();
//void main()
//{
//	 char*str;
//	str=display();
//	str[0]='k';
//	
//	printf("The string is %s",str);
//}
//char *display ()
//{
//	static char str[]="Jenny";
//	return str;
//}

//int * returnpointer(int []);
//void main()
//{
//	int *p,*q;
//	int a[]={1,2,3,4,5};
//	q=&a;
//	q=q+3;
//	p=returnpointer(a);
//	
//	printf("%d",*p);
//	printf("\n%d",*q);
//}
//int *returnpointer(int b[])
//{
//b=b+2;
//	return b;
//}

int sum(int,int);
int sum(int a,int b)
{
	return a+b;
}

void main()
{
	int s=0;
	int (*ptr)(int ,int)=sum;
	s=ptr(2,3);
	printf("%d",s);
}
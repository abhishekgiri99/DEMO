#include<stdio.h>
#include<conio.h>
#include<string.h>
void main()
{
	int len1,len2;
  char s1[30]="jenny ";
  char s2[15]="khatri";
 len1=strlen(s1);
 len2=strlen(s2);
 for(int i=0;i<=len2;i++)
 {
 	s1[len1]=s2[i];
 	len1++;
 }
 printf("the concatenated string id=%s",s1);
  
	
}
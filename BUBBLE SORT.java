import java.util.*;
class main
{
    public static void main(String[]args)
    {
        int a[]={10,3,7,23,1,34,45};
        for(int i=0;i<a.length-1;i++)
        {
            for(int j=0;j<a.length-1-i;j++)
            {
                if(a[j]>a[j+1])
                {
                    int t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                }
            }
        }
         for(int i=0;i<a.length;i++)
         {
             System.out.println(a[i]);
         }
    }
}

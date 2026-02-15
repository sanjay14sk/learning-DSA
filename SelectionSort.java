import java.util.*;
public class SelectionSort {
    	public static void main(String[] args) {
		int a[]= {13,4,7,23,20};
		int n=a.length-1;
		for(int i=0;i<n;i++)
		{
			int min=i;
			for(int j=i+1;j<=n;j++)
			{
				if(a[j]<a[min])
				{
					min=j;
				}
			}
			 int temp=a[i];
			 a[i]=a[min];
			 a[min]=temp;
		}
		System.out.print(Arrays.toString(a));
	}
}

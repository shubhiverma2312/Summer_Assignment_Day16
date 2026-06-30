import java.util.*;
class q62
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size of array:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the elements of array:");
        int i,j,c;
        int max_freq=0;
        int num=0;
        for(i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(i=0;i<n;i++)
        {
            c=1;
            for(j=i+1;j<n;j++)
            {
                if(arr[i]==arr[j])
                c++;
            }
            if(max_freq<c)
            {
                max_freq=c;
                num=arr[i];
            }
        }
        System.out.println("MAXIMUM FREQUENCY NUMBER = "+num);
        System.out.println("FREQUENCY = "+max_freq);
    }
}

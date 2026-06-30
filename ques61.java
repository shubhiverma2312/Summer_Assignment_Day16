import java.util.*;
class q61
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size of array:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the elements of array:");
        int i;
        int expsum=0;
        int actsum=0;
        int missnum;
        for(i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        expsum=n*(n+1)/2;
        for(i=0;i<n;i++)
        {
            actsum=actsum+arr[i];
        }
        missnum = expsum - actsum;
        System.out.println("EXPECTED SUM = "+expsum);
        System.out.println("ACTUAL SUM = "+actsum);
        System.out.println("MISSING NUMBER = "+missnum);
    }
}
class pattern9
{
    //Starting date : 18/01/2026
    public static void main(String args[])
    {
        int n=4;
        for(int i=1; i<=n; i++)
        { 
            for(int j=1; j<=i; j++)
            {
                if((i+j)%2==1)
                System.out.print("0 ");
                else
                System.out.print("1 ");
            }
            System.out.println();
        }
    }
}
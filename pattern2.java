class pattern2
{
    //Appna college code
    public static void main(String args[])
    {
        for(int i=1; i<=4; i++)
        {
            for(int j=1; j<=5; j++)
            {
                if(i==1 || j==1 || i==4 || j==5)
                System.out.print("* ");
                else
                System.out.print("  ");
            }
            System.out.println();
        }
    }
}


// My code
// class pattern2
// {
//     public static void main(String args[])
//     {
//         int r=8,c=10;
//         for(int i=1; i<=r; i++)
//         { 
//             for(int j=1; j<=c; j++)
//             {
//                 if(i==1 || i==r)
//                 System.out.print("* ");
//                 else
//                 {
//                     if(j==1 || j==c)
//                     System.out.print("* ");
//                     else
//                     System.out.print("  ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }
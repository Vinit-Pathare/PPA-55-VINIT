 class marvellous
 {
    public int i,j;
    public marvellous(int a,int b)
    {
        this.i = a;
        this.j = b;
    }
 }
 class DemoEquals
  {
    public static void main(String A[] ) 
    {
        marvellous mobj1 = new marvellous(11, 21);
        marvellous mobj2 = new marvellous(11, 21);

        if (mobj1.equals(mobj2))
         {
            System.out.println("objects are equal");
        }
        else
        {
            System.err.println("objects are not equal");
        }
    }
}

 class marvellous
 {
    public int i,j;
    public marvellous(int a,int b)
    {
        this.i = a;
        this.j = b;
    }
    protected void Finalize()
    {
        System.out.println("inside finalize");
    }
 }
 class DemoFinalize
  {
    public static void main(String A[] ) 
    {
        marvellous mobj1 = new marvellous(11, 21);
        marvellous mobj2 = new marvellous(11, 21);

        mobj1 = null;
        mobj2 = null;

        System.gc();

        System.out.println("end of main");

        
    }

    
}

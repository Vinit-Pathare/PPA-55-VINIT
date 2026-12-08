 class marvellous implements Cloneable
 {
 
    public int i,j;
    public marvellous(int a,int b)
    {
        this.i = a;
        this.j = b;
    }
    public Object clone() throws CloneNotSupportedException
    {
        return super.clone();
    }
 }
 class Democlone
  {
    public static void main(String A[] ) throws Exception
    {
        marvellous mobj1 = new marvellous(11, 21);

        marvellous mobj2 = (marvellous)mobj1.clone();

        System.out.println(mobj1.i+":"+mobj1.j);

        System.out.println(mobj2.i+":"+mobj2.j);
    }
    }

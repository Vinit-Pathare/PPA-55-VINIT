 class marvellous
 {
    public int i,j;
    public marvellous(int a,int b)
    {
        this.i = a;
        this.j = b;
    }
    public  String toString()
    {
        return "inside toString";
    }
 }
 class DemotoStringX
  {
    public static void main(String A[] ) 
    {
        marvellous mobj1 = new marvellous(11, 21);
        marvellous mobj2 = new marvellous(11, 21);

       System.out.println(mobj1);
       System.out.println(mobj2);
    }
}

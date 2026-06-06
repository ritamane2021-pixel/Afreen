class Copydemo
{
    public static void main(String[]args)
    {
        Copy c1=new Copy(10,20);
        Copy c2=new Copy(c1);
        c1.disp();
        c2.disp();
    }
}
class Copy
{
    int a,b;
    Copy(int x, int y)
    {
        a=x;
        b=y;
    }
}
Copy(Copy c)
{
    a=c.a;
    b=c.b;

}
void disp()
{
    System.out.println("a="+a+"b="+b);
}

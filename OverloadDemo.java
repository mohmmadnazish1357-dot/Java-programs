class overload

{
    void test (float x)
    {
        System.out.println("This is float method:"+x);
    }
   void test(float x,int y)
    {
        System.out.println("This is flaot:" + x + "and int method:"+y);

    }
    void test(int x )
    {
        System.out.println("This is int method:"+x);
    
  
    }
     void test(double x)
    {
        System.out.println("This is double method:"+x);
    }
   
    void test(int x,double y)
    {
        System.out.println("This double:" +y +" and int method:"+x);
    }
}
class OverloadDemo
{
     public static void main(String[] args) {
      overload t=new overload();
      t.test(2.44f);
      t.test(2.54f,4);
      t.test(2); 
      t.test(3,47.98748);
     }
}
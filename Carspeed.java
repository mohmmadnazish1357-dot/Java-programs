import vehicle.car;
public class Carspeed
{
 public static void main(String[]args)
{
car obj=new car();
obj.display();
double speed=car.speed(90);
System.out.println(speed+"KMPH");
}
}
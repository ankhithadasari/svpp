package svpp;
abstract class Pet{
	abstract void sound();
		void eat() {
			System.out.println("animal is eating");
		}
	}
	class Lion extends Pet{
		@Override
		void sound() {
			System.out.println("lion barks");
		}
	}
	class Leapord extends Pet{
		@Override
		void sound() {
			System.out.println("leapord meows");
		}
}
public class Demo9 {
	public static void main(String[] args) {
		Lion a=new Lion();
		a.sound();
		Leapord c=new Leapord();
		c.sound();
	}

}

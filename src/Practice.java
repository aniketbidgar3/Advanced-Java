
class outerclass {
	int x = 10;

	class innerclass {
		int y = 20;
	}
}

public class Practice {
	public static void main(String args[]) {

		outerclass o = new outerclass();
		outerclass.innerclass i = o.new innerclass();

		System.out.println(o.x);
		System.out.println(i.y);

	}

}

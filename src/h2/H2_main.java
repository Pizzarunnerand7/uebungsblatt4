package h2;

public class H2_main {

	public static void main(String[] args) {
		boolean x = true;
		boolean y = false;
		boolean a = true;
		boolean b = true;
		boolean c = false;
		int input = 10;
		switch(input) {
		case 1:
			x = false;
			y = true;
			break;
		case 0:
			x = false;
			x = y;
			break;
		case 10:
			x = true;
			y = false;
			break;
		case 11:
			x=true;
			y= false;
			break;
		}
		boolean E1 = x;
		boolean E2 = y;
		boolean E3 = !(x == y);
		a = E1&&E2;
		b = E1&&E3;
		c = !x&&!y||x&&!y;
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);

	}

}

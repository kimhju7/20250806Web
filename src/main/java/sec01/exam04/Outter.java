package sec01.exam04;

public class Outter {
	int var = 1;
	
//	arg = 200;
//	var = 2;
	public void method1(int arg) {
		class Inner {
			public void method() {
				int reulst = arg + var;
			}
		}
	}
}

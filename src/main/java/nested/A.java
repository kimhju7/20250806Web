package nested;

public class A {
	class B {}
	static class C {}
	void method() {
		class D {}
		D d1 = new D();
	}
	public static void main(String[] ar) {
//		A a1 = new A();
//		B b1 = a1.new B();
		B b1 = new A().new B();
		
		A.C c1 = new A.C();
		
	}
}

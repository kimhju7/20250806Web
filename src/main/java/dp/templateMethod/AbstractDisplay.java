package dp.templateMethod;

public abstract class AbstractDisplay {
	public abstract void open();
	public abstract void print();
	public abstract void close();
	
	public final void display() {     // final 붙인건 재정의를 못하게 하려고.
		open();
		for ( int i = 0; i <5; i++) {
			print();
		}
		close();
	}
}

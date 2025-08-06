package dp.templateMethod;

public class CharDisplay extends AbstractDisplay{
	private char ch;   // 필드
	
	public CharDisplay(char ch) {        // 생성자
		super();
		this.ch = ch;
	}
	
	@Override
	public void open() {
		System.out.print("<<");
	}

	@Override
	public void print() {
		System.out.print(ch);
	}

	@Override
	public void close() {
		System.out.println(">>");
	}

}

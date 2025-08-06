package chap11.exam01;

public class Key {
	public int number;

	public Key(int number) {         //생성자
		this.number = number;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Key) {
			Key key = (Key) obj;
			if(this.number == key.number) {
				return true;
			}
		}
		return false;
	}

	@Override
	public int hashCode() {            //재정의
		return number;
	}
	
	
	
}

package chap11.exam01;

public class Member {
	public String id;

	public Member(String id) {
		super();
		this.id = id;
	}

	@Override
	public boolean equals(Object obj) {
		if(obj instanceof Member) {
			Member member = (Member) obj;
			if(id.equals(member.id)) {
				return true;
			}
		}
		return false;
	}

	@Override
	public int hashCode() {
		return id.hashCode();      // id로 해주면 KeyEx에서 Key를 Member로 바꿨을 때 결과 실행됨.
	}
	
	
	
}

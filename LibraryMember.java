public abstract class LibraryMember {

    private int memberId;
    private String memberName;

    LibraryMember() {

    }

    LibraryMember(int id, String name) {
        this.memberId = id;
        this.memberName = name;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public abstract int calculateBorrowLimit();
}
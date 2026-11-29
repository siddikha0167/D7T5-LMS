public class StudentMember extends LibraryMember {

    StudentMember(int id, String name) {
        super(id, name);
    }

    @Override
    public int calculateBorrowLimit() {
        return 3;
    }
}
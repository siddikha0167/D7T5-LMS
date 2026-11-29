public class FacultyMember extends LibraryMember {

    FacultyMember(int id, String name) {
        super(id, name);
    }

    @Override
    public int calculateBorrowLimit() {
        return 5;
    }
}
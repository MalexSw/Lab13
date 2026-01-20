package lib;

public abstract sealed class LibraryItem implements Searchable, Loanable, Comparable<LibraryItem>
        permits Book, Journal, Film {

    private final int libraryId;
    private final String title;
    private final double overdueFeePerDay;
    private final int loanDaysStudent;
    private final int loanDaysFaculty;
    private boolean onLoan;

    protected LibraryItem(int libraryId, String title, double overdueFeePerDay, int loanDaysStudent,
            int loanDaysFaculty) {
        this.libraryId = libraryId;
        this.title = title;
        this.overdueFeePerDay = overdueFeePerDay;
        this.loanDaysStudent = loanDaysStudent;
        this.loanDaysFaculty = loanDaysFaculty;
        this.onLoan = false;
    }

    public int getLibraryId() {
        return libraryId;
    }

    public String getTitle() {
        return title;
    }

    public boolean isOnLoan() {
        return onLoan;
    }

    void checkOut() {
        onLoan = true;
    }

    void checkIn() {
        onLoan = false;
    }

    public int getLoanPeriod(boolean isFaculty) {
        return isFaculty ? loanDaysFaculty : loanDaysStudent;
    }

    @Override
    public int getLoanPeriod(User user) {
        return getLoanPeriod(user.isFaculty());
    }

    public int daysOverdue(int daysBorrowed, boolean isFaculty) {
        return daysBorrowed - getLoanPeriod(isFaculty);
    }

    public boolean isOverdue(int daysBorrowed, boolean isFaculty) {
        return daysOverdue(daysBorrowed, isFaculty) > 0;
    }

    public double computeFine(int daysBorrowed, boolean isFaculty) {
        int overdueDays = Math.max(0, daysOverdue(daysBorrowed, isFaculty));
        return overdueDays * overdueFeePerDay;
    }

    public abstract ItemType getType();

    @Override
    public double getDailyOverdueFee() {
        return overdueFeePerDay;
    }

    @Override
    public boolean matches(String keyword) {
        return matchesField(title, keyword);
    }

    protected boolean matchesField(String field, String keyword) {
        String normalizedKeyword = normalizeKeyword(keyword);
        return !normalizedKeyword.isEmpty() && field != null && field.toLowerCase().contains(normalizedKeyword);
    }

    private static String normalizeKeyword(String keyword) {
        if (keyword == null) {
            return "";
        }
        return keyword.trim().toLowerCase();
    }

    @Override
    public int compareTo(LibraryItem other) {
        if (other == null) {
            return 1;
        }
        int titleComparison = compareTitles(this.title, other.title);
        if (titleComparison != 0) {
            return titleComparison;
        }
        int typeComparison = Integer.compare(this.getType().ordinal(), other.getType().ordinal());
        if (typeComparison != 0) {
            return typeComparison;
        }
        return Integer.compare(this.getSortYear(), other.getSortYear());
    }

    protected int getSortYear() {
        return -1;
    }

    private static int compareTitles(String a, String b) {
        if (a == null && b == null) {
            return 0;
        }
        if (a == null) {
            return -1;
        }
        if (b == null) {
            return 1;
        }
        return a.compareToIgnoreCase(b);
    }
}

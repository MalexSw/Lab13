package lib;

public final class EmailNotifier implements OverdueObserver {

    private final String emailAddress;

    public EmailNotifier(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public void notifyOverdue(User user, LibraryItem item, int daysLate) {
        System.out.printf("Email to %s: %s has an overdue item '%s' by %d day(s).%n",
                emailAddress, user.getName(), item.getTitle(), daysLate);
    }
}

package ua.duikt.kpz.pr08;

// Бере навантаження з TeamDirectory, перевіряє Sprint.canAdd і пише в ChatNotifier
public class IssueService {

    private final TeamDirectory directory;
    private final ChatNotifier notifier;
    private final Sprint sprint = new Sprint();

    public IssueService(TeamDirectory directory, ChatNotifier notifier) {
        this.directory = directory;
        this.notifier = notifier;
    }

    // повідомлення надсилається в обох випадках
    public boolean assign(String issueKey, int points, String assignee) {
        int current = directory.sprintLoad(assignee);
        boolean fits = sprint.canAdd(points, current);
        String message = fits
                ? issueKey + " (" + points + " SP) призначено, у спринті " + (current + points) + " SP"
                : issueKey + " (" + points + " SP) не вміщається: у спринті вже " + current + " з " + Sprint.CAPACITY + " SP";
        notifier.send(assignee, message);
        return fits;
    }
}

package ua.duikt.kpz.lr06.tracker;

import java.util.Comparator;

// Критерії сортування - окремі компаратори, класи записів не змінюються
public class Criteria {

    public static final Comparator<Issue> ISSUE_BY_STORY_POINTS = new Comparator<Issue>() {
        @Override
        public int compare(Issue a, Issue b) {
            return Integer.compare(a.storyPoints(), b.storyPoints());
        }
    };

    public static final Comparator<Member> MEMBER_BY_CLOSED_ISSUES = new Comparator<Member>() {
        @Override
        public int compare(Member a, Member b) {
            return Integer.compare(a.closedIssues(), b.closedIssues());
        }
    };
}

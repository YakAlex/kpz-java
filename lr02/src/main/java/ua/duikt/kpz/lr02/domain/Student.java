package ua.duikt.kpz.lr02.domain;

// Студент: id, ПІБ і залікова не змінюються, оцінка змінюється лише через setGrade
public final class Student {

    public static final int MIN_GRADE = 0;
    public static final int MAX_GRADE = 100;

    // спільний лічильник для автоматичних номерів
    private static int nextId = 1;

    private final int id;
    private final String fullName;
    private final String recordBook;
    private int grade;
    private Group group;

    public Student(String fullName, String recordBook, int grade) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("ПІБ не може бути порожнім");
        }
        if (recordBook == null || recordBook.isBlank()) {
            throw new IllegalArgumentException("номер залікової книжки не може бути порожнім");
        }
        checkGrade(grade);
        this.id = nextId++;
        this.fullName = fullName.strip();
        this.recordBook = recordBook.strip();
        this.grade = grade;
    }

    // скорочений: номер залікової формується з id
    public Student(String fullName, int grade) {
        this(fullName, "ЗК-" + String.format("%04d", nextId), grade);
    }

    private static void checkGrade(int grade) {
        if (grade < MIN_GRADE || grade > MAX_GRADE) {
            throw new IllegalArgumentException(
                    "оцінка " + grade + " поза межами " + MIN_GRADE + ".." + MAX_GRADE);
        }
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getRecordBook() {
        return recordBook;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        checkGrade(grade);
        this.grade = grade;
    }

    public Group getGroup() {
        return group;
    }

    // без модифікатора - доступні лише в пакеті domain (викликає Group)

    void attachTo(Group group) {
        this.group = group;
    }

    void detach() {
        this.group = null;
    }

    @Override
    public String toString() {
        return String.format("#%d %-22s %s  бал: %3d", id, fullName, recordBook, grade);
    }
}

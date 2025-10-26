public class Report {
    private String title;
    private int pages;

    public Report(int pages, String title) {
        this.pages = pages;
        this.title = title;
    }

    @Override
    public String toString() {
        return "Report{" +
                "pages=" + pages +
                ", title='" + title + '\'' +
                '}';
    }


}
